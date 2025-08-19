package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qhG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1564150qhG {
    @JvmStatic
    public static JSONObject LIZ(C1564200qhL data) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        Integer num = data.LIZ;
        if (num != null) {
            num.intValue();
            if (data.LIZJ != null) {
                JSONObject jSONObject = new JSONObject();
                Integer num2 = data.LIZ;
                Intrinsics.checkNotNull(num2);
                jSONObject.put("httpCode", num2.intValue());
                JSONObject jSONObject2 = data.LIZJ;
                Intrinsics.checkNotNull(jSONObject2);
                jSONObject.put("response", jSONObject2);
                JSONObject jSONObject3 = data.LIZIZ;
                if (jSONObject3 != null) {
                    jSONObject.put("header", jSONObject3);
                }
                String str = data.LIZLLL;
                if (str != null) {
                    jSONObject.put("rawResponse", str);
                }
                return jSONObject;
            }
            return null;
        }
        return null;
    }
}
