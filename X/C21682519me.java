package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21682519me {
    public static final /* synthetic */ int LIZJ = 0;
    public final int LIZ;
    public final JSONArray LIZIZ;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", this.LIZ);
        JSONArray jSONArray = this.LIZIZ;
        if (jSONArray != null) {
            jSONObject.put("config_ids", jSONArray);
        }
        return jSONObject;
    }

    public final JSONObject LIZIZ(Object value) throws JSONException {
        Intrinsics.checkNotNullParameter(value, "value");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", this.LIZ);
        jSONObject.put("value", value);
        JSONArray jSONArray = this.LIZIZ;
        if (jSONArray != null) {
            jSONObject.put("config_ids", jSONArray);
        }
        return jSONObject;
    }

    public C21682519me(JSONArray jSONArray, int i) {
        this.LIZ = i;
        this.LIZIZ = jSONArray;
    }
}
