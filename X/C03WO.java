package X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03WO, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03WO {
    public static final LinkedHashMap<String, Object> LIZ = new LinkedHashMap<>(100);

    public static void LIZ(Object info, String str) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (str == null) {
            return;
        }
        LinkedHashMap<String, Object> linkedHashMap = LIZ;
        if (linkedHashMap.get(str) == null) {
            if (linkedHashMap.size() >= 100) {
                Iterator<Map.Entry<String, Object>> it = linkedHashMap.entrySet().iterator();
                it.next();
                it.remove();
            }
            linkedHashMap.put(str, info);
            return;
        }
        linkedHashMap.remove(str);
        linkedHashMap.put(str, info);
    }
}
