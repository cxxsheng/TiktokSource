package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lottie.AnimationDelegate;
import com.ss.android.ugc.aweme.lottie.NewAnimationDelegate;

/* renamed from: X.0feR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1139560feR {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[AnimationDelegate.Mode.values().length];
        try {
            iArr[AnimationDelegate.Mode.LOTTIE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lot.LottieFileManager$getLoadLottieOb$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AnimationDelegate.Mode.ANIMAX.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lot.LottieFileManager$getLoadLottieOb$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[NewAnimationDelegate.Mode.values().length];
        try {
            iArr2[NewAnimationDelegate.Mode.LOTTIE.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.lot.LottieFileManager$getLoadLottieOb$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[NewAnimationDelegate.Mode.ANIMAX.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.lot.LottieFileManager$getLoadLottieOb$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
