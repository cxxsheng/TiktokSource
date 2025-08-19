package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18BL, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18BL {
    public final Map<String, String> LIZ = new LinkedHashMap();

    public final String LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (String) ((LinkedHashMap) this.LIZ).get(key);
    }

    public final void LIZIZ(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        String str = (String) ((LinkedHashMap) this.LIZ).get(key);
        if (str == null || str.length() == 0) {
            LIZJ(value, key);
        }
    }

    public final void LIZJ(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.put(key, value.toString());
    }
}
