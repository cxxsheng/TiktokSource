package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HCp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C441440HCp {
    public boolean LIZ;
    public int LIZIZ = 60;
    public int LIZJ = 100;
    public int LIZLLL = 7200;
    public boolean LJ;
    public List<String> LJFF;

    public C441440HCp() {
    }

    public C441440HCp(String str) {
        LIZ(str);
    }

    public final void LIZ(String str) {
        boolean z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int size = 0;
            if (jSONObject.optInt("is_monitor_alive_enable", 0) > 0) {
                z = true;
            } else {
                z = false;
            }
            this.LIZ = z;
            this.LIZIZ = jSONObject.optInt("monitor_live_interval_second", 30);
            this.LIZJ = jSONObject.optInt("max_send_start_info_num", 100);
            this.LIZLLL = jSONObject.optInt("default_send_data_interval", 7200);
            this.LJ = jSONObject.optBoolean("enable_upload_unactive_apps", false);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("upload_unactive_app_packages");
            if (jSONArrayOptJSONArray != null) {
                this.LJFF = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    try {
                        String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                        if (!TextUtils.isEmpty(string)) {
                            this.LJFF.add(string);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.ali19.mon.MonitorLiveSetting$ConfigModel", "setConfigJson", "org/json/JSONException", ProfileManager.VERSION);
                        C0HZA.LIZIZ("MonitorLiveSetting", "setConfigJson error" + e.getMessage());
                    }
                }
            }
            if (C0HZA.LIZ) {
                C0HZA.LIZIZ("MonitorLiveSetting", "enable_upload_unactive_apps : " + this.LJ);
                StringBuilder sb = new StringBuilder();
                sb.append("upload_unactive_app_packages size : ");
                List<String> list = this.LJFF;
                if (list != null) {
                    size = list.size();
                }
                sb.append(size);
                sb.append("");
                C0HZA.LIZIZ("MonitorLiveSetting", sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.ali19.mon.MonitorLiveSetting$ConfigModel", "setConfigJson", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }
}
