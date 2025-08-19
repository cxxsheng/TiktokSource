package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Z9Y, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z9Y {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ECSearchRequestParam eCSearchRequestParam, String str, SearchCommodityAggregateResponse response, ECSearchResultFragment eCSearchResultFragment) {
        String str2;
        int iHashCode;
        int i;
        boolean z;
        SelectStatusHelper selectStatusHelper;
        boolean z2;
        Integer resultType;
        Intrinsics.checkNotNullParameter(response, "response");
        String strLIZIZ = C1164640gIt.LIZIZ(response);
        C1972707hK.LIZ.LJII(response.getLogPb(), strLIZIZ);
        List<SearchAggregateCommodity> items = response.getItems();
        if (items != null) {
            for (SearchAggregateCommodity searchAggregateCommodity : items) {
                Commodity commodity = searchAggregateCommodity.getCommodity();
                if (commodity != null) {
                    commodity.setLogPb(response.getLogPb());
                }
                searchAggregateCommodity.setLogPbBean(response.getLogPb());
                searchAggregateCommodity.setGoodsCardFrameStruct(response.LJLI());
                Aweme aweme = searchAggregateCommodity.getAweme();
                if (aweme != null) {
                    aweme.setRequestId(strLIZIZ);
                }
                FilterViewModel filterViewModelLIZIZ = null;
                if (eCSearchRequestParam != null) {
                    str2 = eCSearchRequestParam.keyword;
                } else {
                    str2 = null;
                }
                searchAggregateCommodity.setSearchKeyword(str2);
                if (Intrinsics.areEqual(str, "shop") && (resultType = searchAggregateCommodity.getResultType()) != null && resultType.intValue() == 9) {
                    searchAggregateCommodity.setResultType(10);
                }
                int i2 = 0;
                if (eCSearchResultFragment != null) {
                    iHashCode = eCSearchResultFragment.hashCode();
                } else {
                    iHashCode = 0;
                }
                searchAggregateCommodity.setCurrentSearchId(C1171180gTR.LIZIZ(iHashCode));
                String commonRawData = searchAggregateCommodity.getCommonRawData();
                if (commonRawData != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(commonRawData);
                        jSONObject.put("local_time", SystemClock.elapsedRealtime());
                        searchAggregateCommodity.setCommonRawData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.opt.ecs102", "pre1prd", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                GlobalDoodleConfig globalDoodleConfig = response.getGlobalDoodleConfig();
                if (globalDoodleConfig != null) {
                    i = globalDoodleConfig.resultFrom;
                } else {
                    i = 0;
                }
                searchAggregateCommodity.setResultFrom(i);
                GlobalDoodleConfig globalDoodleConfig2 = response.getGlobalDoodleConfig();
                if (globalDoodleConfig2 != null) {
                    z = globalDoodleConfig2.hasSideBar;
                } else {
                    z = false;
                }
                searchAggregateCommodity.setHasSideBar(z);
                if (eCSearchResultFragment != null) {
                    filterViewModelLIZIZ = C1187770guC.LIZIZ(eCSearchResultFragment);
                }
                SearchCommodityDynamicPatch dynamicPatch = searchAggregateCommodity.getDynamicPatch();
                if (dynamicPatch != null) {
                    GlobalDoodleConfig globalDoodleConfig3 = response.getGlobalDoodleConfig();
                    if (globalDoodleConfig3 != null) {
                        z2 = globalDoodleConfig3.hasSideBar;
                    } else {
                        z2 = false;
                    }
                    dynamicPatch.setHasSideBar(z2);
                }
                SearchCommodityDynamicPatch dynamicPatch2 = searchAggregateCommodity.getDynamicPatch();
                if (dynamicPatch2 != null) {
                    if (filterViewModelLIZIZ != null) {
                        i2 = filterViewModelLIZIZ.c;
                    }
                    dynamicPatch2.setSubBoardWidth(i2);
                }
                Integer resultType2 = searchAggregateCommodity.getResultType();
                if (resultType2 != null && resultType2.intValue() == 22 && filterViewModelLIZIZ != null && (selectStatusHelper = filterViewModelLIZIZ.l) != null) {
                    selectStatusHelper.LJIJJ(searchAggregateCommodity.getUpdateSelect());
                }
            }
        }
    }
}
