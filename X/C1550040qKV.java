package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qKV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1550040qKV {
    public static final void LIZ(String key, Object obj, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null && !jSONObject.has(key)) {
            jSONObject.put(key, obj);
        }
    }
}
