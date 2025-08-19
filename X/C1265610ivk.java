package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0ivk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265610ivk {
    public static C1265610ivk LIZ;

    public static long LIZIZ() {
        try {
            C1265600ivj appMonitor = MonitorManager.getAppMonitor();
            if (appMonitor != null) {
                return appMonitor.getUserId();
            }
            return 0L;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.ru.CommonParams", "gusid", "java/lang/Throwable", ProfileManager.VERSION);
            return 0L;
        }
    }

    public static Map LIZ() {
        HashMap map = new HashMap();
        try {
            C1265600ivj appMonitor = MonitorManager.getAppMonitor();
            if (appMonitor != null) {
                map.put("aid", Integer.decode(appMonitor.getAppId()));
                map.put("channel", appMonitor.getChannel());
                map.put(Constants.EXTRA_KEY_APP_VERSION, appMonitor.getVersion().LIZLLL);
                map.put("update_version_code", Long.valueOf(appMonitor.getVersion().LIZ));
                return map;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.ru.CommonParams", "gpma", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return map;
    }
}
