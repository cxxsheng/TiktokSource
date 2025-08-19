package X;

import com.bytedance.android.livesdk.interactivity.api.comment.event.QuickCommentTypeEnum;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0r0f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1576180r0f {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[QuickCommentTypeEnum.values().length];
        LIZ = iArr;
        try {
            iArr[QuickCommentTypeEnum.QUICK_COMMENT_MATCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.CommentWidget$22", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[QuickCommentTypeEnum.QUICK_COMMENT_OGC_FIXED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.int.com4.CommentWidget$22", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
