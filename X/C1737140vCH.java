package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0vCH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737140vCH {
    public static boolean LIZ(Aweme aweme) {
        if (aweme != null && aweme.getAwemeType() == 68 && aweme.images != null) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme) {
        if (aweme.getStatus() != null && aweme.getStatus().isReviewed() && aweme.getStatus().isSelfSee()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(Aweme aweme) {
        if (aweme == null || aweme.getStoryGroup() == null || aweme.getStoryGroup().getStoryList() == null || aweme.getStoryGroup().getStoryList().size() <= 0) {
            return false;
        }
        return true;
    }
}
