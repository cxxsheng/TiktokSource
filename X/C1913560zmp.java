package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.log.ReportType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0zmp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1913560zmp {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ReportType.values().length];
        try {
            iArr[ReportType.IMMEDIATELY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.dit.log.er.IDitoReporter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ReportType.STATICS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.dit.log.er.IDitoReporter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ReportType.WARNING.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lo.dit.log.er.IDitoReporter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
