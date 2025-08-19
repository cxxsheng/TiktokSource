package X;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IUm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471570IUm {
    public static void LIZ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys = jSONObject2.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys, "it.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject.put(next, jSONObject2.get(next));
        }
    }
}
