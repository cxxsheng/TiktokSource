package X;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01pW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C494701pW {
    public static JSONObject LIZ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject == null) {
            return jSONObject2;
        }
        if (jSONObject2 == null) {
            return jSONObject;
        }
        JSONObject jSONObject3 = new JSONObject();
        Iterator<String> itKeys = jSONObject2.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys, "source2.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject3.put(next, jSONObject2.get(next));
        }
        Iterator<String> itKeys2 = jSONObject.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys2, "source.keys()");
        while (itKeys2.hasNext()) {
            String next2 = itKeys2.next();
            Object obj = jSONObject.get(next2);
            Intrinsics.checkExpressionValueIsNotNull(obj, "source.get(key)");
            if (!jSONObject3.has(next2)) {
                jSONObject3.put(next2, obj);
            }
        }
        return jSONObject3;
    }
}
