package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform.verifiedexchange.OpenVerifiedExchangeLauncher;

/* renamed from: X.0LIO, reason: invalid class name */
/* loaded from: classes5.dex */
public /* synthetic */ class C0LIO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OpenVerifiedExchangeLauncher.VerifiedExchangeResult.values().length];
        try {
            iArr[OpenVerifiedExchangeLauncher.VerifiedExchangeResult.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ver16.OpenVerifiedExchangeLauncher$resultResolver$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OpenVerifiedExchangeLauncher.VerifiedExchangeResult.CANCEL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.ver16.OpenVerifiedExchangeLauncher$resultResolver$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OpenVerifiedExchangeLauncher.VerifiedExchangeResult.INVALID_GRANT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.o.ver16.OpenVerifiedExchangeLauncher$resultResolver$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OpenVerifiedExchangeLauncher.VerifiedExchangeResult.GRANT_NETWORK_ERR.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.o.ver16.OpenVerifiedExchangeLauncher$resultResolver$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OpenVerifiedExchangeLauncher.VerifiedExchangeResult.PARAMS_ERROR.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.o.ver16.OpenVerifiedExchangeLauncher$resultResolver$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
