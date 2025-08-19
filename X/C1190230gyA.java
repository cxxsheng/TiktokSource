package X;

import bolts.Task;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0gyA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190230gyA {
    public static final HashMap<Integer, C1190220gy9> LIZ = new HashMap<>();
    public static Integer LIZIZ;

    public static void LIZ() {
        Iterator<Map.Entry<Integer, C1190220gy9>> it = LIZ.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZIZ = null;
        }
        LIZ.clear();
        LIZIZ = null;
    }

    public static C1190220gy9 LIZIZ() {
        Task<byte[]> task;
        int length;
        Task<byte[]> task2;
        byte[] result;
        HashMap<Integer, C1190220gy9> map = LIZ;
        int i = 0;
        C1190220gy9 c1190220gy9Remove = map.remove(0);
        C1190220gy9 c1190220gy9Remove2 = map.remove(1);
        if (c1190220gy9Remove2 != null && (task = c1190220gy9Remove2.LIZIZ) != null && task.isCompleted()) {
            Task<byte[]> task3 = c1190220gy9Remove2.LIZIZ;
            if (task3 != null && (result = task3.getResult()) != null) {
                length = result.length;
            } else {
                length = 0;
            }
            i = length / 1024;
            if (map.size() > 0) {
                Iterator<Map.Entry<Integer, C1190220gy9>> it = map.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry<Integer, C1190220gy9> next = it.next();
                    if (i > next.getKey().intValue() && (task2 = next.getValue().LIZIZ) != null && task2.isCompleted()) {
                        c1190220gy9Remove = next.getValue();
                        break;
                    }
                }
            }
        }
        LIZIZ = Integer.valueOf(i);
        return c1190220gy9Remove;
    }
}
