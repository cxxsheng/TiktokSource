package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.072J, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C072J {
    public static final void LIZ(String key, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && str.length() > 0) {
            jSONObject.put(key, str);
        }
    }
}
