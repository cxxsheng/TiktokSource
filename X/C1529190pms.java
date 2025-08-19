package X;

import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pms, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529190pms {
    public final C1529250pmy LIZ;
    public final C1529240pmx LIZIZ;
    public final HashMap<String, String> LIZJ;

    public C1529190pms(JSONObject jSONObject, C1529250pmy c1529250pmy, C1529240pmx signature) {
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.LIZ = c1529250pmy;
        this.LIZIZ = signature;
        this.LIZJ = new HashMap<>();
        if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                String value = jSONObject.optString(key);
                HashMap<String, String> map = this.LIZJ;
                Intrinsics.checkNotNullExpressionValue(key, "key");
                Intrinsics.checkNotNullExpressionValue(value, "value");
                map.put(key, value);
            }
        }
    }
}
