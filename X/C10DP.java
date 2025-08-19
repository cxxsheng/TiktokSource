package X;

import android.util.ArrayMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10DP, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10DP {
    public static final ArrayMap<String, C19250010Cp> LIZ = new ArrayMap<>();

    public static C19250010Cp LIZ(String pageKey) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        ArrayMap<String, C19250010Cp> arrayMap = LIZ;
        if (arrayMap.containsKey(pageKey)) {
            C19250010Cp c19250010Cp = arrayMap.get(pageKey);
            Intrinsics.checkNotNull(c19250010Cp);
            return c19250010Cp;
        }
        C19250010Cp c19250010Cp2 = new C19250010Cp(pageKey);
        arrayMap.put(pageKey, c19250010Cp2);
        return c19250010Cp2;
    }
}
