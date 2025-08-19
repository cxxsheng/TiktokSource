package X;

import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct;
import com.ss.android.ugc.aweme.lvideo.filter.model.FilterCategoryResponse;
import com.ss.android.ugc.aweme.lvideo.filter.model.FilterResultResponse;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.RecommendResp;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockBeanInfo;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockListResp;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntFeedItemInfo;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntRecommendFeedResp;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntTheaterResp;
import com.ss.ugc.aweme.AlbumInfoStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.09GE, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09GE {
    public static final Map<String, C09GN> LIZ;

    static {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C09GN[]{new C09GN() { // from class: X.09GM
            @Override // X.C09GN
            public final String LIZ() {
                return "/aweme/v1/long/video/entity";
            }

            @Override // X.C09GN
            public final boolean LIZIZ(Request request) {
                Intrinsics.checkNotNullParameter(request, "request");
                return true;
            }

            @Override // X.C09GN
            public final List<String> LIZJ(SsResponse<Object> ssResponse) {
                BlockListResp blockListResp;
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                Object objBody = ssResponse.body();
                if ((objBody instanceof BlockListResp) && (blockListResp = (BlockListResp) objBody) != null) {
                    ArrayList arrayList = new ArrayList();
                    List<BlockBeanInfo> blockList = blockListResp.getBlockList();
                    if (blockList == null || blockList.isEmpty()) {
                        arrayList.add("block_list");
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }, new C09GN() { // from class: X.09GK
            @Override // X.C09GN
            public final String LIZ() {
                return "/aweme/v1/long/video/feed";
            }

            @Override // X.C09GN
            public final boolean LIZIZ(Request request) {
                Intrinsics.checkNotNullParameter(request, "request");
                return true;
            }

            @Override // X.C09GN
            public final List<String> LIZJ(SsResponse<Object> ssResponse) {
                RecommendResp recommendResp;
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                Object objBody = ssResponse.body();
                if ((objBody instanceof RecommendResp) && (recommendResp = (RecommendResp) objBody) != null) {
                    ArrayList arrayList = new ArrayList();
                    List<C09KK> data = recommendResp.getData();
                    if (data == null || data.isEmpty()) {
                        arrayList.add("episode_list");
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }, new C09GN() { // from class: X.09GI
            @Override // X.C09GN
            public final String LIZ() {
                return "/aweme/v1/long/video/send_coupon";
            }

            @Override // X.C09GN
            public final boolean LIZIZ(Request request) {
                Intrinsics.checkNotNullParameter(request, "request");
                return true;
            }

            @Override // X.C09GN
            public final List<String> LIZJ(SsResponse<Object> ssResponse) {
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }, new C09GN() { // from class: X.09Lj
            @Override // X.C09GN
            public final String LIZ() {
                return "/aweme/v1/long/video/filter";
            }

            @Override // X.C09GN
            public final boolean LIZIZ(Request request) {
                Intrinsics.checkNotNullParameter(request, "request");
                return true;
            }

            @Override // X.C09GN
            public final List<String> LIZJ(SsResponse<Object> ssResponse) {
                FilterCategoryResponse filterCategoryResponse;
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                Object objBody = ssResponse.body();
                if ((objBody instanceof FilterCategoryResponse) && (filterCategoryResponse = (FilterCategoryResponse) objBody) != null) {
                    ArrayList arrayList = new ArrayList();
                    List<C782502uq> listLJJLIIIJLJLI = filterCategoryResponse.LJJLIIIJLJLI();
                    if (listLJJLIIIJLJLI != null && !listLJJLIIIJLJLI.isEmpty()) {
                        List<C782502uq> listLJJLIIIJLJLI2 = filterCategoryResponse.LJJLIIIJLJLI();
                        if (listLJJLIIIJLJLI2 != null) {
                            Iterator<T> it = listLJJLIIIJLJLI2.iterator();
                            while (it.hasNext()) {
                                List<C15WW> listLIZ = ((C782502uq) it.next()).LIZ();
                                if (listLIZ != null) {
                                    for (Object obj : listLIZ) {
                                        String strLIZIZ = ((C15WW) obj).LIZIZ();
                                        if (strLIZIZ == null || strLIZIZ.length() == 0) {
                                            if (obj != null) {
                                                arrayList.add("search_key");
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        arrayList.add("search_type_list");
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }, new C09GN() { // from class: X.09GD
            @Override // X.C09GN
            public final String LIZ() {
                return "/aweme/v1/long/video/ent/theater";
            }

            @Override // X.C09GN
            public final boolean LIZIZ(Request request) {
                Intrinsics.checkNotNullParameter(request, "request");
                return true;
            }

            @Override // X.C09GN
            public final List<String> LIZJ(SsResponse<Object> ssResponse) {
                EntTheaterResp entTheaterResp;
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                Object objBody = ssResponse.body();
                if ((objBody instanceof EntTheaterResp) && (entTheaterResp = (EntTheaterResp) objBody) != null) {
                    ArrayList arrayList = new ArrayList();
                    List<EntTheaterBlockStruct> blockList = entTheaterResp.getBlockList();
                    if (blockList == null || blockList.isEmpty()) {
                        arrayList.add("block_list");
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }, new C09GN() { // from class: X.09G9
            @Override // X.C09GN
            public final String LIZ() {
                return "/aweme/v1/long/video/ent/theater/feed";
            }

            @Override // X.C09GN
            public final boolean LIZIZ(Request request) {
                Intrinsics.checkNotNullParameter(request, "request");
                return true;
            }

            @Override // X.C09GN
            public final List<String> LIZJ(SsResponse<Object> ssResponse) {
                EntRecommendFeedResp entRecommendFeedResp;
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                Object objBody = ssResponse.body();
                if ((objBody instanceof EntRecommendFeedResp) && (entRecommendFeedResp = (EntRecommendFeedResp) objBody) != null) {
                    ArrayList arrayList = new ArrayList();
                    List<EntFeedItemInfo> list = entRecommendFeedResp.getList();
                    if (list == null || list.isEmpty()) {
                        arrayList.add("episode_series_list");
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }, new C09GN() { // from class: X.09GG
            @Override // X.C09GN
            public final String LIZ() {
                return "/aweme/v1/long/video/list";
            }

            @Override // X.C09GN
            public final boolean LIZIZ(Request request) {
                Intrinsics.checkNotNullParameter(request, "request");
                return true;
            }

            @Override // X.C09GN
            public final List<String> LIZJ(SsResponse<Object> ssResponse) {
                FilterResultResponse filterResultResponse;
                Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                Object objBody = ssResponse.body();
                if ((objBody instanceof FilterResultResponse) && (filterResultResponse = (FilterResultResponse) objBody) != null) {
                    ArrayList arrayList = new ArrayList();
                    List<AlbumInfoStruct> listLJJLIIIJLLLLLLLZ = filterResultResponse.LJJLIIIJLLLLLLLZ();
                    if (listLJJLIIIJLLLLLLLZ == null || listLJJLIIIJLLLLLLLZ.isEmpty()) {
                        arrayList.add("album_list");
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }});
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
        for (Object obj : listListOf) {
            linkedHashMap.put(((C09GN) obj).LIZ(), obj);
        }
        LIZ = linkedHashMap;
    }
}
