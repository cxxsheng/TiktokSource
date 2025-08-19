package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.constants.CommentConstants$PermissionChangeScene;

/* renamed from: X.0TCx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public /* synthetic */ class C747280TCx {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CommentConstants$PermissionChangeScene.values().length];
        try {
            iArr[CommentConstants$PermissionChangeScene.VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.uti.CommentPermissionManager$show$1$listener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommentConstants$PermissionChangeScene.PUBLISH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com4.uti.CommentPermissionManager$show$1$listener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
