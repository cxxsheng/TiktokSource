package X;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0NJ2, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NJ2 {
    public final ConcurrentHashMap<String, Integer> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Integer, Integer> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Integer, Integer> LIZJ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Integer, Integer> LIZLLL = new ConcurrentHashMap<>();
    public final AtomicInteger LJ;

    public C0NJ2(int i) {
        this.LJ = new AtomicInteger(i);
    }

    public final int LIZ(int i, boolean z) {
        ConcurrentHashMap<Integer, Integer> concurrentHashMap;
        if (z) {
            concurrentHashMap = this.LIZJ;
        } else {
            concurrentHashMap = this.LIZIZ;
        }
        Integer num = concurrentHashMap.get(Integer.valueOf(i));
        if (num != null) {
            return num.intValue();
        }
        int andIncrement = this.LJ.getAndIncrement();
        concurrentHashMap.put(Integer.valueOf(i), Integer.valueOf(andIncrement));
        this.LIZLLL.put(Integer.valueOf(andIncrement), Integer.valueOf(i));
        return andIncrement;
    }
}
