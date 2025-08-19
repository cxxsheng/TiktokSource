package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ai.fragment.ECAiSearchResultFragment;
import com.ss.android.ugc.aweme.ai.repo.ECAiSearchRequestParam;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BizData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.CardConfig;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.FeedLayer;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.FeedSection;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.PageData;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.GoodsCardFrameStruct;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ZJv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901960ZJv {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ECAiSearchRequestParam eCAiSearchRequestParam, ECSearchCommodityResponse response, ECAiSearchResultFragment eCAiSearchResultFragment) {
        String imprId;
        FeedLayer feedLayer;
        List<FeedSection> feedSections;
        GoodsCardFrameStruct goodsCardFrameStruct;
        int iHashCode;
        CardConfig cardConfig;
        Intrinsics.checkNotNullParameter(response, "response");
        LogPbBean logPb = response.getLogPb();
        if (logPb == null || (imprId = logPb.getImprId()) == null) {
            imprId = "";
        }
        C1972707hK.LIZ.LJII(response.getLogPb(), imprId);
        PageData pageDataLJJLIIIJLLLLLLLZ = response.LJJLIIIJLLLLLLLZ();
        if (pageDataLJJLIIIJLLLLLLLZ != null && (feedLayer = pageDataLJJLIIIJLLLLLLLZ.getFeedLayer()) != null && (feedSections = feedLayer.getFeedSections()) != null) {
            for (FeedSection feedSection : feedSections) {
                List<SearchAggregateCommodity> items = feedSection.getItems();
                if (items != null) {
                    for (SearchAggregateCommodity searchAggregateCommodity : items) {
                        Commodity commodity = searchAggregateCommodity.getCommodity();
                        if (commodity != null) {
                            commodity.setLogPb(response.getLogPb());
                        }
                        searchAggregateCommodity.setLogPbBean(response.getLogPb());
                        BizData bizDataLJJLIIIJLJLI = response.LJJLIIIJLJLI();
                        String str = null;
                        if (bizDataLJJLIIIJLJLI != null && (cardConfig = bizDataLJJLIIIJLJLI.getCardConfig()) != null) {
                            goodsCardFrameStruct = cardConfig.getGoodsCardFrameStruct();
                        } else {
                            goodsCardFrameStruct = null;
                        }
                        searchAggregateCommodity.setGoodsCardFrameStruct(goodsCardFrameStruct);
                        Aweme aweme = searchAggregateCommodity.getAweme();
                        if (aweme != null) {
                            aweme.setRequestId(imprId);
                        }
                        searchAggregateCommodity.setSectionId(feedSection.getSectionId());
                        if (eCAiSearchRequestParam != null) {
                            str = eCAiSearchRequestParam.keyword;
                        }
                        searchAggregateCommodity.setSearchKeyword(str);
                        if (eCAiSearchResultFragment != null) {
                            iHashCode = eCAiSearchResultFragment.hashCode();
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ai.req1.ECAiSearchResponseHelper", "pre1prd", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }
                }
            }
        }
    }
}
