package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.03UT, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03UT {
    public final Map<String, Map<String, Object>> LIZ = new LinkedHashMap();

    public final void LIZ(Map params, String[] eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Map<String, Map<String, Object>> map = this.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(eventName.length), 16));
        for (String str : eventName) {
            linkedHashMap.put(str, params);
        }
        map.putAll(linkedHashMap);
    }
}
