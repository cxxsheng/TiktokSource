package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HRY, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HRY {
    public static JSONObject LIZ() throws Throwable {
        JSONObject jSONObject = new JSONObject();
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Runtime.getRuntime().totalMemory() / 1024) / 1024);
            sb.append("MB");
            jSONObject.put("used_memory", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((Runtime.getRuntime().maxMemory() / 1024) / 1024);
            sb2.append("MB");
            jSONObject.put("total_memory", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(C444100HMv.LIZIZ()[0]);
            sb3.append("MB");
            jSONObject.put("sd_all_size", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(C444100HMv.LIZIZ()[1]);
            sb4.append("MB");
            jSONObject.put("sd_avail_size", StringBuilderCache.release(sb4));
            String strRelease = "";
            for (String str : C444100HMv.LIZ()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease);
                sb5.append(str);
                sb5.append("  ");
                strRelease = StringBuilderCache.release(sb5);
            }
            jSONObject.put("cpu_info", strRelease);
            jSONObject.put("kernel_version", C444100HMv.LIZJ()[0]);
            jSONObject.put("firmware_version", C444100HMv.LIZJ()[1]);
            jSONObject.put("model", C444100HMv.LIZJ()[2]);
            jSONObject.put("system_version", C444100HMv.LIZJ()[3]);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
