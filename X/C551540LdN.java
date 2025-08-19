package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;

/* renamed from: X.0LdN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551540LdN {
    public static final /* synthetic */ int LIZ = 0;

    public static Video LIZIZ(Aweme aweme) {
        Aweme awemeLIZ = LIZ(aweme);
        if (awemeLIZ != null) {
            return awemeLIZ.getVideo();
        }
        return null;
    }

    public static Aweme LIZ(Aweme aweme) {
        if (aweme != null && aweme.isForwardAweme() && aweme.getForwardItem() != null) {
            return aweme.getForwardItem();
        }
        return aweme;
    }
}
