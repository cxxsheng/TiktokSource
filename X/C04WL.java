package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.04WL, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04WL {
    public static final Map<Long, Long> LIZ = new LinkedHashMap();
    public static boolean LIZIZ;
    public static long LIZJ;

    public static boolean LIZ(long j) {
        long jLongValue;
        if (!C04WM.LIZ.getValue().LIZ() || LIZIZ) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - LIZJ;
        Map<Long, Long> map = LIZ;
        Long lValueOf = Long.valueOf(j);
        Long l = (Long) ((LinkedHashMap) map).get(Long.valueOf(j));
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        map.put(lValueOf, Long.valueOf(jLongValue + jCurrentTimeMillis));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (((Number) entry.getValue()).longValue() > 30000) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.size() <= 0 || !C04WQ.LIZLLL) {
            return false;
        }
        return true;
    }
}
