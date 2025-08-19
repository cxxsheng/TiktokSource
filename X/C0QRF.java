package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.PointType;

/* renamed from: X.0QRF, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0QRF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PointType.values().length];
        try {
            iArr[PointType.EARLY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pe.ipm.RealMonitor$StepAndPointTimeInfo$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PointType.LATER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.pe.ipm.RealMonitor$StepAndPointTimeInfo$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
