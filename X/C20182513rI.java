package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13rI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20182513rI {
    public final int LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public final Map<String, String> LIZLLL;

    public C20182513rI() {
        this(-1);
    }

    public C20182513rI(int i) {
        this.LIZ = i;
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = new LinkedHashMap();
    }

    public final void LIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZLLL.put(key, value);
    }
}
