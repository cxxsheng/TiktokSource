package X;

import java.util.Map;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.0BfV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C298060BfV {
    @JvmStatic
    public static void LIZ(int i, Map map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            for (String str : map.keySet()) {
                jSONObject.put(str, String.valueOf(map.get(str)));
            }
        }
        jSONObject.put("action", 1001);
        jSONObject.put("choice", i);
        C1866710yZG.LJI("im_msg_db_reconstruct", jSONObject);
    }
}
