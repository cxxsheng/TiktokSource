package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12d3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19839412d3 {
    public static void LIZ(EventType eventType, C19838012cp c19838012cp, long j, long j2) throws JSONException {
        String str = c19838012cp.LIZ;
        String str2 = c19838012cp.LIZJ;
        String str3 = c19838012cp.LIZLLL;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scc_status_code", str);
            jSONObject.put("scc_error_code", str2);
            jSONObject.put("scc_error_msg", str3);
            jSONObject.put("scc_cost_time", j);
            jSONObject.put("scc_app_start_time", j2);
            jSONObject.put("source_context", "native");
            EventStatistics.LJFF(eventType.getEventCode(), jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.cloudservice.TTSccCloudServiceUtils", "reportCloudServiceResult", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TTSccCloudServiceUtils report cloud service error: ");
            sb.append(e);
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
        }
    }
}
