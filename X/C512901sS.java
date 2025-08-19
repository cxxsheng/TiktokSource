package X;

import java.util.Map;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.01sS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C512901sS {
    public static final void LIZ(Map<String, Object> map, Map<String, ? extends Object> map2) {
        for (Map.Entry<String, ? extends Object> entry : map2.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (TypeIntrinsics.isMutableMap(value)) {
                Map map3 = (Map) value;
                Object obj = map.get(key);
                if (TypeIntrinsics.isMutableMap(obj)) {
                    LIZ((Map) obj, map3);
                } else {
                    map.put(key, value);
                }
            } else {
                map.put(key, value);
            }
        }
    }
}
