package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ivP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265400ivP {
    public static void LIZIZ(JSONObject jSONObject) {
        C1265600ivj appMonitor = MonitorManager.getAppMonitor();
        if (appMonitor == null) {
            return;
        }
        ConcurrentHashMap<Integer, String> concurrentHashMap = appMonitor.getUserDataCenter().LIZIZ;
        JSONObject jSONObject2 = new JSONObject();
        if (concurrentHashMap != null) {
            try {
                if (concurrentHashMap.size() > 0) {
                    for (Integer num : concurrentHashMap.keySet()) {
                        jSONObject2.put(String.valueOf(num), concurrentHashMap.get(num));
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.dumper.SdkInfo", "pushTo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        C1264590iu6 userDataCenter = appMonitor.getUserDataCenter();
        userDataCenter.getClass();
        JSONObject jSONObject3 = new JSONObject(userDataCenter.LIZJ);
        try {
            if (!C1265410ivQ.LJII(jSONObject2)) {
                jSONObject.put("sdk_info", jSONObject2);
            }
            if (!C1265410ivQ.LJII(jSONObject3)) {
                jSONObject.put("inner_sdk", jSONObject3);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.cr.dumper.SdkInfo", "pushTo", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZ(File file) {
        boolean z;
        C1265600ivj appMonitor = MonitorManager.getAppMonitor();
        if (appMonitor == null) {
            return;
        }
        new StringBuilder();
        C1265780iw1 c1265780iw1 = new C1265780iw1(O.C(file.getAbsolutePath(), "/sdk_info.json"));
        c1265780iw1.LJIIIZ();
        ConcurrentHashMap<Integer, String> concurrentHashMap = appMonitor.getUserDataCenter().LIZIZ;
        boolean z2 = true;
        if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
            c1265780iw1.LJII("sdk_info");
            c1265780iw1.LJIIIZ();
            z = true;
            for (Integer num : concurrentHashMap.keySet()) {
                if (z) {
                    z = false;
                } else {
                    c1265780iw1.LJIIIIZZ();
                }
                c1265780iw1.LJII(String.valueOf(num));
                c1265780iw1.LJIIJJI(String.valueOf(concurrentHashMap.get(num)));
            }
            c1265780iw1.LJIIJ();
        } else {
            z = true;
        }
        JSONObject jSONObject = new JSONObject(appMonitor.getUserDataCenter().LIZJ);
        if (jSONObject.length() > 0) {
            if (!z) {
                c1265780iw1.LJIIIIZZ();
            }
            c1265780iw1.LJII("inner_sdk");
            c1265780iw1.LJIIIZ();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    String string = JSONObjectProtectorUtils.getString(jSONObject, next);
                    if (z2) {
                        z2 = false;
                    } else {
                        c1265780iw1.LJIIIIZZ();
                    }
                    c1265780iw1.LJII(next);
                    c1265780iw1.LJIIJJI(string);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.cr.dumper.SdkInfo", "dum", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            c1265780iw1.LJIIJ();
        }
        c1265780iw1.LJIIJ();
        c1265780iw1.LJI();
    }

    public static void LIZJ(JSONObject jSONObject, File file) {
        String strLJFF = C1265480ivX.LJFF(new File(file, "sdk_info.json"));
        if (strLJFF != null) {
            try {
                C1265410ivQ.LIZLLL(jSONObject, new JSONObject(strLJFF));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.dumper.SdkInfo", "pushTo", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }
}
