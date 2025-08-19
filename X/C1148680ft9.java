package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ft9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148680ft9 {
    public final Map<String, String> LIZ;

    public C1148680ft9(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ = map;
    }

    public final void LIZIZ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ.putAll(map);
    }

    public final void LIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.put(key, value);
    }
}
