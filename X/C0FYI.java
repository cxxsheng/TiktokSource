package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FYI, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FYI extends C0FYP {
    public final Map<String, Long> LIZIZ = new LinkedHashMap();
    public final Map<String, Double> LIZJ = new LinkedHashMap();
    public final Map<String, String> LIZLLL = new LinkedHashMap();
    public final Map<String, Boolean> LJ = new LinkedHashMap();

    public final void LIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZLLL.put(key, value);
    }

    public final void LIZIZ(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LJ.put(key, Boolean.valueOf(z));
    }
}
