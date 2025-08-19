package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0GvO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435310GvO {
    public static C1524390pf8 LIZ(String secCId, JSONObject jSONObject, JSONObject jSONObject2) {
        int i;
        Intrinsics.checkNotNullParameter(secCId, "secCId");
        if (jSONObject == null) {
            return null;
        }
        C435210GvE c435210GvE = new C435210GvE();
        int iOptInt = jSONObject.optInt("merge_mode");
        if (iOptInt > 1) {
            i = iOptInt + 1;
        } else {
            i = iOptInt;
        }
        return new C1524390pf8(secCId, LIZIZ(c435210GvE, jSONObject, jSONObject2, "aspect", Integer.valueOf(i)), LIZIZ(c435210GvE, jSONObject, jSONObject2, "strategy_conf", Integer.valueOf(iOptInt)), LIZIZ(c435210GvE, jSONObject, jSONObject2, "plugin", Integer.valueOf(iOptInt)));
    }

    public static final C435290GvM LIZIZ(C435210GvE c435210GvE, JSONObject jSONObject, JSONObject jSONObject2, String str, Integer num) throws JSONException {
        JSONObject jSONObject3;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(str);
        JSONObject jSONObjectOptJSONObject3 = null;
        if (jSONObject2 != null) {
            jSONObjectOptJSONObject3 = jSONObject2.optJSONObject(str);
        }
        if (jSONObjectOptJSONObject2 == null || (jSONObject3 = jSONObjectOptJSONObject2.optJSONObject("conf")) == null) {
            jSONObject3 = new JSONObject();
        }
        if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("conf")) != null && (num == null || num.intValue() != 0)) {
            jSONObject3 = C435210GvE.LIZ(jSONObject3, jSONObjectOptJSONObject, num);
        }
        return new C435290GvM(jSONObject3);
    }
}
