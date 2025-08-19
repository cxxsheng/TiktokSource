package X;

import com.bytedance.android.live.core.activity.ActivityMonitor;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0BDG, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BDG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(JSONObject jSONObject, String str, String str2) throws JSONException {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.act.act24", "safpu", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("SchemaMonitor", e);
        }
    }

    @JvmStatic
    public static final void LIZIZ(String str, String str2, String str3, JSONObject jSONObject) throws JSONException {
        if (C459601jr.LIZ(str3) && str != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("status_code", 0);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.act.act24", "safpu", "org/json/JSONException", ProfileManager.VERSION);
                ALogger.e("SchemaMonitor", e);
            }
            LIZJ(jSONObject2, "enter_room_type", "draw");
            LIZJ(jSONObject2, "enter_method", str2);
            LIZJ(jSONObject2, "enter_from_merge", str3);
            ActivityMonitor.report("ttlive_enter_room_feed_api_result", jSONObject2, null, jSONObject);
        }
    }

    @JvmStatic
    public static final void LIZ(int i, String str, String str2, String str3, String str4, JSONObject jSONObject) {
        if (str != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("status_code", i);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.act.act24", "safpu", "org/json/JSONException", ProfileManager.VERSION);
                ALogger.e("SchemaMonitor", e);
            }
            LIZJ(jSONObject2, "enter_room_type", str4);
            if (C459601jr.LIZ(str3)) {
                LIZJ(jSONObject2, "enter_method", str2);
                LIZJ(jSONObject2, "enter_from_merge", str3);
            }
            ActivityMonitor.report("ttlive_enter_room_schema_param_result", jSONObject2, null, jSONObject);
        }
    }
}
