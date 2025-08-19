package X;

import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;

/* renamed from: X.0NoG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609250NoG {
    public static C609240NoF LIZ(C612180Nsz c612180Nsz) {
        if (c612180Nsz == null || c612180Nsz.LJFF() == null || c612180Nsz.LIZ() == null) {
            return null;
        }
        WindowV2ProductItemVO windowV2ProductItemVOLIZIZ = C609020Nnt.LIZIZ(c612180Nsz.LJFF());
        String strLIZ = c612180Nsz.LIZ().LIZ();
        String str = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        String strLIZIZ = c612180Nsz.LIZ().LIZIZ();
        if (strLIZIZ != null) {
            str = strLIZIZ;
        }
        return new C609240NoF(windowV2ProductItemVOLIZIZ, new C609100No1(strLIZ, str), c612180Nsz.LJIIIIZZ());
    }
}
