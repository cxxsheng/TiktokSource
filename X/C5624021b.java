package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.021b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5624021b {
    public static final void LIZ(Map<Integer, C5625021c> map, Map<Integer, C5625021c> map2) {
        for (Map.Entry<Integer, C5625021c> entry : map2.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            C5625021c value = entry.getValue();
            C5625021c c5625021c = (C5625021c) ((LinkedHashMap) map).get(Integer.valueOf(iIntValue));
            if (c5625021c == null) {
                map.put(Integer.valueOf(iIntValue), value);
            } else {
                float f = value.LIZ;
                if (f > c5625021c.LIZ) {
                    c5625021c.LIZ = f;
                }
                c5625021c.LIZLLL.putAll(value.LIZLLL);
                map.put(Integer.valueOf(iIntValue), c5625021c);
            }
        }
    }
}
