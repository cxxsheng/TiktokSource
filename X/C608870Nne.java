package X;

import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductItemDTO;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608870Nne {
    public static C608970Nno LIZ(C607040Nkh dto) {
        List<WindowV2ProductItemDTO.WindowCardHeaderLabelInfo> listLIZLLL;
        C608940Nnl c608940NnlLIZIZ;
        WindowV2ProductItemDTO windowV2ProductItemDTO;
        WindowV2ProductItemDTO windowV2ProductItemDTO2;
        Intrinsics.checkNotNullParameter(dto, "dto");
        C608900Nnh c608900NnhLIZ = dto.LIZ();
        Long lLIZ = null;
        if (c608900NnhLIZ != null && (windowV2ProductItemDTO2 = c608900NnhLIZ.LIZ) != null) {
            listLIZLLL = windowV2ProductItemDTO2.LIZLLL();
        } else {
            listLIZLLL = null;
        }
        C608970Nno c608970Nno = new C608970Nno(listLIZLLL);
        C608900Nnh c608900NnhLIZ2 = dto.LIZ();
        if (c608900NnhLIZ2 != null && (windowV2ProductItemDTO = c608900NnhLIZ2.LIZ) != null) {
            C609020Nnt.LIZ(windowV2ProductItemDTO, c608970Nno);
        }
        C608900Nnh c608900NnhLIZ3 = dto.LIZ();
        if (c608900NnhLIZ3 != null) {
            lLIZ = c608900NnhLIZ3.LIZ();
        }
        c608970Nno.T = lLIZ;
        C608900Nnh c608900NnhLIZ4 = dto.LIZ();
        if (c608900NnhLIZ4 != null && (c608940NnlLIZIZ = c608900NnhLIZ4.LIZIZ()) != null) {
            c608970Nno.S = C608930Nnk.LIZ(c608940NnlLIZIZ);
        }
        return c608970Nno;
    }
}
