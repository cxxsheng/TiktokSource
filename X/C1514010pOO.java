package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pOO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1514010pOO {
    public static final void LIZ(String str, Object obj, JSONObject jSONObject) throws JSONException {
        if (obj != null && !jSONObject.has(str)) {
            jSONObject.put(str, obj);
        }
    }
}
