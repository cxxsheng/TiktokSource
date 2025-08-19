package X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0NkS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606890NkS {
    public static C606820NkL LIZ(int i) {
        ConcurrentHashMap<Integer, C606820NkL> concurrentHashMap = C606820NkL.LIZIZ;
        C606820NkL c606820NkL = concurrentHashMap.get(Integer.valueOf(i));
        if (c606820NkL == null) {
            C606820NkL c606820NkL2 = new C606820NkL(i);
            concurrentHashMap.put(Integer.valueOf(i), c606820NkL2);
            return c606820NkL2;
        }
        return c606820NkL;
    }
}
