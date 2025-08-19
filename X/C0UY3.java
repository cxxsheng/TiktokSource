package X;

import java.util.HashMap;

/* renamed from: X.0UY3, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UY3 {
    public static final HashMap<Long, Long> LIZ = new HashMap<>();

    public static void LIZ(Long l, Long l2, boolean z) {
        if (l != null && l2 != null) {
            if (z) {
                LIZ.put(l, l2);
                return;
            }
            HashMap<Long, Long> map = LIZ;
            if (!map.containsKey(l)) {
                return;
            }
            map.remove(l);
        }
    }
}
