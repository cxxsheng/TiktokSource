package X;

import com.bytedance.apm.ApmAgent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01wx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C540801wx {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String eventName, String str, Map map) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", 1);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("user_id", String.valueOf(str));
        JSONObject jSONObject3 = new JSONObject();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
        }
        ApmAgent.monitorEvent(eventName, jSONObject, jSONObject3, jSONObject2);
    }
}
