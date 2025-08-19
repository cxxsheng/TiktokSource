package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.137h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C200006137h {
    public final Map<String, Object> LIZ = new LinkedHashMap();

    public final void LIZ(float f, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.put(key, Float.valueOf(f));
    }

    public final void LIZIZ(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.put(key, Float.valueOf(i));
    }

    public final void LIZJ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.put(key, value);
    }
}
