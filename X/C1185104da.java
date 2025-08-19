package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.view.anim.Dimension;

/* renamed from: X.04da, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public /* synthetic */ class C1185104da {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Dimension.values().length];
        try {
            iArr[Dimension.WIDTH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.ani2.CreativePropertyAnimatorKt$addSizeAnimation$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Dimension.HEIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.t.v.ani2.CreativePropertyAnimatorKt$addSizeAnimation$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
