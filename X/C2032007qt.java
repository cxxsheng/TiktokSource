package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07qt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2032007qt {
    @JvmStatic
    public static boolean LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || AwemeRawAdExtensions.LIZIZ(aweme) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isFeedPlayable()) {
            return false;
        }
        return true;
    }
}
