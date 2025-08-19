package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.landpage.AwemeRawAdUserExtensions;

/* renamed from: X.0qjm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565710qjm {
    public static boolean LIZIZ(Aweme aweme) {
        if (AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            String type = AwemeRawAdExtensions.LIZIZ(aweme).getType();
            int maskFormStyle = AwemeRawAdExtensions.LIZIZ(aweme).getMaskFormStyle();
            if (TextUtils.equals(type, "form") && maskFormStyle == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        if (aweme != null && aweme.isAd() && !TextUtils.isEmpty(C1564560qhv.LJII(aweme))) {
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ3 != null) {
                if (awemeRawAdLIZIZ3.isFeedPlayable() && (AwemeRawAdExtensions.LIZIZ(aweme) == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ2.pricingType != 2)) {
                    return false;
                }
                if (awemeRawAdLIZIZ3.isInteractiveVideo() && (AwemeRawAdExtensions.LIZIZ(aweme) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.pricingType != 2)) {
                    return false;
                }
            }
            if (CommonAdDataBaseUtils.LJJJLIIL(aweme) || AwemeRawAdUserExtensions.LIZIZ(awemeRawAdLIZIZ3) != null) {
                return true;
            }
            if (awemeRawAdLIZIZ3 != null && awemeRawAdLIZIZ3.getRealUserProfileAdType() > 0) {
                return true;
            }
        }
        return false;
    }
}
