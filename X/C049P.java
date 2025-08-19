package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.teen.commonfeed.photos.widget.TeenListProgressBar;

/* renamed from: X.049P, reason: invalid class name */
/* loaded from: classes12.dex */
public /* synthetic */ class C049P {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TeenListProgressBar.MaskState.values().length];
        try {
            iArr[TeenListProgressBar.MaskState.ONLY_RIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ph.w.TeenListProgressBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TeenListProgressBar.MaskState.ONLY_LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.te.com12.ph.w.TeenListProgressBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TeenListProgressBar.MaskState.BOTH_SIDES.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.te.com12.ph.w.TeenListProgressBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TeenListProgressBar.MaskState.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.te.com12.ph.w.TeenListProgressBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
