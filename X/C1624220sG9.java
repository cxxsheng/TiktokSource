package X;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sG9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624220sG9 {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;

    public final C07YU LIZ() {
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
        return new C07YU(str, linkedHashMap);
    }

    public C1624220sG9(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
        this.LIZIZ = new HashMap();
    }

    public final void LIZJ(Pair... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        for (Pair pair : pairs) {
            if (pair != null && pair.getSecond() != null) {
                ((HashMap) this.LIZIZ).put(pair.getFirst(), pair.getSecond());
            }
        }
    }

    public final void LIZIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ((HashMap) this.LIZIZ).put(key, obj);
    }
}
