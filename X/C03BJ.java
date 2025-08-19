package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03BJ, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03BJ {
    public static final void LIZ(Map map, Map map2, Object... keys) {
        Object obj;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(keys, "keys");
        for (Object obj2 : keys) {
            if (map2 != null && (obj = map2.get(obj2)) != null) {
                map.put(obj2, obj);
            }
        }
    }
}
