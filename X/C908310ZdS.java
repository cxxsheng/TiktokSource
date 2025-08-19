package X;

import android.os.Debug;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0ZdS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908310ZdS {
    public final String LIZ = "LivePlayerMonitorService";

    public final Map<String, Long> LIZ(boolean z, boolean z2) {
        HashMap map;
        IHostPerformanceMonitor iHostPerformanceMonitorLIZJ;
        Map<String, Long> memory = null;
        if (!z && !z2) {
            try {
                if (((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).getPssTotal() >= 0) {
                    map = new HashMap();
                    try {
                        map.put("mem_pss_total", Long.valueOf(((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).getPssTotal()));
                        map.put("mem_pss_dalvik", Long.valueOf(((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).getPssDalvik()));
                        memory = map;
                    } catch (Exception e) {
                        e = e;
                        memory = map;
                        CatcherTrace.reportThrowable(e, "c.b.a.l.pla7.ini.liv256", "gpsi", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e(this.LIZ, e);
                        return memory;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.a.l.pla7.ini.liv256", "gpsi", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e(this.LIZ, e);
                return memory;
            }
        }
        if (memory == null && (iHostPerformanceMonitorLIZJ = C1606010rmm.LIZIZ.LIZJ()) != null) {
            memory = iHostPerformanceMonitorLIZJ.getMemory();
        }
        if (memory == null) {
            map = new HashMap();
            Debug.getMemoryInfo(new Debug.MemoryInfo());
            map.put("mem_pss_total", Long.valueOf(r0.getTotalPss()));
            Debug.getMemoryInfo(new Debug.MemoryInfo());
            map.put("mem_pss_dalvik", Long.valueOf(r0.dalvikPss));
            return map;
        }
        return memory;
    }
}
