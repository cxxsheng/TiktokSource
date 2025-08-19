package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Nnk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608930Nnk {
    public static C608860Nnd LIZ(C608940Nnl dto) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(dto, "dto");
        String strLIZIZ = dto.LIZIZ();
        if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
            String strLIZIZ2 = dto.LIZIZ();
            if (strLIZIZ2 == null) {
                strLIZIZ2 = "";
            }
            Long lLIZ = dto.LIZ();
            if (lLIZ != null) {
                jLongValue = lLIZ.longValue();
            } else {
                jLongValue = 0;
            }
            return new C608860Nnd(strLIZIZ2, jLongValue);
        }
        return null;
    }
}
