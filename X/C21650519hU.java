package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.LogEvent;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19hU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21650519hU {
    public static String LIZ(LogEvent logEvent) {
        if (logEvent != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(logEvent.category);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(logEvent.tag);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(logEvent.timestamp);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public static void LIZIZ(JSONObject jSONObject, final boolean z) {
        if (C21667519kE.LIZIZ()) {
            return;
        }
        final JSONArray jSONArray = new JSONArray();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("event_v3");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("event_v3:");
                    sb.append(jSONObjectOptJSONObject.optString("event", ""));
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(jSONObjectOptJSONObject.optLong("local_time_ms"));
                    jSONArray.put(StringBuilderCache.release(sb));
                }
            }
        }
        C21667519kE.LIZJ("event_upload_eid", new C0H2H() { // from class: X.18OJ
            @Override // X.C0H2H
            public final Object fetch() throws JSONException {
                String str;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("$$APP_ID", String.valueOf(AppLog.getAppId()));
                    jSONObject2.put("$$EVENT_LOCAL_ID_ARRAY", jSONArray);
                    if (z) {
                        str = "success";
                    } else {
                        str = "failed";
                    }
                    jSONObject2.put("$$UPLOAD_STATUS", str);
                    return jSONObject2;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.com.uti.AppLogDevToolsUtils$5", "fet", "org/json/JSONException", ProfileManager.VERSION);
                    return jSONObject2;
                }
            }
        });
    }
}
