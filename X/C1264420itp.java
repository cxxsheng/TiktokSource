package X;

import com.bytedance.crash.monitor.MonitorManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0itp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1264420itp {
    public final JSONObject LIZ;
    public JSONObject LIZIZ;
    public final String LIZJ;

    public final void LIZ() {
        C1263980it7 c1263980it7 = C1263980it7.LIZIZ;
        if (c1263980it7 != null) {
            C1265600ivj appMonitor = MonitorManager.getAppMonitor();
            if (appMonitor != null) {
                HashMap map = new HashMap();
                map.put("aid", appMonitor.getAppId());
                map.put("device_id", appMonitor.getDeviceId("0"));
                map.put("update_version_code", String.valueOf(appMonitor.getUpdateVersionCode()));
                map.put("version_code", String.valueOf(appMonitor.getVersionCode()));
                map.put(Constants.EXTRA_KEY_APP_VERSION, String.valueOf(appMonitor.getVersionName()));
                map.put("channel", appMonitor.getChannel());
                map.put("npth_version", C284240AyJ.LIZ);
                C1265410ivQ.LJIIJ(map, this.LIZ);
            }
            c1263980it7.LIZ.reportEvent(this.LIZJ, 1, this.LIZ, this.LIZIZ);
        }
    }

    public C1264420itp(String str) {
        this.LIZIZ = new JSONObject();
        this.LIZJ = str;
        this.LIZ = new JSONObject();
    }

    public C1264420itp(JSONObject jSONObject) {
        this.LIZIZ = new JSONObject();
        this.LIZJ = "crash_data_check";
        this.LIZ = jSONObject;
    }
}
