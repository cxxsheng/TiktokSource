package X;

import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NhG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604910NhG {
    public static C598300NRx LIZIZ(C604900NhF dto) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(dto, "dto");
        C598300NRx c598300NRxLIZ = LIZ(dto);
        C604890NhE c604890NhE = StoreV2ProductItemVO.R;
        C604950NhK c604950NhKLJIIJ = dto.LJIIJ();
        if (c604950NhKLJIIJ != null) {
            strLIZ = c604950NhKLJIIJ.LIZ();
        } else {
            strLIZ = null;
        }
        c604890NhE.getClass();
        c598300NRxLIZ.f5325J = C604890NhE.LIZ(strLIZ);
        return c598300NRxLIZ;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0NRx, com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO] */
    public static C598300NRx LIZ(C604900NhF dto) {
        C605550NiI c605550NiILIZ;
        Intrinsics.checkNotNullParameter(dto, "dto");
        ?? r3 = new StoreV2ProductItemVO() { // from class: X.0NRx
            public static final /* synthetic */ int S = 0;
        };
        String strLJJIII = dto.LJJIII();
        if (strLJJIII == null) {
            strLJJIII = "";
        }
        r3.a = strLJJIII;
        String strLJJIIJ = dto.LJJIIJ();
        if (strLJJIIJ == null) {
            strLJJIIJ = "";
        }
        r3.b = strLJJIIJ;
        r3.c = dto.LJJIIJZLJL();
        String strLJIJI = dto.LJIJI();
        if (strLJIJI == null) {
            strLJIJI = "";
        }
        r3.d = strLJIJI;
        C337620D5h.LJI(dto.LJIIJJI());
        dto.LJJIJLIJ();
        List<String> listLJIILIIL = dto.LJIILIIL();
        if (listLJIILIIL == null) {
            listLJIILIIL = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(listLJIILIIL, "<set-?>");
        r3.f = listLJIILIIL;
        List<String> listLJJJIL = dto.LJJJIL();
        if (listLJJJIL == null) {
            listLJJJIL = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(listLJJJIL, "<set-?>");
        r3.A = listLJJJIL;
        r3.j = C337620D5h.LJII(dto.LJIL());
        r3.h = dto.LJJ();
        r3.i = dto.LJJI();
        r3.k = C337620D5h.LJII(dto.LJJIJIIJI());
        r3.l = dto.LJJJJ();
        r3.f5327m = dto.LJIIIIZZ();
        Boolean boolLJJJJIZL = dto.LJJJJIZL();
        if (boolLJJJJIZL != null) {
            boolLJJJJIZL.booleanValue();
        }
        r3.n = dto.LJIJJ();
        Integer numLJJIL = dto.LJJIL();
        if (numLJJIL != null) {
            numLJJIL.intValue();
        }
        r3.p = dto.LJIILJJIL();
        r3.o = dto.LJIILLIIL();
        r3.s = dto.LJJIJL();
        Integer numLJJIZ = dto.LJJIZ();
        if (numLJJIZ != null) {
            numLJJIZ.intValue();
        }
        r3.q = dto.LJJIIZ();
        r3.f5328t = dto.LJI();
        r3.v = dto.LJIILL();
        r3.z = dto.LJIIL();
        C605590NiM c605590NiMLIZLLL = dto.LIZLLL();
        if (c605590NiMLIZLLL != null) {
            c605550NiILIZ = C605290Nhs.LIZ(c605590NiMLIZLLL);
        } else {
            c605550NiILIZ = null;
        }
        r3.y = c605550NiILIZ;
        r3.D = dto.LJII();
        String strLIZ = dto.LIZ();
        if (strLIZ != null) {
            r3.B.LIZ(C605390Ni2.LIZIZ, strLIZ);
        }
        String strLIZIZ = dto.LIZIZ();
        if (strLIZIZ != null) {
            r3.B.LIZ(C605390Ni2.LIZ, strLIZIZ);
        }
        return r3;
    }
}
