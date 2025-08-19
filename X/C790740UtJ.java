package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.DecimalFormat;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.0UtJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790740UtJ {
    public final ConcurrentHashMap<String, C788250UpI> LIZ = new ConcurrentHashMap<>();
    public final JSONObject LIZIZ = new JSONObject();
    public boolean LIZJ = false;

    public final C788250UpI LIZIZ(String str) {
        if (!this.LIZ.isEmpty() && this.LIZ.containsKey(str)) {
            return this.LIZ.get(str);
        }
        return null;
    }

    public final void LIZ(String str) {
        Map<String, String> map;
        String strValueOf;
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        C788250UpI c788250UpI = this.LIZ.get(str);
        if (c788250UpI == null || (map = c788250UpI.LIZIZ) == null || TextUtils.equals(map.get("cpu_rate_for_module_available"), "true")) {
            return;
        }
        if (TextUtils.equals(map.get("cpu_time_app_on_module_start"), GeckoXAdapter.INVALID_BUCKET_ID)) {
            map.put("cpu_rate_for_module", "-3.0");
            map.put("cpu_rate_for_module_available", "true");
            return;
        }
        if (TextUtils.equals(map.get("cpu_time_app_on_module_stop"), GeckoXAdapter.INVALID_BUCKET_ID)) {
            return;
        }
        double d6 = -1.0d;
        try {
            try {
                if (!TextUtils.isEmpty(map.get("cpu_time_app_on_module_start"))) {
                    d = Double.parseDouble(map.get("cpu_time_app_on_module_start"));
                } else {
                    d = -1.0d;
                }
                if (!TextUtils.isEmpty(map.get("cpu_time_app_on_module_stop"))) {
                    d2 = Double.parseDouble(map.get("cpu_time_app_on_module_stop"));
                } else {
                    d2 = -1.0d;
                }
                if (!TextUtils.isEmpty(map.get("cpu_time_sys_on_module_start"))) {
                    d3 = Double.parseDouble(map.get("cpu_time_sys_on_module_start"));
                } else {
                    d3 = -1.0d;
                }
                if (!TextUtils.isEmpty(map.get("cpu_time_sys_on_module_stop"))) {
                    d4 = Double.parseDouble(map.get("cpu_time_sys_on_module_stop"));
                } else {
                    d4 = -1.0d;
                }
                if (d3 > 0.0d && d4 > d3) {
                    d5 = (d2 - d) / (d4 - d3);
                } else {
                    if (d3 < 0.0d || d4 < 0.0d || d < 0.0d || d2 < 0.0d) {
                        d6 = -2.0d;
                    }
                    if (d2 != d && d4 != d3) {
                        d5 = d6;
                    } else {
                        d5 = 0.0d;
                    }
                }
                strValueOf = String.valueOf(d5);
                if (d5 > 0.0d) {
                    strValueOf = new DecimalFormat("#.####").format(d5);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pe.mod13", "cal2cprat", "java/lang/Exception", ProfileManager.VERSION);
                strValueOf = String.valueOf(-1.0d);
            }
            map.put("cpu_rate_for_module", strValueOf);
            map.put("cpu_rate_for_module_available", "true");
        } catch (Throwable th) {
            map.put("cpu_rate_for_module", String.valueOf(-1.0d));
            map.put("cpu_rate_for_module_available", "true");
            throw th;
        }
    }
}
