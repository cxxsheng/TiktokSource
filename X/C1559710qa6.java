package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.playable.PlayableLandPageConfig;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0qa6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1559710qa6 {
    public static final /* synthetic */ C1559710qa6 LIZ = new C1559710qa6();

    public static boolean LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        User author;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getPreloadWeb() == 7) {
            PlayableLandPageConfig.Companion companion = PlayableLandPageConfig.Companion;
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            companion.getClass();
            if (PlayableLandPageConfig.Companion.LIZ(awemeRawAdLIZIZ2) && (author = aweme.getAuthor()) != null && author.isAdFake()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
