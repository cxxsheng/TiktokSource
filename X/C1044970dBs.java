package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.util.CommentUserCallbackType;

/* renamed from: X.0dBs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1044970dBs {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CommentUserCallbackType.values().length];
        try {
            iArr[CommentUserCallbackType.AVATAR_SELF.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.uti.CommentUserServiceDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommentUserCallbackType.NICK_NAME_SELF.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com4.uti.CommentUserServiceDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommentUserCallbackType.FOLLOW_STATUS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com4.uti.CommentUserServiceDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommentUserCallbackType.FOLLOWER_STATUS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com4.uti.CommentUserServiceDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommentUserCallbackType.USER_BLOCK.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com4.uti.CommentUserServiceDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommentUserCallbackType.REMARK_NAME.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.com4.uti.CommentUserServiceDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
