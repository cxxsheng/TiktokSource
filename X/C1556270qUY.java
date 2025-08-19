package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0qUY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1556270qUY {
    @JvmStatic
    public static String LIZ(Aweme aweme) {
        String lightWebUrl;
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null || (lightWebUrl = awemeRawAdLIZIZ.getLightWebUrl()) == null) {
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ2 != null) {
                    return awemeRawAdLIZIZ2.getQponLightUrl();
                }
                return null;
            }
            return lightWebUrl;
        }
        return null;
    }
}
