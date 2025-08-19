package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ivK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265350ivK {
    public static void LIZJ(JSONObject jSONObject, File file) {
        String strLJFF = C1265480ivX.LJFF(new File(file, "custom.json"));
        if (strLJFF != null) {
            try {
                C1265410ivQ.LIZLLL(jSONObject, new JSONObject(strLJFF));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.dumper.CustomData", "pushTo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZIZ(File file, CrashType crashType, int i) throws JSONException {
        List<InterfaceC1264780iuP> list;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.getAbsolutePath());
        sb.append("/");
        sb.append("custom");
        sb.append(".json");
        C1265780iw1 c1265780iw1 = new C1265780iw1(StringBuilderCache.release(sb));
        c1265780iw1.LJIIIZ();
        c1265780iw1.LJII("custom");
        c1265780iw1.LJIIIZ();
        C1265600ivj appMonitor = MonitorManager.getAppMonitor();
        if (appMonitor != null) {
            List<AttachUserData> listLIZLLL = appMonitor.getUserDataCenter().LIZLLL(crashType);
            boolean zLIZ = true;
            if (listLIZLLL != null) {
                zLIZ = true;
                for (int i2 = 0; i2 < listLIZLLL.size(); i2++) {
                    AttachUserData attachUserData = listLIZLLL.get(i2);
                    try {
                        zLIZ = LIZ(c1265780iw1, attachUserData.getUserData(crashType), attachUserData.getClass().getName(), SystemClock.uptimeMillis(), zLIZ);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.cr.dumper.CustomData", "dumpAttachUserData", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
            C1264590iu6 userDataCenter = appMonitor.getUserDataCenter();
            synchronized (userDataCenter.LJIIJ) {
                list = userDataCenter.LJIIJ.getList(crashType);
            }
            if (list != null) {
                C1265410ivQ.LJIIIZ(new JSONObject(), "tid", Integer.valueOf(i));
                for (int i3 = 0; i3 < list.size(); i3++) {
                    InterfaceC1264780iuP interfaceC1264780iuP = list.get(i3);
                    try {
                        zLIZ = LIZ(c1265780iw1, interfaceC1264780iuP.getCrashInfo(), interfaceC1264780iuP.getClass().getName(), SystemClock.uptimeMillis(), zLIZ);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.cr.dumper.CustomData", "dumpAttachUserData", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
        c1265780iw1.LJIIJ();
        c1265780iw1.LJIIJ();
        c1265780iw1.LJI();
    }

    public static boolean LIZ(C1265780iw1 c1265780iw1, Map<? extends String, ? extends String> map, String str, long j, boolean z) {
        if (map != null && map.size() != 0) {
            StringBuilder sb = new StringBuilder("zz_cost_");
            sb.append(str);
            for (Map.Entry<? extends String, ? extends String> entry : map.entrySet()) {
                if (z) {
                    z = false;
                } else {
                    c1265780iw1.LJIIIIZZ();
                }
                c1265780iw1.LJII(entry.getKey());
                c1265780iw1.LJIIJJI(entry.getValue());
                sb.append("_");
                sb.append(entry.getKey());
            }
            c1265780iw1.LIZ(',');
            c1265780iw1.LJII(sb.toString());
            c1265780iw1.LIZJ(SystemClock.uptimeMillis() - j);
        }
        return z;
    }
}
