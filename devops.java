public class HelloDevOps {
    public static void main(String[] args) {
        while (true) {
            System.out.println("Hello DevOps");
            try {
                Thread.sleep(2000); // Pause for 2 seconds (2000 milliseconds)
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted: " + e.getMessage());
            }
        }
    }
}
