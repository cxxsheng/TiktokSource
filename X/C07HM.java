package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07HM, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07HM {
    public final Map<String, Object> LIZ = new LinkedHashMap();

    public final void LIZJ() {
        this.LIZ.put("share_platform", "pad_pc");
    }

    public final C07HL LIZIZ() {
        String string;
        Map<String, Object> map = this.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value == null || (string = value.toString()) == null) {
                string = "";
            }
            linkedHashMap.put(key, string);
        }
        return new C07HL(linkedHashMap);
    }

    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            this.LIZ.put(key, obj);
        }
    }
}
