import java.util.Scanner;

public class Question_Service {
    Question[] qq=new Question[5];
    String[] selection=new String[5];
    public Question_Service(){
        qq[0]=new Question(1,"Number of primitive data types in Java?","6","7","8","9","8");
        qq[1]=new Question(2,"What is the size of an int data type in Java?","8 bits","16 bits","32 bits","64 bits","32 bits");
        qq[2]=new Question(3,"Which of the following is not a Java feature","Object-oriented","Platform independent","Use of pointers","Secure","Use of pointers");
        qq[3]=new Question(4,"Which method is the entry point of a Java program","start()","main()","run()","init()","main()");
        qq[4]=new Question(5,"Which collection does NOT allow duplicate elements?","List","Set","ArrayList","LinkedList","Set");

    }
    public void display_question(){

        /*for(int i=0;i< qq.length;i++){
            System.out.println(qq[i]);
        }

         */
        for(int i=0;i<qq.length;i++){
            System.out.println("Question number :"+qq[i].getId());
            System.out.println(qq[i].getQuestion());
            System.out.println(qq[i].getOpt1());
            System.out.println(qq[i].getOpt2());
            System.out.println(qq[i].getOpt3());
            System.out.println(qq[i].getOpt4());
            Scanner sc=new Scanner(System.in);
            selection[i]=sc.nextLine();

        }
    }
    public void display_score() {
        int score = 0;
        for (int i = 0; i < qq.length; i++) {
            String correct_answer = qq[i].getAnswer();
            String user_answer = selection[i];
            if (correct_answer.equals(user_answer)) {
                score++;
            }

        }
        System.out.println("Your score is : " + score);
    }
}
