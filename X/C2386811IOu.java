package X;

import java.util.List;

/* renamed from: X.1IOu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2386811IOu {
    public static void LIZ(C2386701IOj c2386701IOj, List list, C1IOY c1ioy) {
        Object obj;
        C1IOV c1iov;
        if (!list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                int iLJIIJ = ((C1GOJ) list.get(i)).LIZ;
                if (iLJIIJ < 0) {
                    iLJIIJ += c2386701IOj.LJIIJ();
                }
                int iLJJIJIIJI = c2386701IOj.LJJIJIIJI(c2386701IOj.LJIIL(iLJIIJ), c2386701IOj.LIZIZ);
                int iLJ = c2386701IOj.LJ(c2386701IOj.LJIIL(iLJIIJ + 1), c2386701IOj.LIZIZ);
                if (iLJJIJIIJI <= iLJJIJIIJI && iLJJIJIIJI < iLJ) {
                    obj = c2386701IOj.LIZJ[c2386701IOj.LJFF(iLJJIJIIJI)];
                } else {
                    C0F5S.LIZ.getClass();
                    obj = C0F5X.LIZIZ;
                }
                if ((obj instanceof C1IOV) && (c1iov = (C1IOV) obj) != null) {
                    c1iov.LIZIZ = c1ioy;
                }
            }
        }
    }
}
