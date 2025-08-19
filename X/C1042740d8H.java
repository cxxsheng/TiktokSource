package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.api.CmtVhUiUpdateEvent;

/* renamed from: X.0d8H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1042740d8H {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CmtVhUiUpdateEvent.values().length];
        try {
            iArr[CmtVhUiUpdateEvent.POST_STATUS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.se.emb.CommentEmbedManager$onBindCommentViewHolder$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CmtVhUiUpdateEvent.IMAGE_PROGRESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com4.se.emb.CommentEmbedManager$onBindCommentViewHolder$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
