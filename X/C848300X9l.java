package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;

/* renamed from: X.0X9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848300X9l {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(Aweme aweme) {
        if (aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null || !awemeRawAdLIZIZ.isHardAd()) {
                return 1;
            }
            return 2;
        }
        return 0;
    }
}
