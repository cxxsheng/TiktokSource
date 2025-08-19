package X;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gMa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166930gMa {
    public static final Map<String, C1167010gMi> LIZ = new HashMap();

    public static C1167010gMi LIZ(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        C1167010gMi c1167010gMi = (C1167010gMi) ((HashMap) LIZ).get(keyword);
        if (c1167010gMi == null) {
            return C1166940gMb.LIZ;
        }
        return c1167010gMi;
    }
}
