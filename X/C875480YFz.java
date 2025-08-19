package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YFz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875480YFz {
    @JvmStatic
    public static final void LIZ(Bundle bundle, Aweme aweme) {
        String couponToken;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            couponToken = awemeRawAdLIZIZ.getCouponToken();
        } else {
            couponToken = null;
        }
        bundle.putString("live_ad_coupon_token", couponToken);
    }
}
