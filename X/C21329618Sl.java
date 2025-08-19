package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.api.SplashLiveEnum;

/* renamed from: X.18Sl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public /* synthetic */ class C21329618Sl {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SplashLiveEnum.values().length];
        try {
            iArr[SplashLiveEnum.LIVE_STATUS_LIVING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.mo.SplashAdLiveParam$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SplashLiveEnum.LIVE_STATUS_CLOSED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ad.spl.co.mo.SplashAdLiveParam$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
