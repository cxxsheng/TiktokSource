package X;

import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;

/* renamed from: X.0Z6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898610Z6y {
    public static boolean LIZ;
    public static String LIZIZ;
    public static String LIZJ;
    public static String LIZLLL;
    public static boolean LJ = true;
    public static boolean LJFF;

    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "live_search_all_goods_recommend", 31744, 0) != 0) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(SearchCommodityAggregateResponse searchCommodityAggregateResponse, boolean z) {
        String str;
        GlobalDoodleConfig globalDoodleConfig;
        GlobalDoodleConfig globalDoodleConfig2;
        String imprId;
        LogPbBean logPb;
        if (!LIZ()) {
            return;
        }
        String str2 = null;
        if (z && LIZ && TextUtils.isEmpty(LIZLLL)) {
            if (searchCommodityAggregateResponse != null && (logPb = searchCommodityAggregateResponse.getLogPb()) != null) {
                imprId = logPb.getImprId();
            } else {
                imprId = null;
            }
            LIZLLL = imprId;
        }
        if (TextUtils.isEmpty(LIZIZ)) {
            if (searchCommodityAggregateResponse != null && (globalDoodleConfig2 = searchCommodityAggregateResponse.getGlobalDoodleConfig()) != null) {
                str = globalDoodleConfig2.liveInnerSearchChangeChannel;
            } else {
                str = null;
            }
            LIZIZ = str;
            LIZ = !TextUtils.isEmpty(str);
            if (searchCommodityAggregateResponse != null && (globalDoodleConfig = searchCommodityAggregateResponse.getGlobalDoodleConfig()) != null) {
                str2 = globalDoodleConfig.liveInnerSearchChangeEnterFrom;
            }
            LIZJ = str2;
        }
    }
}
