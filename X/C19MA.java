package X;

import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.desc.config.DescViewMaxLinesExp;
import com.ss.android.ugc.aweme.feed.mensa.config.LineCountBrandHardAdAB;
import com.ss.android.ugc.aweme.feed.mensa.config.LineCountHardAdAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.ugc.aweme.FeedComponentHideCtrl;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;

/* renamed from: X.19MA, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19MA {
    public static int LIZ(Aweme aweme, String str) {
        FeedComponentHideCtrl feedComponentHideCtrl;
        int i;
        if (LargeFontModeService.LIZ() != null && LargeFontModeService.LIZ().isLargeFontMode() && LargeFontModeService.LIZ().inFeatureListExperimentGroup2()) {
            return 2;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            if (!CommonAdUtilsKt.LJIIJ(aweme)) {
                if (awemeRawAdLIZIZ.getDescMaxLine() > 0) {
                    return awemeRawAdLIZIZ.getDescMaxLine();
                }
                int iIntValue = ((Number) LineCountHardAdAB.LIZ.getValue()).intValue();
                if (awemeRawAdLIZIZ.isHardAd() && iIntValue > 0) {
                    return iIntValue;
                }
            }
            if (CommonAdUtilsKt.LJIIJ(aweme)) {
                int iIntValue2 = ((Number) LineCountBrandHardAdAB.LIZ.getValue()).intValue();
                if (awemeRawAdLIZIZ.isHardAd() && iIntValue2 > 0) {
                    return iIntValue2;
                }
            }
        }
        if ("homepage_hot".equals(str) && aweme != null && (feedComponentHideCtrl = aweme.feedComponentHideCtrl) != null && (i = feedComponentHideCtrl.feedTitleLineNum) > 0 && i <= 4) {
            return i;
        }
        int iIntValue3 = ((Number) DescViewMaxLinesExp.LIZ.getValue()).intValue();
        if (iIntValue3 <= 0) {
            return 4;
        }
        return iIntValue3;
    }
}
