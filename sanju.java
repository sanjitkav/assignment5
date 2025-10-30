package sanjitassignment;

import java.util.Scanner;

public class sanju {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isPlaying = false;
        boolean stop = false;

        System.out.println("🎵 Simple Media Player Simulation 🎵");
        System.out.println("Options:");
        System.out.println("1. Play");
        System.out.println("2. Pause");
        System.out.println("3. Stop");
        System.out.println("4. Exit");

        while (!stop) {
            System.out.print("\nEnter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    if (!isPlaying) {
                        isPlaying = true;
                        System.out.println("▶️ Playing media...");
                        for (int i = 1; i <= 10 && isPlaying; i++) {
                            try {
                                Thread.sleep(500); // Simulate playback
                                System.out.println("...playing " + i + " sec");
                            } catch (InterruptedException e) {
                                System.out.println("Playback interrupted.");
                            }
                        }
                        if (isPlaying) System.out.println("✅ Playback completed.");
                        isPlaying = false;
                    } else {
                        System.out.println("Already playing!");
                    }
                    break;

                case 2:
                    if (isPlaying) {
                        isPlaying = false;
                        System.out.println("⏸️ Media paused.");
                    } else {
                        System.out.println("Media is not playing.");
                    }
                    break;

                case 3:
                    isPlaying = false;
                    System.out.println("⏹️ Media stopped.");
                    break;

                case 4:
                    stop = true;
                    System.out.println("👋 Exiting Media Player. Goodbye!");
                    break;

                default:
                    System.out.println("⚠️ Invalid choice! Try again.");
            }
        }

        sc.close();
    }
}
