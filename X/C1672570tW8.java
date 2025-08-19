package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.gesture.LPModalGestureDetector;

/* renamed from: X.0tW8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1672570tW8 {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[LPModalGestureDetector.SwipeDirection.values().length];
        try {
            iArr[LPModalGestureDetector.SwipeDirection.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.long_press.pre.FeedLongPressPlayControlModalPresenter$gestureCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LPModalGestureDetector.SwipeDirection.UP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.long_press.pre.FeedLongPressPlayControlModalPresenter$gestureCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LPModalGestureDetector.SwipeDirection.DOWN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.long_press.pre.FeedLongPressPlayControlModalPresenter$gestureCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[LPModalGestureDetector.Area.values().length];
        try {
            iArr2[LPModalGestureDetector.Area.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.f.long_press.pre.FeedLongPressPlayControlModalPresenter$gestureCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[LPModalGestureDetector.Area.START.ordinal()] = 2;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.f.long_press.pre.FeedLongPressPlayControlModalPresenter$gestureCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[LPModalGestureDetector.Area.END.ordinal()] = 3;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.f.long_press.pre.FeedLongPressPlayControlModalPresenter$gestureCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
