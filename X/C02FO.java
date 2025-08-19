package X;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02FO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02FO {
    public static final void LIZ(JSONObject jSONObject, JSONObject json) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        Iterator<String> itKeys = json.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "json.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject.put(next, json.opt(next));
        }
    }
}
