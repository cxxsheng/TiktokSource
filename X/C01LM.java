package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.01LM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LM {
    public static final List<Map<String, Object>> LIZ;

    static {
        List<Pair> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("sku_specs", 1), TuplesKt.to("sku_count_stepper", 1), TuplesKt.to("sku_bottom_button", 1), TuplesKt.to("sku_base_info", 1), TuplesKt.to("sku_empty_line", 3), TuplesKt.to("sku_hint_bar", 1), TuplesKt.to("sku_poi_store", 1), TuplesKt.to("sku_top_banner", 1), TuplesKt.to("sku_car_adapter", 1), TuplesKt.to("sku_trade_mode", 1), TuplesKt.to("sku_dou_installment", 1)});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        for (Pair pair : listListOf) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_sku_pannel_template/");
            sb.append((String) pair.getFirst());
            sb.append("/main.json");
            arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", pair.getFirst()), TuplesKt.to("url", StringBuilderCache.release(sb)), TuplesKt.to("num", pair.getSecond())));
        }
        LIZ = arrayList;
    }
}
