package X;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fpe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C406270Fpe {
    public final Map<String, Object> LIZ;

    public C406270Fpe(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        HashMap map2 = new HashMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof InterfaceC406280Fpf) {
                map2.put(entry.getKey(), ((InterfaceC406280Fpf) value).LIZ());
            } else {
                map2.put(entry.getKey(), value);
            }
        }
        this.LIZ = map2;
    }
}
