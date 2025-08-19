package X;

import com.bytedance.scene.Scene;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0ISG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0ISG {
    public final JSONArray LIZ;
    public final JSONArray LIZIZ;
    public final String LIZJ;
    public final JSONObject LIZLLL;

    public C0ISG(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        JSONObject jSONObjectOptJSONObject2 = null;
        this.LIZ = (jSONObject == null || (jSONArrayOptJSONArray2 = jSONObject.optJSONArray("app_ids")) == null) ? new JSONArray() : jSONArrayOptJSONArray2;
        this.LIZIZ = (jSONObject == null || (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("app_config")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray(Scene.SCENE_SERVICE)) == null) ? new JSONArray() : jSONArrayOptJSONArray;
        this.LIZJ = (jSONObjectOptJSONObject2 == null || (strOptString = jSONObjectOptJSONObject2.optString("bdp_miniapp_version")) == null) ? "" : strOptString;
        this.LIZLLL = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("start_page")) == null) ? new JSONObject() : jSONObjectOptJSONObject;
    }
}
