package X;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Arl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280180Arl {
    public static final void LIZ(Map map, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
    }

    public static final void LIZIZ(String key, JSONObject jSONObject, Bundle extras) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(extras, "extras");
        String string = extras.getString(key);
        if (!TextUtils.isEmpty(string)) {
            jSONObject.put(key, string);
        }
    }

    public static final void LIZJ(String key, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!TextUtils.isEmpty(str)) {
            jSONObject.put(key, str);
        }
    }
}
