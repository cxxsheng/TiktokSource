package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ivZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265500ivZ {
    public static void LIZ(File file) throws JSONException {
        C1265600ivj appMonitor = MonitorManager.getAppMonitor();
        if (appMonitor == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        Map<String, Object> commParams = appMonitor.getCommParams();
        if (commParams != null) {
            try {
                for (String str : commParams.keySet()) {
                    if (commParams.get(str) != null) {
                        jSONObject.put(str, commParams.get(str));
                    }
                }
                if (commParams.containsKey("version_name")) {
                    jSONObject.put("crash_version_name", commParams.get("version_name"));
                }
                if (commParams.containsKey("update_version_code")) {
                    jSONObject.put("crash_update_version_code", commParams.get("update_version_code"));
                }
                if (commParams.containsKey("version_code")) {
                    jSONObject.put("crash_version_code", commParams.get("version_code"));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.dumper.CommonParamInfo", "dum", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        try {
            JSONObject mPParams = appMonitor.getMPParams();
            if (mPParams != null) {
                jSONObject.put("mp_params", mPParams);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cr.dumper.CommonParamInfo", "dum", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (jSONObject.length() > 0) {
            C1265480ivX.LJI(new File(file, "common_params.json"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }
}
