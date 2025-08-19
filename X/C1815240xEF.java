package X;

import com.bytedance.android.xr.monitor.XrMonitorManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xEF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1815240xEF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[XrMonitorManager.MonitorRoleType.values().length];
        try {
            iArr[XrMonitorManager.MonitorRoleType.FEED_SHARE_HOST.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.mon.XrMonitorManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XrMonitorManager.MonitorRoleType.FEED_SHARE_GUEST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.mon.XrMonitorManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
