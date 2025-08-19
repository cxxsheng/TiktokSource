package X;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.02Jp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C610602Jp {
    public static final Map<Object, Boolean> LIZ = new ConcurrentHashMap();
    public static final Map<Object, Integer> LIZIZ = new ConcurrentHashMap();
    public static final Map<Object, Long> LIZJ = new ConcurrentHashMap();
    public static final Map<Object, Float> LIZLLL = new ConcurrentHashMap();
    public static final Map<Object, Double> LJ = new ConcurrentHashMap();
    public static final Map<Object, String> LJFF = new ConcurrentHashMap();
    public static final Map<Object, Object> LJI = new ConcurrentHashMap();
    public static final Object LJII = new Object();

    public static boolean LIZ() {
        if (C334701Bm.LIZ.getValue().intValue() != 0) {
            return true;
        }
        return false;
    }

    public static void LIZIZ() {
        ((ConcurrentHashMap) LIZ).clear();
        ((ConcurrentHashMap) LIZIZ).clear();
        ((ConcurrentHashMap) LIZJ).clear();
        ((ConcurrentHashMap) LIZLLL).clear();
        ((ConcurrentHashMap) LJ).clear();
        ((ConcurrentHashMap) LJFF).clear();
        ((ConcurrentHashMap) LJI).clear();
    }
}
