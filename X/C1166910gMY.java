package X;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gMY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166910gMY {
    public static final Map<String, C1167060gMn> LIZ = new HashMap();

    public static C1167060gMn LIZ(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        C1167060gMn c1167060gMn = (C1167060gMn) ((HashMap) LIZ).get(keyword);
        if (c1167060gMn == null) {
            return C1166920gMZ.LIZ;
        }
        return c1167060gMn;
    }
}
