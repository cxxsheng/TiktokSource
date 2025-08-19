package X;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.082j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20946082j {
    public static final List<Pair<String, String>> LIZ = CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to("biz_code", "Life-Biz-Code"));

    public static void LIZ(Map map, Map map2) {
        if (map2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map2.entrySet()) {
                if (StringsKt__StringsJVMKt.startsWith$default((String) entry.getKey(), "RPC-PERSIST-LANE-C", false, 2, null)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                map.put(entry2.getKey(), entry2.getValue());
            }
        }
    }
}
