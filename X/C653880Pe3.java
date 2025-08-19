package X;

import com.bytedance.android.live.soloktv.view.SegmentSelectResult;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pe3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653880Pe3 {
    public static final C653900Pe5 LIZ(C653900Pe5 c653900Pe5) {
        SegmentSelectResult segmentSelectResult;
        Intrinsics.checkNotNullParameter(c653900Pe5, "<this>");
        C653900Pe5 c653900Pe52 = new C653900Pe5(c653900Pe5.LIZ(), C653870Pe2.LIZ(c653900Pe5.LIZJ()), C653550PdW.LIZ(c653900Pe5.LIZLLL()));
        C653890Pe4 c653890Pe4LIZIZ = c653900Pe5.LIZIZ();
        Intrinsics.checkNotNullParameter(c653890Pe4LIZIZ, "<this>");
        C653890Pe4 c653890Pe4 = new C653890Pe4();
        c653890Pe4.LJIJJLI(c653890Pe4LIZIZ.LJIIIZ());
        c653890Pe4.LJIL(c653890Pe4LIZIZ.LJIIJ());
        c653890Pe4.LJJ(c653890Pe4LIZIZ.LJIIJJI());
        c653890Pe4.LJIILLIIL(c653890Pe4LIZIZ.LJ());
        c653890Pe4.LJIJ(c653890Pe4LIZIZ.LJI());
        C653480PdP c653480PdPLIZ = c653890Pe4LIZIZ.LIZ();
        Intrinsics.checkNotNullParameter(c653480PdPLIZ, "<this>");
        C653480PdP c653480PdP = new C653480PdP();
        CopyOnWriteArrayList<C653460PdN> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        CopyOnWriteArrayList<C653460PdN> copyOnWriteArrayListLIZIZ = c653480PdPLIZ.LIZIZ();
        if (!copyOnWriteArrayListLIZIZ.isEmpty()) {
            copyOnWriteArrayList.addAll(copyOnWriteArrayListLIZIZ);
        }
        c653480PdP.LIZJ(copyOnWriteArrayList);
        c653890Pe4.LJIIL(c653480PdP);
        C653470PdO c653470PdOLJFF = c653890Pe4LIZIZ.LJFF();
        Intrinsics.checkNotNullParameter(c653470PdOLJFF, "<this>");
        C653470PdO c653470PdO = new C653470PdO();
        CopyOnWriteArrayList<C653630Pde> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
        CopyOnWriteArrayList<C653630Pde> copyOnWriteArrayListLIZIZ2 = c653470PdOLJFF.LIZIZ();
        if (!copyOnWriteArrayListLIZIZ2.isEmpty()) {
            copyOnWriteArrayList2.addAll(copyOnWriteArrayListLIZIZ2);
        }
        c653470PdO.LIZJ(copyOnWriteArrayList2);
        ArrayList arrayList = new ArrayList();
        List<C653970PeC> list = c653470PdOLJFF.LIZIZ;
        if (list != null && (!list.isEmpty())) {
            for (C653970PeC c653970PeC : list) {
                ArrayList arrayList2 = new ArrayList();
                List<C653980PeD> list2 = c653970PeC.LIZJ;
                if (list2 != null) {
                    for (C653980PeD c653980PeD : list2) {
                        arrayList2.add(new C653980PeD(c653980PeD.LIZ, c653980PeD.LIZIZ));
                    }
                }
                C653980PeD c653980PeD2 = c653970PeC.LIZ;
                arrayList.add(new C653970PeC(new C653980PeD(c653980PeD2.LIZ, c653980PeD2.LIZIZ), c653970PeC.LIZIZ, arrayList2));
            }
        }
        c653470PdO.LIZIZ = arrayList;
        c653890Pe4.LJIIZILJ(c653470PdO);
        SegmentSelectResult segmentSelectResultLJII = c653890Pe4LIZIZ.LJII();
        if (segmentSelectResultLJII != null) {
            segmentSelectResult = new SegmentSelectResult(segmentSelectResultLJII.LIZJ(), segmentSelectResultLJII.LIZ(), segmentSelectResultLJII.LIZLLL(), segmentSelectResultLJII.LIZIZ());
        } else {
            segmentSelectResult = null;
        }
        c653890Pe4.LJIJI(segmentSelectResult);
        List<C660000Pnv> listLIZLLL = c653890Pe4LIZIZ.LIZLLL();
        if (listLIZLLL != null) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(listLIZLLL);
            c653890Pe4.LJIILL(arrayList3);
        }
        c653890Pe4.LJIJJ(c653890Pe4LIZIZ.LJIIIIZZ());
        c653890Pe4.LJIILIIL(c653890Pe4LIZIZ.LIZIZ());
        c653900Pe52.LJ(c653890Pe4);
        List<C652880PcR> list3 = c653900Pe5.LJ;
        if (list3 != null) {
            ArrayList arrayList4 = new ArrayList();
            c653900Pe52.LJ = arrayList4;
            arrayList4.addAll(list3);
        }
        return c653900Pe52;
    }
}
