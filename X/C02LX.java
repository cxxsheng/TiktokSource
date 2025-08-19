package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02LX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02LX {
    public static final String LIZ(String key, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (C618202Mn.LIZLLL(jSONObject)) {
            return C618202Mn.LIZJ(jSONObject);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(key);
        if (jSONObjectOptJSONObject != null) {
            return LIZ(key, jSONObjectOptJSONObject);
        }
        return null;
    }
}
