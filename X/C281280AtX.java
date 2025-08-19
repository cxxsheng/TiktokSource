package X;

import android.app.Activity;
import com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0AtX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281280AtX {
    public static WeakReference<Activity> LIZ;
    public static C281300AtZ LIZIZ;

    public static void LIZ(String str, String str2, boolean z) {
        String str3;
        int iZk1;
        IHostPerformanceMonitor iHostPerformanceMonitorLIZJ = C1606010rmm.LIZIZ.LIZJ();
        if (iHostPerformanceMonitorLIZJ == null) {
            return;
        }
        Map<String, Long> memory = iHostPerformanceMonitorLIZJ.getMemory();
        HashMap map = new HashMap(memory.size() + 2);
        Iterator<Map.Entry<String, Long>> it = memory.entrySet().iterator();
        while (it.hasNext()) {
            map.put(it.next().getKey(), String.valueOf(r0.getValue().longValue() / 1048576.0d));
        }
        if (str != null) {
            map.put("enter_from_merge", str);
        }
        if (str2 != null) {
            map.put("enter_method", str2);
        }
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        map.put("is_anchor", str3);
        C281190AtO c281190AtOLIZLLL = C281180AtN.LIZLLL();
        if (c281190AtOLIZLLL != null) {
            iZk1 = c281190AtOLIZLLL.Zk1();
        } else {
            iZk1 = -1;
        }
        map.put("landscape_scene", String.valueOf(iZk1));
        C2359291HGy.LIZLLL().sendLog("livesdk_performance_monitor_enter_live_mem", map, new Object[0]);
    }
}
