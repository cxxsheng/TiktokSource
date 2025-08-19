package X;

import java.util.HashMap;

/* renamed from: X.0NWd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599400NWd {
    public static final /* synthetic */ int LJ = 0;
    public boolean LIZIZ;
    public final HashMap<Integer, Long> LIZ = new HashMap<>();
    public String LIZJ = "none";
    public int LIZLLL = -1;

    public final boolean LIZIZ() {
        if (LIZ(100, this.LIZ) != -1) {
            return true;
        }
        return false;
    }

    public static long LIZ(int i, HashMap map) {
        Long l = (Long) map.get(Integer.valueOf(i));
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }

    public final void LIZJ(int i, Long l) {
        long jCurrentTimeMillis;
        if (LIZ(i, this.LIZ) == -1) {
            Integer numValueOf = Integer.valueOf(i);
            HashMap<Integer, Long> map = this.LIZ;
            if (l != null) {
                jCurrentTimeMillis = l.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            map.put(numValueOf, Long.valueOf(jCurrentTimeMillis));
        }
    }
}
