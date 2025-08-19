package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.interaction.waterfall.bean.Story2CommentPostStatus;

/* renamed from: X.0dZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1059760dZj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Story2CommentPostStatus.values().length];
        try {
            iArr[Story2CommentPostStatus.STATUS_START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.wat6.com4.Story2FeedCommentListPresenter$observeVM$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Story2CommentPostStatus.STATUS_SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.int1.wat6.com4.Story2FeedCommentListPresenter$observeVM$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Story2CommentPostStatus.STATUS_FAILED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.int1.wat6.com4.Story2FeedCommentListPresenter$observeVM$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Story2CommentPostStatus.STATUS_RETRY.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.int1.wat6.com4.Story2FeedCommentListPresenter$observeVM$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
