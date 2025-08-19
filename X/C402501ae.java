package X;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01ae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C402501ae {
    public static void LIZ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject2 != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkExpressionValueIsNotNull(itKeys, "src.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.putOpt(next, jSONObject.get(next));
            }
        }
    }
}
