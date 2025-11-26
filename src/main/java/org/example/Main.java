package org.example;

import java.util.*;

public class Main {

    public static String generateRoute(String letters, int length) {
        Random random = new Random();
        StringBuilder route = new StringBuilder();
        for (int i = 0; i < length; i++) {
            route.append(letters.charAt(random.nextInt(letters.length())));
        }
        return route.toString();
    }

    public static final Map<Integer, Integer> sizeToFreq = new HashMap<>();

    static class MyThread extends Thread {
        public void run() {
            String route = generateRoute("RLRFR", 100);
            int count = 0;
            for (char c : route.toCharArray()) {
                if (c == 'R') count++;
            }
            synchronized (sizeToFreq) {
                Integer freq = sizeToFreq.get(count);
                sizeToFreq.put(count, freq == null ? 1 : freq + 1);
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread[] threads = new Thread[1000];
        for (int i = 0; i < 1000; i++) {
            threads[i] = new MyThread();
            threads[i].start();
        }
        for (Thread t : threads) {
            t.join();
        }
        // Обработка результатов
        int mostFrequentCount = -1;
        int maxFreq = -1;
        for (Map.Entry<Integer, Integer> entry : sizeToFreq.entrySet()) {
            int key = entry.getKey();
            int val = entry.getValue();
            if (val > maxFreq || (val == maxFreq && key < mostFrequentCount)) {
                maxFreq = val;
                mostFrequentCount = key;
            }
        }
        System.out.println("Самое частое количество повторений " + mostFrequentCount + " (встретилось " + maxFreq + " раз)");
        System.out.println("Другие размеры:");
        List<Integer> keys = new ArrayList<>(sizeToFreq.keySet());
        Collections.sort(keys);
        for (int key : keys) {
            if (key != mostFrequentCount) {
                System.out.println("- " + key + " (" + sizeToFreq.get(key) + " раз)");
            }
        }
    }
}