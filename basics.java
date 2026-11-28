import java.util.*;

public class basics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int v = sc.nextInt();
        int e = sc.nextInt();

        List<List<Integer>> adj = new ArrayList<>(v);
        System.out.println(adj.size());

        for (int i = 0; i <= v; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < e; i++) {
            int v1 = sc.nextInt();
            int v2 = sc.nextInt();
            adj.get(v1).add(v2);
            adj.get(v2).add(v1);
        }

        // 6 7
        // 1 2
        // 2 6
        // 6 5
        // 4 5
        // 3 4
        // 1 3
        // 1 4

        int source = sc.nextInt();

        boolean[] visited = new boolean[v+1];

        BFS(adj, visited, source);

    }

    private static void BFS(List<List<Integer>> adj, boolean[] visited, int source) {
        Queue<Integer> q = new LinkedList<>();
        q.add(source);
        visited[source] = true;

        while (!q.isEmpty()) {
            int front = q.poll();
            System.out.print(front + " ");
            for (int i : adj.get(front)) {
                if (!visited[i]) {
                    q.offer(i);
                    visited[i] = true;
                }
            }
        }
    }
}