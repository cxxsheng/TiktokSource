package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0akt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951360akt {
    @JvmStatic
    public static boolean LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (((aweme != null && aweme.isAd()) || AwemeRawAdExtensions.LIZIZ(aweme) != null) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getSearchAfterPushingEnable() == 1 && C081400Cb.LIZ == 1) {
            return true;
        }
        return false;
    }
}
