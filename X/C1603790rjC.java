package X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0rjC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1603790rjC {
    public final C1603940rjR LIZ;
    public final Map<Long, Long> LIZIZ = new HashMap();
    public final Map<String, Integer> LIZJ = new HashMap();
    public final Map<String, C2019907ow> LIZLLL = new HashMap();
    public final Map<String, Integer> LJ = new HashMap();
    public final Map<String, C2019907ow> LJFF = new HashMap();

    public C1603790rjC(C1603940rjR c1603940rjR) {
        this.LIZ = c1603940rjR;
    }

    public static C2019907ow LIZ(C1604260rjx c1604260rjx, C2019907ow c2019907ow) {
        if (c1604260rjx.LIZ() != null && c1604260rjx.LIZIZ() != null) {
            if (c2019907ow == null) {
                return new C2019907ow(System.currentTimeMillis(), 1);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - c2019907ow.LIZ > c1604260rjx.LIZIZ().longValue()) {
                return new C2019907ow(jCurrentTimeMillis, 1);
            }
            if (c2019907ow.LIZIZ < c1604260rjx.LIZ().longValue()) {
                return new C2019907ow(c2019907ow.LIZ, c2019907ow.LIZIZ + 1);
            }
            return null;
        }
        return null;
    }

    public static boolean LIZIZ(String str, Map map, Map map2) {
        Long l = (Long) map2.get(str);
        HashMap map3 = (HashMap) map;
        Integer num = (Integer) map3.get(str);
        if (l != null) {
            int iIntValue = 0;
            if (num != null) {
                if (num.intValue() > l.longValue()) {
                    return false;
                }
                iIntValue = num.intValue();
            }
            map3.put(str, Integer.valueOf(iIntValue + 1));
        }
        return true;
    }
}
