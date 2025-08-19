package X;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fod, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1145880fod extends AbstractC1106090emS {
    public static final C1145880fod LIZ = new C1145880fod();

    public final boolean LIZ(Context context, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        jSONObject.optBoolean("leave", true);
        jSONObject2.put("data", new JSONObject());
        return true;
    }
}
