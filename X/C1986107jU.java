package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;

/* renamed from: X.07jU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1986107jU {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ(Aweme aweme) {
        Long creativeId;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
            return creativeId.longValue();
        }
        return 0L;
    }
}
