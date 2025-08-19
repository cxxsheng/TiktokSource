package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T4Y, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T4Y {
    public final Map<String, String> LIZ = new LinkedHashMap();

    public final void LIZIZ(float f, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.put(key, String.valueOf(f));
    }

    public final void LIZJ(long j, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.put(key, String.valueOf(j));
    }

    public final void LIZLLL(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, String> map = this.LIZ;
        if (str == null) {
            str = "";
        }
        map.put(key, str);
    }

    public final void LJ(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.put(key, C744960T3z.LIZ(z));
    }

    public final String LIZ(int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.put(key, String.valueOf(i));
    }
}
