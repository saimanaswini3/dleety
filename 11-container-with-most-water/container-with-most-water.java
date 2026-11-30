class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int l =0;
        int r = n-1;
        int maxarea = 0;
       while(l<r)
       {
           int base = r - l;
           int ht = Math.min(height[l],height[r]);
           int  area = base * ht;
           maxarea = Math.max(maxarea,area);
           if(height[l] < height[r])
           {
               l++;
           }
           else
           {
              r--; 
           }
       }
       return maxarea;
    }
}