package X;

import android.os.Process;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0itD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1264040itD {
    public final String LIZ;
    public final String LIZIZ;
    public final Throwable LIZJ;
    public final String LIZLLL;
    public final Map<String, String> LJ;
    public final long LJFF = System.currentTimeMillis();
    public final Map<String, String> LJI;

    public final JSONObject LIZ(Header header) throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        String strLIZ = C1278270jGA.LIZ(this.LIZJ);
        try {
            jSONObject.put("event_type", "biz_exception");
            jSONObject.put("crash_time", this.LJFF);
            jSONObject.put("biz_exception_type", this.LIZ);
            jSONObject.put("app_start_time", C1264990iuk.LIZIZ());
            jSONObject.put("timestamp", this.LJFF);
            jSONObject.put("crash_md5", C1264300itd.LIZ(strLIZ));
            jSONObject.put("message", this.LIZLLL);
            jSONObject.put("crash_thread_name", this.LIZIZ);
            jSONObject.put("process_name", C442860HIb.LIZIZ());
            jSONObject.put("exception_type", 1);
            jSONObject.put("process_name", C442860HIb.LIZJ());
            jSONObject.put("app_start_time", C1264990iuk.LIZIZ());
            jSONObject.put("pid", Process.myPid());
            StackTraceElement stackTraceElement = this.LIZJ.getStackTrace()[0];
            jSONObject.put("class_ref", stackTraceElement.getClassName());
            jSONObject.put("method", stackTraceElement.getMethodName());
            jSONObject.put("line_num", stackTraceElement.getLineNumber());
            jSONObject.put("stack", strLIZ);
            C1265440ivT.LJII(jSONObject);
            C1265440ivT.LJIIIIZZ(jSONObject);
            jSONObject.put("is_background", C1265440ivT.LIZLLL());
            C1265400ivP.LIZIZ(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("filters", jSONObject2);
            for (Map.Entry<String, String> entry : this.LJ.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            if (NativeBridge.LJJIJIIJI()) {
                str = "true";
            } else {
                str = "false";
            }
            C1265410ivQ.LJIIIZ(jSONObject2, "is_64_runtime", str);
            String strOptString = header.getJson().optString("cpu_abi");
            if (!TextUtils.isEmpty(strOptString)) {
                boolean zContains = strOptString.contains("64");
                C1265410ivQ.LJIIIZ(jSONObject2, "is_x86_devices", Boolean.valueOf(strOptString.contains("86")));
                C1265410ivQ.LJIIIZ(jSONObject2, "is_64_devices", Boolean.valueOf(zContains));
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("custom");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
                jSONObject.put("custom", jSONObjectOptJSONObject);
            }
            Map<String, String> map = this.LJI;
            if (map != null) {
                for (Map.Entry<String, String> entry2 : map.entrySet()) {
                    if (entry2.getKey() != null && entry2.getValue() != null) {
                        jSONObjectOptJSONObject.put(entry2.getKey(), entry2.getValue());
                    }
                }
            }
            if (MonitorManager.getAppMonitor() != null) {
                for (Map.Entry entry3 : ((HashMap) MonitorManager.getAppMonitor().getUserDataCenter().LJ(CrashType.ENSURE)).entrySet()) {
                    jSONObjectOptJSONObject.put((String) entry3.getKey(), entry3.getValue());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.ev.BizExceptionManager$CacheException", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    public C1264040itD(String str, Throwable th, String str2, String str3, Map<String, String> map, Map<String, String> map2) {
        this.LIZ = str;
        this.LIZJ = th;
        this.LIZLLL = str2;
        this.LJ = map;
        this.LIZIZ = str3;
        this.LJI = map2;
    }
}
