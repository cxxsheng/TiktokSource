package X;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.052I, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C052I {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;

    public final C052H LIZ() {
        String string;
        String str = this.LIZ;
        HashMap map = (HashMap) this.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value == null || (string = value.toString()) == null) {
                string = "";
            }
            linkedHashMap.put(key, string);
        }
        return new C052H(str, linkedHashMap);
    }

    public C052I(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
        this.LIZIZ = new HashMap();
    }

    public final void LIZIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ((HashMap) this.LIZIZ).put(key, obj);
    }
}
