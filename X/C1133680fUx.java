package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0fUx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133680fUx implements InterfaceC1134140fVh<Object, C1133670fUw> {
    @Override // X.InterfaceC1134140fVh
    public final /* bridge */ /* synthetic */ C1133670fUw LIZ(Object obj) {
        return LIZIZ(obj);
    }

    public static C1133670fUw LIZIZ(Object obj) {
        String canonicalName;
        C1133840fVD c1133840fVD;
        C2001007lt c2001007lt = null;
        if (obj instanceof C1133650fUu) {
            C1133650fUu c1133650fUu = (C1133650fUu) obj;
            int iLJJIIZ = c1133650fUu.LJJIIZ();
            C1133690fUy c1133690fUyLJ = C1132890fTg.LJ(c1133650fUu.LJIJI());
            int iLJJI = c1133650fUu.LJJI();
            C1133800fV9 c1133800fV9LJFF = c1133650fUu.LJFF();
            C1134110fVe c1134110fVeLJIIIIZZ = C1132890fTg.LJIIIIZZ(c1133650fUu.LJJIIZI());
            C1138310fcQ c1138310fcQLJI = c1133650fUu.LJI();
            if (c1138310fcQLJI != null) {
                c2001007lt = new C2001007lt(c1138310fcQLJI.LJI());
            }
            return new C1133670fUw(Integer.valueOf(iLJJIIZ), c1133690fUyLJ, iLJJI, 0, null, c1134110fVeLJIIIIZZ, null, null, c1133800fV9LJFF, c2001007lt, c1133650fUu.LJIIL(), c1133650fUu.LJJIJIL(), c1133650fUu.LIZJ(), c1133650fUu.LJJIFFI(), null, null, c1133650fUu.LIZ(), null, false, false, false, null, null);
        }
        if (obj instanceof C1133640fUt) {
            C1133640fUt c1133640fUt = (C1133640fUt) obj;
            C1133690fUy c1133690fUyLJ2 = C1132890fTg.LJ(c1133640fUt.LJIILIIL());
            int iLJIIL = c1133640fUt.LJIIL();
            Boolean boolLJJ = c1133640fUt.LJJ();
            C1132820fTZ c1132820fTZLIZJ = c1133640fUt.LIZJ();
            if (c1132820fTZLIZJ == null) {
                c1133840fVD = null;
            } else {
                c1133840fVD = new C1133840fVD(c1132820fTZLIZJ.LIZ(), c1132820fTZLIZJ.LIZIZ());
            }
            int iLJIIZILJ = c1133640fUt.LJIIZILJ();
            String strLJIILL = c1133640fUt.LJIILL();
            boolean zLJIJJLI = c1133640fUt.LJIJJLI();
            C1132190fSY c1132190fSYLIZ = c1133640fUt.LIZ();
            C1138310fcQ c1138310fcQLJI2 = c1133640fUt.LJI();
            if (c1138310fcQLJI2 != null) {
                c2001007lt = new C2001007lt(c1138310fcQLJI2.LJI());
            }
            return new C1133670fUw(null, c1133690fUyLJ2, 0, iLJIIL, null, null, c1133840fVD, Integer.valueOf(iLJIIZILJ), null, c2001007lt, null, boolLJJ, true, null, null, null, c1132190fSYLIZ, strLJIILL, false, zLJIJJLI, false, null, null);
        }
        if (obj instanceof C1133700fUz) {
            C1133700fUz c1133700fUz = (C1133700fUz) obj;
            return new C1133670fUw(null, null, 0, c1133700fUz.LIZ(), null, C1132890fTg.LJIIIIZZ(c1133700fUz.LIZJ()), null, null, null, null, null, c1133700fUz.LJ(), true, null, c1133700fUz.LIZIZ(), c1133700fUz.LIZLLL(), null, null, false, false, false, null, null);
        }
        if (obj instanceof C1133760fV5) {
            C1133760fV5 c1133760fV5 = (C1133760fV5) obj;
            return new C1133670fUw(null, C1132890fTg.LJ(c1133760fV5.LIZJ()), 0, 0, null, null, null, null, null, null, null, Boolean.FALSE, true, null, null, null, null, c1133760fV5.LJ(), c1133760fV5.LJI(), c1133760fV5.LJFF(), c1133760fV5.LIZIZ(), c1133760fV5.LIZLLL(), c1133760fV5.LIZ());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("无法识别OriginData的格式，class=");
        if (obj != null) {
            canonicalName = obj.getClass().getCanonicalName();
        } else {
            canonicalName = null;
        }
        sb.append(canonicalName);
        C1137170faa.LIZ(5, "DylitePendantOriginDataAdapter", StringBuilderCache.release(sb));
        return null;
    }
}
