package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.ugc.aweme.EcomNonCartComponentStruct;
import com.ss.ugc.aweme.FeedComponentHideCtrl;

/* renamed from: X.0V28, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V28 {
    public static int LIZ(QModel qModel) {
        Aweme aweme;
        VideoItemParams videoItemParams;
        C1318760kJT c1318760kJT;
        VideoItemParams videoItemParams2;
        Aweme aweme2;
        FeedComponentHideCtrl feedComponentHideCtrl;
        EcomNonCartComponentStruct ecomNonCartComponentStruct;
        AwemeRawAd awemeRawAdLIZIZ;
        VideoItemParams videoItemParams3;
        boolean z = qModel instanceof VideoItemParams;
        String str = null;
        if (z && (videoItemParams3 = (VideoItemParams) qModel) != null) {
            aweme = videoItemParams3.getAweme();
        } else {
            aweme = null;
        }
        ABManager aBManager = ABManager.getInstance();
        C793170UxE c793170UxE = C793160UxD.LIZ;
        C793170UxE c793170UxE2 = (C793170UxE) aBManager.getValueSafely(true, "soft_ad_ignore_component", 31744, C793170UxE.class, c793170UxE);
        if (c793170UxE2 != null) {
            c793170UxE = c793170UxE2;
        }
        int i = 0;
        if (c793170UxE.LIZ() && aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && !awemeRawAdLIZIZ.isHardAd() && !CommonAdDataBaseUtils.LJJLIIIIJ(aweme)) {
            return 8;
        }
        if (AppContextManager.INSTANCE.isLegou()) {
            if (aweme != null && (ecomNonCartComponentStruct = aweme.ecomNonCartComponentStruct) != null) {
                str = ecomNonCartComponentStruct.rawData;
            }
            if (AwemeRawAdExtensions.LJIIZILJ(str)) {
                LegouBizServiceDefault.LJJIJLIJ().LJJIIZ();
            }
        }
        if (aweme != null && (feedComponentHideCtrl = aweme.feedComponentHideCtrl) != null && feedComponentHideCtrl.feedShopShow == 2) {
            return 8;
        }
        if (!z || (videoItemParams2 = (VideoItemParams) qModel) == null || (aweme2 = videoItemParams2.getAweme()) == null || aweme2.getEcomBelowStoreLabel() == null) {
            i = 8;
        }
        if (z && (videoItemParams = (VideoItemParams) qModel) != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
            C0V26.LIZ(c1318760kJT, i);
        }
        return i;
    }
}
