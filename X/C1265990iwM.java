package X;

import android.content.Context;
import com.bytedance.crash.monitor.EventMonitor;
import com.bytedance.crash.monitor.MonitorManager;
import com.xiaomi.push.BuildConfig;

/* renamed from: X.0iwM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265990iwM {
    public static C1265990iwM LIZIZ;
    public final EventMonitor LIZ;

    public C1265990iwM(Context context) {
        EventMonitor eventMonitorCreateEventMonitor = MonitorManager.createEventMonitor(context, "8616", 4100L, 4100L, "0.0.4-rc.50");
        this.LIZ = eventMonitorCreateEventMonitor;
        eventMonitorCreateEventMonitor.setChannel(BuildConfig.BUILD_TYPE);
        C1265600ivj appMonitor = MonitorManager.getAppMonitor();
        if (appMonitor != null) {
            eventMonitorCreateEventMonitor.setDeviceId(appMonitor.getDeviceId("0"));
        }
    }
}
