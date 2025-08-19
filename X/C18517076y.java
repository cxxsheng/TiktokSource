package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.076y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18517076y {
    public static final void LIZ(String key, String str, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && str.length() > 0) {
            jSONObject.put(key, str);
        }
    }
}
