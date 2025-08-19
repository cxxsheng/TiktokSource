package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.monitor.UcMonitor;

/* renamed from: X.0JCm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public /* synthetic */ class C492370JCm {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UcMonitor.MonitorType.values().length];
        LIZ = iArr;
        try {
            iArr[UcMonitor.MonitorType.StatusDuration.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.uc.se.mon.UcMonitorCache$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[UcMonitor.MonitorType.StatusRate.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.min1.ubasicbase.uc.se.mon.UcMonitorCache$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[UcMonitor.MonitorType.Duration.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.mi.me.min1.ubasicbase.uc.se.mon.UcMonitorCache$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[UcMonitor.MonitorType.CommonLog.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.mi.me.min1.ubasicbase.uc.se.mon.UcMonitorCache$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[UcMonitor.MonitorType.Event.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.mi.me.min1.ubasicbase.uc.se.mon.UcMonitorCache$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
