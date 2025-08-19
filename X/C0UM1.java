package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.platform.aio.Severity;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UM1, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UM1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Severity.values().length];
        try {
            iArr[Severity.DEBUG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.pla.aio.StandardLogger$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Severity.INFO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.pla.aio.StandardLogger$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Severity.ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.pla.aio.StandardLogger$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
