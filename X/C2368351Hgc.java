package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lottie.RenderMode;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1Hgc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public /* synthetic */ class C2368351Hgc {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RenderMode.values().length];
        LIZ = iArr;
        try {
            iArr[RenderMode.HARDWARE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lot.LottieAnimationView$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[RenderMode.SOFTWARE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lot.LottieAnimationView$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[RenderMode.AUTOMATIC.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lot.LottieAnimationView$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
