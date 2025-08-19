package X;

import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryManager;
import com.ss.android.ugc.aweme.search.helper.SearchPoiInfoHelper;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gLW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166270gLW {
    public static C1166280gLX LIZ;

    public static String LIZ() {
        String strLIZ;
        C1166280gLX c1166280gLX = LIZ;
        if (c1166280gLX == null || (strLIZ = c1166280gLX.LIZ()) == null) {
            return "0";
        }
        return strLIZ;
    }

    public static void LIZIZ(SearchEnterParam enterParam, boolean z) {
        int iLIZIZ;
        int i;
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        List<SearchHistory> listLIZJ = SearchHistoryManager.LJ(enterParam).LIZJ();
        Intrinsics.checkNotNullExpressionValue(listLIZJ, "getSearchHistory(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZJ) {
            if (true ^ Intrinsics.areEqual(((SearchHistory) obj).LJII(), "hot_search_board")) {
                arrayList.add(obj);
            }
        }
        C895590Yy2 c895590Yy2 = C895580Yy1.LIZ;
        if (c895590Yy2.LIZIZ() != -1 && C1168140gOX.LJIIJJI(enterParam)) {
            iLIZIZ = c895590Yy2.LIZIZ();
        } else {
            iLIZIZ = 30;
        }
        List<SearchHistory> listSubList = arrayList.subList(0, Math.min(iLIZIZ, arrayList.size()));
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
        for (SearchHistory searchHistory : listSubList) {
            arrayList2.add(new C1166300gLZ(searchHistory.LIZLLL(), String.valueOf(searchHistory.LJIIJ())));
        }
        SearchPoiInfoHelper searchPoiInfoHelper = SearchPoiInfoHelper.INSTANCE;
        String videoInfoExtra = enterParam.getVideoInfoExtra();
        if (videoInfoExtra == null) {
            videoInfoExtra = "";
        }
        String searchPoiInfo = searchPoiInfoHelper.getSearchPoiInfo(videoInfoExtra);
        String strValueOf = String.valueOf(System.currentTimeMillis());
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        LIZ = new C1166280gLX(strValueOf, i, false, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2), searchPoiInfo);
    }
}
