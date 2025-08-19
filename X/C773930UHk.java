package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.comment.CommentSharePanelHorSharePanelViewHolder;

/* renamed from: X.0UHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C773930UHk {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CommentSharePanelHorSharePanelViewHolder.ShareStatus.values().length];
        try {
            iArr[CommentSharePanelHorSharePanelViewHolder.ShareStatus.SEND_STATE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.com4.CommentSharePanelHorSharePanelViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommentSharePanelHorSharePanelViewHolder.ShareStatus.SEND_MSG_STATE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.com4.CommentSharePanelHorSharePanelViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
