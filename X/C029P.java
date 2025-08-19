package X;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.029P, reason: invalid class name */
/* loaded from: classes.dex */
public final class C029P {
    public static final JSONObject LIZ(Pair<String, ? extends Object>... pairs) throws JSONException {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        JSONObject jSONObject = new JSONObject();
        for (Pair<String, ? extends Object> pair : pairs) {
            jSONObject.put(pair.getFirst(), pair.getSecond());
        }
        return jSONObject;
    }
}
