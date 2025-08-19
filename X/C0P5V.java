package X;

import com.bytedance.android.livesdk.revenue.service.livecore.IEnvEnumParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0P5V, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0P5V {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IEnvEnumParam.values().length];
        try {
            iArr[IEnvEnumParam.ENV_BOE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.livecore.MainEnv$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IEnvEnumParam.ENV_PRODUCT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.rev1.se.livecore.MainEnv$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IEnvEnumParam.ENV_TEST.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.rev1.se.livecore.MainEnv$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
