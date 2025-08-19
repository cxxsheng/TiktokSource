package X;

import Y.AObjectS334S0200000_24;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dRW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1054670dRW extends AbstractC1054570dRM {
    public final /* synthetic */ ViewOnClickListenerC1072750dug a;

    public C1054670dRW(ViewOnClickListenerC1072750dug viewOnClickListenerC1072750dug) {
        this.a = viewOnClickListenerC1072750dug;
    }

    @Override // X.InterfaceC1051350dMA
    public final void nh(C03B7 c03b7, String eventName) {
        C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new AObjectS334S0200000_24(this, c03b7, 6));
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        c1060860dbVLIZ.LIZIZ = eventName;
        c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.LIKE_COMMENT, SupportedCmtTrackChainEvents.CANCEL_LIKE_COMMENT, SupportedCmtTrackChainEvents.DISLIKE_COMMENT, SupportedCmtTrackChainEvents.CANCEL_DISLIKE_COMMENT, SupportedCmtTrackChainEvents.CLOSE_COMMENT, SupportedCmtTrackChainEvents.CLICK_COMMENT_BUTTON, SupportedCmtTrackChainEvents.POST_COMMENT, SupportedCmtTrackChainEvents.COMMENT_DURATION, SupportedCmtTrackChainEvents.TAP_COMMENT, SupportedCmtTrackChainEvents.DELETE_COMMENT, SupportedCmtTrackChainEvents.REPORT_COMMENT, SupportedCmtTrackChainEvents.COPY_COMMENT, SupportedCmtTrackChainEvents.SEARCH_COMMENT, SupportedCmtTrackChainEvents.ENTER_TEXT, SupportedCmtTrackChainEvents.POST_COMMENT_FINISH, SupportedCmtTrackChainEvents.CMT_EMOJI_BUTTON_CLICK, SupportedCmtTrackChainEvents.CHANGE_COMMENT_PANEL, SupportedCmtTrackChainEvents.SHARE_COMMENT, SupportedCmtTrackChainEvents.VIDEO_REPLY, SupportedCmtTrackChainEvents.GENERAL_EMOJI_CLICK, SupportedCmtTrackChainEvents.CLICK_PIC_COMMENT, SupportedCmtTrackChainEvents.COMMENT_ACTION, SupportedCmtTrackChainEvents.SHOW_MORE_REPLY, SupportedCmtTrackChainEvents.CLOSE_TEXT, SupportedCmtTrackChainEvents.TRENDING_SHOW);
    }
}
