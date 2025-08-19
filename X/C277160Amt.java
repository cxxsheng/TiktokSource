package X;

import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.feedback.FeedbackManager;

/* renamed from: X.0Amt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277160Amt {
    public static FeedbackManager LIZ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("LiveFeedBackManager");
        if (!(c1627510sLSLJFF instanceof FeedbackManager)) {
            c1627510sLSLJFF = null;
        }
        return (FeedbackManager) c1627510sLSLJFF;
    }

    public static boolean LIZIZ(FeedItem feedItem) {
        if (feedItem != null && feedItem.type == 21) {
            return true;
        }
        return false;
    }
}
