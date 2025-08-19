package X;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ys8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C891930Ys8 extends C891890Ys4 {
    @Override // X.C891890Ys4, X.InterfaceC892010YsG
    public final /* bridge */ /* synthetic */ ItemMobParam LIZIZ(Map map) {
        return LIZIZ(map);
    }

    @Override // X.C891890Ys4
    /* renamed from: LIZJ */
    public final ItemMobParam LIZIZ(Map<String, ? extends Object> extraMap) {
        SearchCardUiInfo uiInfo;
        SearchDynamicPatch dynamicPatch;
        LogPbBean logPbBean;
        Map<String, String> serverLogData;
        String searchFrom;
        int iIntValue;
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        Object obj = ((LinkedHashMap) extraMap).get("extra_dynamic_card_data");
        if (!(obj instanceof DynamicCardData)) {
            obj = null;
        }
        DynamicCardData dynamicCardData = (DynamicCardData) obj;
        SearchResultParam searchResultParamLJ = C891940Ys9.LJ(extraMap);
        SearchMixFeed searchMixFeed = new SearchMixFeed();
        if (dynamicCardData != null) {
            uiInfo = dynamicCardData.getUiInfo();
        } else {
            uiInfo = null;
        }
        searchMixFeed.setCardUiInfo(uiInfo);
        searchMixFeed.setFeedType(999);
        if (dynamicCardData != null) {
            dynamicPatch = dynamicCardData.getDynamicPatch();
        } else {
            dynamicPatch = null;
        }
        searchMixFeed.setDynamicPatch(dynamicPatch);
        if (dynamicCardData != null) {
            logPbBean = dynamicCardData.getLogPbBean();
        } else {
            logPbBean = null;
        }
        searchMixFeed.setLogPb(logPbBean);
        if (dynamicCardData != null) {
            serverLogData = dynamicCardData.getServerLogData();
        } else {
            serverLogData = null;
        }
        searchMixFeed.setServerLogData(serverLogData);
        if (searchResultParamLJ != null) {
            searchFrom = searchResultParamLJ.getSearchFrom();
        } else {
            searchFrom = null;
        }
        searchMixFeed.setSearchSource(searchFrom);
        Integer numLIZJ = C891940Ys9.LIZJ(extraMap);
        if (numLIZJ != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = -1;
        }
        return C0YIB.LIZ(searchMixFeed, iIntValue, 999, C891940Ys9.LIZ(extraMap), null);
    }
}
