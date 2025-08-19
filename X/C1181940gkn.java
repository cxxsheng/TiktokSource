package X;

import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateApi;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityCoinTaskBannerResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityOuterApi;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.tab.SearchCommodityTabResponse;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0gkn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1181940gkn implements SearchCommodityOuterApi {
    public static final C1181940gkn LIZ = new C1181940gkn();

    public final Task<ChunkDataStream<ECSearchCommodityResponse>> LIZIZ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Lazy<IRetrofit> lazy = SearchCommodityAggregateApi.LIZ;
        return SearchCommodityAggregateApi.LIZIZ.searchCommodityChunkListTaskV3(map, SearchCommodityAggregateApi.LIZJ);
    }

    public final Task<SearchCommodityAggregateResponse> LIZJ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Lazy<IRetrofit> lazy = SearchCommodityAggregateApi.LIZ;
        return SearchCommodityAggregateApi.LIZIZ.searchCommodityListTask(map, SearchCommodityAggregateApi.LIZJ);
    }

    public final Task<SearchCommodityAggregateResponse> LJ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Lazy<IRetrofit> lazy = SearchCommodityAggregateApi.LIZ;
        return SearchCommodityAggregateApi.LIZIZ.searchCommodityRealTimePushTask(map, SearchCommodityAggregateApi.LIZJ);
    }

    public final Task<?> LJIIIIZZ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Lazy<IRetrofit> lazy = SearchCommodityAggregateApi.LIZ;
        return SearchCommodityAggregateApi.LIZIZ.searchShopListTask(map, SearchCommodityAggregateApi.LIZJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Task<ChunkDataStream<SearchCommodityAggregateResponse>> LIZ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Lazy<IRetrofit> lazy = SearchCommodityAggregateApi.LIZ;
        if (map.containsKey("prefetch-btm")) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            String str = (String) linkedHashMap.get("prefetch-btm");
            if (str != null && StringExtKt.isNotNullOrEmpty(str)) {
                Map<String, String> map2 = SearchCommodityAggregateApi.LIZJ;
                Object obj = linkedHashMap.get("prefetch-btm");
                if (obj == null) {
                    obj = "";
                }
                map2.put("prefetch-btm", obj);
            }
        }
        return SearchCommodityAggregateApi.LIZIZ.searchCommodityChunkListTask(map, SearchCommodityAggregateApi.LIZJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Task<ECSearchCommodityResponse> LIZLLL(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Lazy<IRetrofit> lazy = SearchCommodityAggregateApi.LIZ;
        if (map.containsKey("prefetch-btm")) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            String str = (String) linkedHashMap.get("prefetch-btm");
            if (str != null && StringExtKt.isNotNullOrEmpty(str)) {
                Map<String, String> map2 = SearchCommodityAggregateApi.LIZJ;
                Object obj = linkedHashMap.get("prefetch-btm");
                if (obj == null) {
                    obj = "";
                }
                map2.put("prefetch-btm", obj);
            }
        }
        return SearchCommodityAggregateApi.LIZIZ.searchCommodityListTaskV3(map, SearchCommodityAggregateApi.LIZJ);
    }

    public final Task<SearchCommodityCoinTaskBannerResponse> LJI(String str, String str2, String str3, String str4) {
        Lazy<IRetrofit> lazy = SearchCommodityAggregateApi.LIZ;
        return SearchCommodityAggregateApi.LIZIZ.searchMarketingCoinTaskBannerTask(str, str2, str3, str4);
    }

    public final Task<SearchCommodityCoinTaskBannerResponse> LJII(String str, String str2, String str3, String str4) {
        Lazy<IRetrofit> lazy = SearchCommodityAggregateApi.LIZ;
        return SearchCommodityAggregateApi.LIZIZ.searchMarketingCoinTaskToastTask(str, str2, str3, str4);
    }

    public final Observable<SearchCommodityTabResponse> LJFF(String enterFrom, String searchSource, String tabType, String instantAddress, String query, Float f, JSONArray jSONArray, Integer num) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(instantAddress, "instantAddress");
        Intrinsics.checkNotNullParameter(query, "query");
        Lazy<IRetrofit> lazy = SearchCommodityAggregateApi.LIZ;
        return SearchCommodityAggregateApi.LIZIZ.searchCommodityTabListObservable(enterFrom, searchSource, tabType, instantAddress, query, f, jSONArray, num);
    }
}
