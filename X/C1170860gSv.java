package X;

import android.util.SparseArray;

/* renamed from: X.0gSv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170860gSv {
    public static volatile boolean LIZ = true;
    public static final long LIZIZ = C997103oM.LIZ.LJIIIIZZ;
    public static long LIZJ = -1;
    public static final SparseArray<Long> LIZLLL = new SparseArray<>();
    public static final SparseArray<Long> LJ = new SparseArray<>();

    public static void LIZJ(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i >= 0) {
            LIZLLL.put(i, Long.valueOf(jCurrentTimeMillis));
        }
    }

    public static long LIZIZ(int i) {
        Long l = LJ.get(i);
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }

    public static void LIZ(int i) {
        SparseArray<Long> sparseArray;
        Long l;
        if (i >= 0 && (l = (sparseArray = LIZLLL).get(i)) != null && l.longValue() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
            sparseArray.put(i, -1L);
            LJ.put(i, Long.valueOf(jCurrentTimeMillis));
        }
    }
}
