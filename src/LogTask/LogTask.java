import java.io.*;
import java.time.LocalDateTime;
import java.util.Scanner;

public class LogTask {

    // TASK 1: Simple log message input
    static void task1() throws IOException {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter log message: ");
        String msg = sc.nextLine();

        FileWriter fw = new FileWriter("log.txt", true);
        fw.write(msg + "\n");
        fw.close();
    }

    // TASK 2: Log with time + level
    static void task2(String level, String message) throws IOException {
        BufferedWriter bw = new BufferedWriter(
                new FileWriter("log.txt", true)
        );

        bw.write(LocalDateTime.now() + " " + level + " " + message);
        bw.newLine();
        bw.close();
    }

    // TASK 3: Read log file and display
    static void readLogFile() throws IOException {
        BufferedReader br = new BufferedReader(
                new FileReader("log.txt")
        );

        String line;
        System.out.println("\n----- LOG FILE DATA -----");

        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
    }

    // MAIN METHOD
    public static void main(String[] args) throws Exception {
        task1();                       // user input
        task2("INFO", "Program started"); // auto log
        readLogFile();                 // read & print
    }
}