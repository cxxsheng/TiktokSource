package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.AbstractSequentialList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0ivL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265360ivL {
    public static void LIZ(File file) {
        Map mapLJJII;
        C1265600ivj appMonitor = MonitorManager.getAppMonitor();
        if (appMonitor == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.getAbsolutePath());
        sb.append("/tags.txt");
        if (new File(StringBuilderCache.release(sb)).exists()) {
            return;
        }
        if (appMonitor.getUserDataCenter().LJIILLIIL) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(file.getAbsolutePath());
            sb2.append("/tags.txt");
            NativeBridge.LJIILL(new File(StringBuilderCache.release(sb2)).getAbsolutePath());
            return;
        }
        C1264590iu6 userDataCenter = appMonitor.getUserDataCenter();
        if (NativeBridge.LJJIJIIJIL() && userDataCenter.LJIILLIIL) {
            mapLJJII = NativeBridge.LJJII();
        } else {
            mapLJJII = userDataCenter.LIZ;
        }
        if (mapLJJII.size() != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(file.getAbsolutePath());
            sb3.append("/");
            sb3.append("filters");
            sb3.append(".json");
            C1265780iw1 c1265780iw1 = new C1265780iw1(StringBuilderCache.release(sb3));
            c1265780iw1.LJIIIZ();
            c1265780iw1.LJII("filters");
            c1265780iw1.LJIIIZ();
            boolean z = true;
            for (Map.Entry entry : mapLJJII.entrySet()) {
                if (z) {
                    z = false;
                } else {
                    c1265780iw1.LJIIIIZZ();
                }
                c1265780iw1.LJII((String) entry.getKey());
                c1265780iw1.LJIIJJI((String) entry.getValue());
            }
            c1265780iw1.LJIIJ();
            c1265780iw1.LJIIJ();
            c1265780iw1.LJI();
        }
    }

    public static void LIZIZ(File file) {
        C1265600ivj appMonitor = MonitorManager.getAppMonitor();
        if (appMonitor == null) {
            return;
        }
        C1264590iu6 userDataCenter = appMonitor.getUserDataCenter();
        HashMap map = new HashMap();
        for (Object obj : ((ConcurrentHashMap) userDataCenter.LJIILIIL).keySet()) {
            JSONArray jSONArray = new JSONArray();
            AbstractSequentialList abstractSequentialList = (AbstractSequentialList) ((ConcurrentHashMap) userDataCenter.LJIILIIL).get(obj);
            if (abstractSequentialList != null) {
                synchronized (abstractSequentialList) {
                    Iterator it = abstractSequentialList.iterator();
                    while (it.hasNext()) {
                        jSONArray.put((String) it.next());
                    }
                }
            }
            map.put(obj, jSONArray);
        }
        if (map.isEmpty()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            new StringBuilder();
            FileUtils.LJIIIIZZ(new File(O.C(file.getAbsolutePath(), "/", "custom_crash_reason", ".json")), jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.dumper.CustomFilter", "dumpCustomCrashReason", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
