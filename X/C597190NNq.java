package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NNq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597190NNq {
    public static final Map<String, Object> LIZ(C597200NNr c597200NNr, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(c597200NNr, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(c597200NNr.V);
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(c597200NNr.S);
        linkedHashMap2.putAll(c597200NNr.T);
        linkedHashMap2.putAll(c597200NNr.U);
        linkedHashMap2.put("slice_item_states", linkedHashMap);
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("data", linkedHashMap2));
    }
}
