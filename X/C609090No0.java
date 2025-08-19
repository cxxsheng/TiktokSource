package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0No0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609090No0 {
    public static C609010Nns LIZ(C609080Nnz dto) {
        Object obj;
        Intrinsics.checkNotNullParameter(dto, "dto");
        C609010Nns c609010Nns = new C609010Nns();
        c609010Nns.LIZ = dto.LIZ();
        c609010Nns.LIZIZ = dto.LIZIZ();
        c609010Nns.LIZJ = dto.LIZJ();
        Boolean boolLIZLLL = dto.LIZLLL();
        if (boolLIZLLL == null) {
            boolLIZLLL = Boolean.FALSE;
        }
        c609010Nns.LIZLLL = boolLIZLLL;
        Map<String, Object> mapLJIL = C337620D5h.LJIL(dto.LIZJ());
        if (mapLJIL != null) {
            obj = mapLJIL.get("cart_button_new_style");
        } else {
            obj = null;
        }
        boolean z = obj instanceof String;
        return c609010Nns;
    }
}
