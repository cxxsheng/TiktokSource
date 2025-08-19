package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pRi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516070pRi {
    public final String LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final String LIZLLL;

    public C1516070pRi(JSONObject jSONObject, String str) {
        jSONObject.optInt("JSSDK", 0);
        Intrinsics.checkExpressionValueIsNotNull(jSONObject.optString("__msg_type"), "msg.optString(\"__msg_type\")");
        String strOptString = jSONObject.optString("__callback_id", "");
        Intrinsics.checkExpressionValueIsNotNull(strOptString, "msg.optString(\"__callback_id\",\"\")");
        this.LIZ = strOptString;
        this.LIZIZ = str;
        this.LIZJ = jSONObject.optJSONObject("params");
        String strOptString2 = jSONObject.optString("currentUrl", "");
        Intrinsics.checkExpressionValueIsNotNull(strOptString2, "msg.optString(\"currentUrl\",\"\")");
        this.LIZLLL = strOptString2;
    }
}
