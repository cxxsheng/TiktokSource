package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;

/* renamed from: X.0e2S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1077570e2S {
    public static final C1077570e2S LIZ = new C1077570e2S();

    public static boolean LIZ(Aweme aweme) {
        if (aweme != null && aweme.isAd() && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            return true;
        }
        return false;
    }
}
