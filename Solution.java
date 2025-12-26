import java.util.*;

public class Solution
{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N;
        N=sc.nextInt();
        int [] array=new int[N];
         // read the elements
        for (int i=0;i<N;i++)
        {
            array[i] = sc.nextInt();
        }
        //find the Max element
        int max=0;
        for (int i=0;i<N;i++)
        {
            if(max<(array[i]))
                max=array[i];
        }
        // create an array if flag
        int [] flag= new int[max+1];
        for(int j=0;j<=max;j++){
            flag[j]=0;
        }


        for(int j=0;j<N;j++){
            flag[array[j]]=flag[array[j]]+1;
        }
        int MissedCount=0;
        int [] missedEles= new int[max];

        for(int j=1;j<=max;j++){
            if(flag[j]==0)
            {
                missedEles[MissedCount]=j;
                MissedCount=MissedCount+1;
            }
        }
        if(MissedCount==0)
        {
            System.out.println("No Missed Elements");
            return;
        }

        for(int k=0;k<MissedCount;k++){
            System.out.println(missedEles[k]);
        }
    }
}