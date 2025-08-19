package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nhs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605290Nhs {
    public static C605550NiI LIZ(C605590NiM dto) {
        Object obj;
        Intrinsics.checkNotNullParameter(dto, "dto");
        C605550NiI c605550NiI = new C605550NiI();
        c605550NiI.LIZ = dto.LIZ();
        c605550NiI.LIZIZ = dto.LIZIZ();
        c605550NiI.LIZJ = dto.LIZJ();
        Boolean boolLIZLLL = dto.LIZLLL();
        if (boolLIZLLL == null) {
            boolLIZLLL = Boolean.FALSE;
        }
        c605550NiI.LIZLLL = boolLIZLLL;
        Map<String, Object> mapLJIL = C337620D5h.LJIL(dto.LIZJ());
        if (mapLJIL != null) {
            obj = mapLJIL.get("cart_button_new_style");
        } else {
            obj = null;
        }
        boolean z = obj instanceof String;
        return c605550NiI;
    }
}
