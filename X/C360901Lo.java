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

/* renamed from: X.01Lo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C360901Lo {
    public static final List<Map<String, Object>> LIZ;

    static {
        List<Pair> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("product_line", 3), TuplesKt.to("extend_line_normal", 3), TuplesKt.to("product_line_fold_status_desc", 3), TuplesKt.to("order_list_head_bg", 1), TuplesKt.to("people_line", 3), TuplesKt.to("price_line", 3), TuplesKt.to("guess_you_like_title", 1), TuplesKt.to("button_line", 3), TuplesKt.to("product_line_more", 3), TuplesKt.to("order_list_tabbar", 1), TuplesKt.to("often_buy_shop", 1), TuplesKt.to("order_list_node_empty", 1), TuplesKt.to("newer_coupon", 0), TuplesKt.to("default_empty", 1), TuplesKt.to("shop_line", 3), TuplesKt.to("order_list_head_search", 1)});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        for (Pair pair : listListOf) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecommerce_order_list_component/");
            sb.append((String) pair.getFirst());
            sb.append("/main.json");
            arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", pair.getFirst()), TuplesKt.to("url", StringBuilderCache.release(sb)), TuplesKt.to("num", pair.getSecond())));
        }
        LIZ = arrayList;
    }
}
