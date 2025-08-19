package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;

/* renamed from: X.0tBb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659840tBb {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Aweme aweme, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (!C193I.LJIIJJI(str) || aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getAdSourceType() != 2) {
            if (C193I.LJIIJJI(str)) {
                if (aweme == null) {
                    return null;
                }
                if (AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                    return "mandatory_ad";
                }
            }
            if (aweme == null) {
                return null;
            }
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null && awemeRawAdLIZIZ2.isHardAd()) {
                return "mandatory_ad";
            }
            if (AwemeRawAdExtensions.LIZIZ(aweme) == null) {
                return null;
            }
        }
        return "soft_ad";
    }
}
