package X;

import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Deprecated(message = "will be remove, use AnnieX")
/* renamed from: X.0YxS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895230YxS {
    public final C895250YxU LIZ;
    public final JSONObject LIZIZ;
    public final JSONObject LIZJ;
    public final JSONObject LIZLLL;

    public C895230YxS(C895250YxU data, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        if (jSONObject == null || jSONObject.optJSONObject("timing") == null) {
            new JSONObject();
        }
        this.LIZIZ = (jSONObject == null || (jSONObjectOptJSONObject3 = jSONObject.optJSONObject("duration")) == null) ? new JSONObject() : jSONObjectOptJSONObject3;
        this.LIZJ = (jSONObject2 == null || (jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("timing")) == null) ? new JSONObject() : jSONObjectOptJSONObject2;
        this.LIZLLL = (jSONObject2 == null || (jSONObjectOptJSONObject = jSONObject2.optJSONObject("duration")) == null) ? new JSONObject() : jSONObjectOptJSONObject;
    }
}
