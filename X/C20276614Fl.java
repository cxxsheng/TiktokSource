package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.LabelCandidate;

/* renamed from: X.14Fl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20276614Fl {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Aweme aweme) {
        LabelCandidate feedLabelCandidate;
        LabelCandidate feedLabelCandidate2;
        if (aweme != null) {
            feedLabelCandidate = aweme.getFeedLabelCandidate();
        } else {
            feedLabelCandidate = null;
        }
        if (C20276514Fk.LIZ(feedLabelCandidate)) {
            return "daily_select";
        }
        if (aweme != null) {
            feedLabelCandidate2 = aweme.getFeedLabelCandidate();
        } else {
            feedLabelCandidate2 = null;
        }
        if (!C20276514Fk.LIZJ(feedLabelCandidate2)) {
            return null;
        }
        return "weekly_select";
    }
}
