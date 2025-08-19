package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;

/* renamed from: X.0YQW, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YQW extends C0YQY {
    @Override // X.C0YQY
    public final Object LIZ(Object obj) {
        Aweme aweme;
        if (!(obj instanceof Aweme) || (aweme = (Aweme) obj) == null) {
            return null;
        }
        if (aweme.isAd() && C861680XkR.LIZ()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null) {
                return null;
            }
            return awemeRawAdLIZIZ.getCreativeIdStr();
        }
        if (aweme.isLive()) {
            return aweme.getGroupId();
        }
        return aweme.getAid();
    }
}
