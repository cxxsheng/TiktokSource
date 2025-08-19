package X;

import java.util.Iterator;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pQZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1515360pQZ {
    public static final C1515360pQZ LIZ = new C1515360pQZ();

    public static JSONObject LIZ(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            if (!jSONObject.has("data")) {
                JSONObject jSONObjectPutOpt = new JSONObject().putOpt("data", jSONObject);
                Intrinsics.checkExpressionValueIsNotNull(jSONObjectPutOpt, "JSONObject().putOpt(\"data\", param)");
                return jSONObjectPutOpt;
            }
            return jSONObject;
        }
        return new JSONObject();
    }

    public static JSONObject LIZIZ(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            Regex regex = new Regex("([A-Z])");
            JSONObject jSONObject2 = new JSONObject();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkExpressionValueIsNotNull(itKeys, "param.keys()");
            while (itKeys.hasNext()) {
                String k = itKeys.next();
                Intrinsics.checkExpressionValueIsNotNull(k, "k");
                String strReplace = regex.replace(k, "_$0");
                if (strReplace != null) {
                    String lowerCase = strReplace.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
                    jSONObject2.putOpt(lowerCase, jSONObject.get(k));
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
            }
            return jSONObject2;
        }
        return new JSONObject();
    }
}
