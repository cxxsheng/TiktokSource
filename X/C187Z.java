package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.187Z, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class C187Z {
    public final JSONObject LIZ;

    public C187Z(String type) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", type);
        this.LIZ = jSONObject;
    }
}
