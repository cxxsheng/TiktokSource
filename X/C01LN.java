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

/* renamed from: X.01LN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LN {
    public static final List<Map<String, Object>> LIZ;

    static {
        List<Pair> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("collection_card", 6), TuplesKt.to("collection_footer", 1), TuplesKt.to("collection_header", 1), TuplesKt.to("collection_sort_panel", 1), TuplesKt.to("collection_empty", 0), TuplesKt.to("collection_max_notice", 0)});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        for (Pair pair : listListOf) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_collect_card_template/");
            sb.append((String) pair.getFirst());
            sb.append("/main.json");
            arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", pair.getFirst()), TuplesKt.to("url", StringBuilderCache.release(sb)), TuplesKt.to("num", pair.getSecond())));
        }
        LIZ = arrayList;
    }
}
