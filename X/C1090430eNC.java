package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eNC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090430eNC {
    public static boolean LIZ(Aweme aweme, String enterFrom) {
        AwemeRawAd awemeRawAdLIZIZ;
        boolean z;
        AwemeRawAd awemeRawAdLIZIZ2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (((aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ2.isSimilarAdShowing()) || (C13E4.LIZJ(aweme, enterFrom) && aweme != null)) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            if ((awemeRawAdLIZIZ.getAdFeedbackPanelStyle() == 1 || awemeRawAdLIZIZ.getAdFeedbackPanelStyle() == 5) && AwemeRawAdExtensions.getHasAdFeedbackTags(awemeRawAdLIZIZ)) {
                z = true;
            } else {
                z = false;
            }
            if (aweme.isAd() && z) {
                return true;
            }
            return false;
        }
        return false;
    }
}
