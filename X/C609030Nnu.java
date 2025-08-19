package X;

import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductItemDTO;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nnu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609030Nnu {
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0Nnb, com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO] */
    public static C608840Nnb LIZ(WindowV2ProductItemDTO dto) {
        boolean zBooleanValue;
        C609010Nns c609010NnsLIZ;
        Intrinsics.checkNotNullParameter(dto, "dto");
        ?? r3 = new WindowV2ProductItemVO() { // from class: X.0Nnb

            /* renamed from: O, reason: collision with root package name */
            public static final /* synthetic */ int f1890O = 0;
        };
        String strLJJ = dto.LJJ();
        String str = "";
        if (strLJJ == null) {
            strLJJ = "";
        }
        r3.a = strLJJ;
        String strLJJI = dto.LJJI();
        if (strLJJI == null) {
            strLJJI = "";
        }
        r3.b = strLJJI;
        r3.c = dto.LJJIFFI();
        String strLJIIZILJ = dto.LJIIZILJ();
        if (strLJIIZILJ == null) {
            strLJIIZILJ = "";
        }
        r3.d = strLJIIZILJ;
        r3.f = C337620D5h.LJI(dto.LJIIJJI());
        String strLJJIJIIJI = dto.LJJIJIIJI();
        if (strLJJIJIIJI != null) {
            str = strLJJIJIIJI;
        }
        r3.g = str;
        List<String> listLJIILIIL = dto.LJIILIIL();
        if (listLJIILIIL == null) {
            listLJIILIIL = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(listLJIILIIL, "<set-?>");
        r3.h = listLJIILIIL;
        List<String> listLJJIZ = dto.LJJIZ();
        if (listLJJIZ == null) {
            listLJJIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(listLJJIZ, "<set-?>");
        r3.B = listLJJIZ;
        r3.j = C337620D5h.LJII(dto.LJIJI());
        r3.i = dto.LJIJJ();
        r3.k = dto.LJIILLIIL();
        r3.l = C337620D5h.LJII(dto.LJJIIJZLJL());
        r3.f5334m = dto.LJJJ();
        r3.n = dto.LJIIIZ();
        Boolean boolLJJJIL = dto.LJJJIL();
        if (boolLJJJIL != null) {
            zBooleanValue = boolLJJJIL.booleanValue();
        } else {
            zBooleanValue = false;
        }
        r3.o = zBooleanValue;
        r3.p = dto.LJIJ();
        Integer numLJJIJIIJIL = dto.LJJIJIIJIL();
        if (numLJJIJIIJIL != null) {
            numLJJIJIIJIL.intValue();
        }
        r3.r = dto.LJJIJLIJ();
        r3.q = dto.LJIILL();
        r3.u = dto.LJJIJ();
        Integer numLJJIJIL = dto.LJJIJIL();
        if (numLJJIJIL != null) {
            numLJJIJIL.intValue();
        }
        r3.s = dto.LJJIII();
        r3.v = dto.LJII();
        r3.w = dto.LJIILJJIL();
        r3.x = dto.LJJIJL();
        r3.A = dto.LJIIL();
        C609080Nnz c609080NnzLJ = dto.LJ();
        if (c609080NnzLJ != null) {
            c609010NnsLIZ = C609090No0.LIZ(c609080NnzLJ);
        } else {
            c609010NnsLIZ = null;
        }
        r3.z = c609010NnsLIZ;
        r3.E = dto.LJIIIIZZ();
        String strLIZ = dto.LIZ();
        if (strLIZ != null) {
            r3.C.LIZIZ(C608240Nmd.LJIL, strLIZ);
        }
        String strLIZIZ = dto.LIZIZ();
        if (strLIZIZ != null) {
            r3.C.LIZIZ(C608240Nmd.LJIJJLI, strLIZIZ);
        }
        return r3;
    }
}
