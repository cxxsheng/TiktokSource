package X;

import com.bytedance.apm.ApmAgent;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1AHW, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AHW {
    @JvmStatic
    public static void LIZ(int i, int i2, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i2);
        jSONObject.put("first_feed_data_empty", i);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("request_id", str);
        ApmAgent.monitorStatusAndEvent("learning_feed_chunk_first_data_monitor", 0, jSONObject, null, jSONObject2);
    }

    @JvmStatic
    public static void LIZIZ(int i, int i2, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("error_msg", str);
        jSONObject2.put("request_id", str2);
        ApmAgent.monitorStatusAndEvent("learning_feed_chunk_load_monitor", i, jSONObject, null, jSONObject2);
    }
}
