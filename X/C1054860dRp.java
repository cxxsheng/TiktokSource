package X;

import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dRp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054860dRp {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C03B7 c03b7, Aweme aweme, String eventName) {
        C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS549S0200000_24(aweme, c03b7, 40));
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        c1060860dbVLIZ.LIZIZ = eventName;
        c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.CLICK_COMMENT_BUTTON, SupportedCmtTrackChainEvents.CLOSE_COMMENT, SupportedCmtTrackChainEvents.COMMENT_DURATION, SupportedCmtTrackChainEvents.LIKE_COMMENT, SupportedCmtTrackChainEvents.CANCEL_LIKE_COMMENT, SupportedCmtTrackChainEvents.DISLIKE_COMMENT, SupportedCmtTrackChainEvents.CANCEL_DISLIKE_COMMENT, SupportedCmtTrackChainEvents.POST_COMMENT, SupportedCmtTrackChainEvents.POST_COMMENT_FINISH, SupportedCmtTrackChainEvents.SHOW_MORE_REPLY, SupportedCmtTrackChainEvents.REPORT_COMMENT, SupportedCmtTrackChainEvents.DELETE_COMMENT, SupportedCmtTrackChainEvents.SHARE_COMMENT);
    }
}
