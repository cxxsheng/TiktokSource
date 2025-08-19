package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0KZs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public /* synthetic */ class C523890KZs {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[XReadableType.values().length];
        try {
            iArr[XReadableType.Number.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xb.log.mo.XReportMonitorLogMethodParamModel$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XReadableType.Int.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.xb.log.mo.XReportMonitorLogMethodParamModel$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
