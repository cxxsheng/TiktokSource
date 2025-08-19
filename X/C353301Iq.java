package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Iq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C353301Iq {
    public static final Map<String, Object> LIZ(Map<?, ?> map) {
        Object value;
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            if ((key instanceof String) && (value = entry.getValue()) != null) {
                linkedHashMap.put(key, value);
            }
        }
        return linkedHashMap;
    }
}
