package androidx.media;

import X.AbstractC1789160wYB;
import X.C1789200wYF;

/* loaded from: classes30.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static C1789200wYF read(AbstractC1789160wYB abstractC1789160wYB) {
        C1789200wYF c1789200wYF = new C1789200wYF();
        c1789200wYF.LIZ = abstractC1789160wYB.LJIIIZ(c1789200wYF.LIZ, 1);
        c1789200wYF.LIZIZ = abstractC1789160wYB.LJIIIZ(c1789200wYF.LIZIZ, 2);
        c1789200wYF.LIZJ = abstractC1789160wYB.LJIIIZ(c1789200wYF.LIZJ, 3);
        c1789200wYF.LIZLLL = abstractC1789160wYB.LJIIIZ(c1789200wYF.LIZLLL, 4);
        return c1789200wYF;
    }

    public static void write(C1789200wYF c1789200wYF, AbstractC1789160wYB abstractC1789160wYB) {
        abstractC1789160wYB.getClass();
        abstractC1789160wYB.LJIJ(c1789200wYF.LIZ, 1);
        abstractC1789160wYB.LJIJ(c1789200wYF.LIZIZ, 2);
        abstractC1789160wYB.LJIJ(c1789200wYF.LIZJ, 3);
        abstractC1789160wYB.LJIJ(c1789200wYF.LIZLLL, 4);
    }
}
