package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0foe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1145890foe {
    public static final JSONObject LIZ(int i, String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectPut = jSONObject.put("err_code", i).put("err_message", str);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }
}
