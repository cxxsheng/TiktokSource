package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.streak.pet.widget.FloatingViewState;

/* renamed from: X.0vTf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public /* synthetic */ class C1747920vTf {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FloatingViewState.State.values().length];
        try {
            iArr[FloatingViewState.State.INITIALIZING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.str4.pet.w.StreakFloatingViewManager$registerListeners$observer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatingViewState.State.CHECK_SHOW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.str4.pet.w.StreakFloatingViewManager$registerListeners$observer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatingViewState.State.SHOW.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.str4.pet.w.StreakFloatingViewManager$registerListeners$observer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatingViewState.State.HIDE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.str4.pet.w.StreakFloatingViewManager$registerListeners$observer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatingViewState.State.INITIALIZED_FAILED.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.i.str4.pet.w.StreakFloatingViewManager$registerListeners$observer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
