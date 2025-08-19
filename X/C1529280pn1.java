package X;

import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pn1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529280pn1 {
    public final C1529300pn3 LIZ;
    public final C1529290pn2 LIZIZ;
    public final HashMap<String, String> LIZJ;

    public C1529280pn1(JSONObject jSONObject, C1529300pn3 c1529300pn3, C1529290pn2 signature) {
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.LIZ = c1529300pn3;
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
