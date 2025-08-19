package X;

import Y.AComparatorS98S0000000_49;
import android.graphics.Paint;
import com.facebook.keyframes.model.KFAnimation;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1ERH, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ERH {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final List<C1ERT> LJFF;
    public final int LJI;
    public final Paint.Cap LJII;
    public final KFAnimation LJIIIIZZ;
    public final List<KFAnimation> LJIIIZ;
    public final KFAnimation LJIIJ;
    public final C1ERW LJIIJJI;
    public final String LJIIL;
    public final C1ERP LJIILIIL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1ERH(int i, int i2, float f, float f2, float f3, List list, final float[][][] fArr, int i3, Paint.Cap cap, List list2, C1ERW c1erw, String str) {
        C1ERP c1erp;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = f3;
        final List<C1ERT> listLIZ = C1ERX.LIZ(list);
        this.LJFF = listLIZ;
        C1ERJ.LIZ(fArr, "timing_curves", C1ERJ.LIZIZ(fArr, listLIZ.size()));
        this.LJI = i3;
        this.LJII = cap;
        this.LJIIIIZZ = C1ERK.LIZ(list2, KFAnimation.PropertyType.STROKE_WIDTH);
        this.LJIIJ = C1ERK.LIZ(list2, KFAnimation.PropertyType.ANCHOR_POINT);
        AComparatorS98S0000000_49 aComparatorS98S0000000_49 = KFAnimation.LIZLLL;
        if (list2 != null && !list2.isEmpty()) {
            Collections.sort(list2, aComparatorS98S0000000_49);
        }
        this.LJIIIZ = C1ERX.LIZ(list2);
        this.LJIIJJI = c1erw;
        this.LJIIL = str;
        if (listLIZ.isEmpty()) {
            c1erp = 0;
        } else {
            c1erp = new C1ERN<C1ERT, C1ERG>(listLIZ, fArr) { // from class: X.1ERP
                @Override // X.C1ERN
                public final void LIZIZ(InterfaceC2285471ERa interfaceC2285471ERa, InterfaceC2285471ERa interfaceC2285471ERa2, float f4, C1ERG c1erg) {
                    C1ERT c1ert = (C1ERT) interfaceC2285471ERa;
                    C1ERT c1ert2 = (C1ERT) interfaceC2285471ERa2;
                    C1ERG c1erg2 = c1erg;
                    int i4 = 0;
                    if (c1ert2 != null && f4 != 0.0f) {
                        C1ERQ c1erq = c1ert.LIZIZ;
                        C1ERQ c1erq2 = c1ert2.LIZIZ;
                        int size = c1erq.LIZ.size();
                        while (i4 < size) {
                            c1erq.LIZ.get(i4).LJFF(c1erq2.LIZ.get(i4), f4, c1erg2);
                            i4++;
                        }
                        return;
                    }
                    C1ERQ c1erq3 = c1ert.LIZIZ;
                    int size2 = c1erq3.LIZ.size();
                    while (i4 < size2) {
                        c1erq3.LIZ.get(i4).LIZ(c1erg2);
                        i4++;
                    }
                }
            };
        }
        this.LJIILIIL = c1erp;
    }
}
