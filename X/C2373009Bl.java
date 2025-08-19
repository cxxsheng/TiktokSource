package X;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.09Bl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2373009Bl {
    public long LIZIZ;
    public long LIZ = Long.MAX_VALUE;
    public final Map<Long, String> LIZJ = new LinkedHashMap();
    public final Map<String, Set<Long>> LIZLLL = new HashMap();

    public final void LIZ(Long l, String str) {
        if (l != null) {
            l.longValue();
            if (str == null) {
                return;
            }
            Set hashSet = (Set) ((HashMap) this.LIZLLL).get(str);
            if (hashSet == null) {
                hashSet = new HashSet();
            }
            hashSet.add(l);
            ((HashMap) this.LIZLLL).put(str, hashSet);
        }
    }

    public final boolean LIZIZ(Long l, Long l2, String str) {
        Set set;
        if (l2 != null) {
            l2.longValue();
            if (l != null) {
                l.longValue();
                if (str == null || (set = (Set) ((HashMap) this.LIZLLL).get(str)) == null) {
                    return false;
                }
                long jMin = Math.min(l.longValue(), l2.longValue());
                long jMax = Math.max(l.longValue(), l2.longValue());
                long j = jMin + 1;
                if (j <= jMax) {
                    while (!set.contains(Long.valueOf(j))) {
                        if (j != jMax) {
                            j++;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
