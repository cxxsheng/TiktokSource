package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0eHW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1086910eHW {
    public static boolean LIZIZ(Aweme aweme) {
        if (aweme != null && aweme.getAwemeType() == 2) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(Aweme aweme) {
        if (aweme != null && aweme.getStatus() != null && aweme.getStatus().isReviewed() && aweme.getStatus().isSelfSee()) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(Aweme aweme) {
        if (LIZIZ(aweme)) {
            if (aweme != null && aweme.getAuthor() != null && aweme.getImageInfos() != null && !aweme.getImageInfos().isEmpty()) {
                return true;
            }
            return false;
        }
        if (aweme != null && aweme.getAuthor() != null && aweme.getVideo() != null) {
            return true;
        }
        return false;
    }
}
