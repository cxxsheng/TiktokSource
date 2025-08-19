package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;

/* renamed from: X.0X2S, reason: invalid class name */
/* loaded from: classes14.dex */
public /* synthetic */ class C0X2S {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CommentColorMode.values().length];
        try {
            iArr[CommentColorMode.MODE_LIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.uti.CommentColorUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommentColorMode.MODE_DARK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com4.uti.CommentColorUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommentColorMode.MODE_LIGHT_OR_DARK.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com4.uti.CommentColorUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
