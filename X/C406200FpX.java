package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0FpX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C406200FpX {
    public final JSONObject LIZ;

    public C406200FpX(JSONObject map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ = map;
    }

    public final void LIZIZ(Map<String, ? extends Object> value) throws JSONException {
        Intrinsics.checkNotNullParameter(value, "value");
        for (Map.Entry<String, ? extends Object> entry : value.entrySet()) {
            this.LIZ.put(entry.getKey(), entry.getValue());
        }
    }

    public final void LIZ(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.put(key, value);
    }
}
