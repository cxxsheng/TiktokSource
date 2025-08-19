package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.view.base.BaseTransitionView;

/* renamed from: X.1FW5, reason: invalid class name */
/* loaded from: classes47.dex */
public /* synthetic */ class C1FW5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BaseTransitionView.State.values().length];
        try {
            iArr[BaseTransitionView.State.SHOWING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.ba.BaseTransitionView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BaseTransitionView.State.SHOWN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.t.v.ba.BaseTransitionView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BaseTransitionView.State.HIDING.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.t.v.ba.BaseTransitionView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BaseTransitionView.State.HIDE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.t.v.ba.BaseTransitionView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
