package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aD1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930360aD1 {
    public static final void LIZ(int i, Aweme aweme) {
        int i2;
        Long adId;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!aweme.isAd()) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            i2 = 0;
                        } else {
                            i2 = 51;
                        }
                    } else {
                        i2 = 23;
                    }
                } else {
                    i2 = 21;
                }
            } else {
                i2 = 22;
            }
        } else {
            i2 = 17;
        }
        C938320aPr.LIZIZ.LIZJ(i2, aweme);
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("is_ad_event", ProfileManager.VERSION);
            pairArr[1] = TuplesKt.to("aweme_id", aweme.getAid());
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            Long creativeId = null;
            if (awemeRawAdLIZIZ != null) {
                adId = awemeRawAdLIZIZ.getAdId();
            } else {
                adId = null;
            }
            pairArr[2] = TuplesKt.to("ad_id", String.valueOf(adId));
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                creativeId = awemeRawAdLIZIZ2.getCreativeId();
            }
            pairArr[3] = TuplesKt.to("cid", String.valueOf(creativeId));
            pairArr[4] = TuplesKt.to("failed_reason", String.valueOf(i));
            iAppLogDepend.onEventV3Map("feed_show_failed", MapsKt__MapsKt.mapOf(pairArr));
        }
    }
}
