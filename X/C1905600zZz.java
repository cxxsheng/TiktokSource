package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.host.perf.PerfStandard;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0zZz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1905600zZz {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PerfStandard.values().length];
        try {
            iArr[PerfStandard.UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.hos.per1.LifePerformanceService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PerfStandard.MEDIUM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.hos.per1.LifePerformanceService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
