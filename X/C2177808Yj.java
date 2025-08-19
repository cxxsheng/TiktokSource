package X;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Yj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2177808Yj {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public static void LIZ(InterfaceC1916910zsE bizContext, String name, Map params) {
        ?? EmptyMap;
        Intrinsics.checkNotNullParameter(bizContext, "bizContext");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"poi_id", "detail_enter_page", "detail_enter_method", "product_id", "activity_id"});
        Map<String, String> map = bizContext.getInfo().g1;
        if (map != null) {
            EmptyMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                if (listListOf.contains(entry.getKey())) {
                    EmptyMap.put(entry.getKey(), entry.getValue());
                }
            }
        } else {
            EmptyMap = MapsKt__MapsKt.emptyMap();
        }
        Map mutableMap = MapsKt__MapsKt.toMutableMap(EmptyMap);
        Object obj = mutableMap.get("product_id");
        if (obj == null) {
            obj = mutableMap.get("activity_id");
        }
        mutableMap.put("product_id", obj);
        C1015280cPz.LIZJ(name, MapsKt__MapsKt.plus(params, mutableMap));
    }
}
