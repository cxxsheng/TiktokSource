package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.view.anim.Padding;

/* renamed from: X.0O5T, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0O5T {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Padding.values().length];
        try {
            iArr[Padding.LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.ani2.CreativePropertyAnimatorKt$addPaddingAnimation$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Padding.TOP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.t.v.ani2.CreativePropertyAnimatorKt$addPaddingAnimation$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Padding.RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.t.v.ani2.CreativePropertyAnimatorKt$addPaddingAnimation$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Padding.BOTTOM.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.t.v.ani2.CreativePropertyAnimatorKt$addPaddingAnimation$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
