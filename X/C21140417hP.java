package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17hP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21140417hP implements InterfaceC21187717p2 {
    public Integer LIZ;
    public Integer LIZIZ;
    public String LIZJ;
    public Integer LIZLLL;
    public Integer LJ;
    public Integer LJFF;
    public Integer LJI;
    public Boolean LJII;
    public Integer LJIIIIZZ;
    public Boolean LJIIIZ;
    public String LJIIJ;
    public Boolean LJIIJJI;
    public Boolean LJIIL;
    public Boolean LJIILIIL;
    public Boolean LJIILJJIL;
    public Integer LJIILL;
    public Integer LJIILLIIL;
    public Integer LJIIZILJ;

    @Override // X.InterfaceC21187717p2
    public final void LIZ(int i) {
        this.LJIIZILJ = Integer.valueOf(i);
    }

    @Override // X.InterfaceC21187717p2
    public final void LIZIZ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJIIJ = value;
    }

    @Override // X.InterfaceC21187717p2
    public final void LIZJ(boolean z) {
        this.LJIILJJIL = Boolean.valueOf(z);
    }

    @Override // X.InterfaceC21187717p2
    public final void LIZLLL(int i) {
        this.LIZIZ = Integer.valueOf(i);
    }

    @Override // X.InterfaceC21187717p2
    public final void LJFF(boolean z) {
        this.LJIIJJI = Boolean.valueOf(z);
    }

    @Override // X.InterfaceC21187717p2
    public final void LJII(boolean z) {
        this.LJIILIIL = Boolean.valueOf(z);
    }

    @Override // X.InterfaceC21187717p2
    public final void LJIIIIZZ(int i) {
        this.LJIILL = Integer.valueOf(i);
    }

    @Override // X.InterfaceC21187717p2
    public final void LJIIIZ(int i) {
        this.LJIILLIIL = Integer.valueOf(i);
    }

    @Override // X.InterfaceC21187717p2
    public final void LJIIJ(boolean z) {
        this.LJIIIZ = Boolean.valueOf(z);
    }

    @Override // X.InterfaceC21187717p2
    public final void LJIIJJI(boolean z) {
        this.LJIIL = Boolean.valueOf(z);
    }

    @Override // X.InterfaceC21187717p2
    public final void LJIIL(int i) {
        this.LJIIIIZZ = Integer.valueOf(i);
    }

    @Override // X.InterfaceC21187717p2
    public final void LJIILIIL(boolean z) {
        this.LJII = Boolean.valueOf(z);
    }

    @Override // X.InterfaceC21187717p2
    public final void LJIILJJIL(int i) {
        this.LIZ = Integer.valueOf(i);
    }

    @Override // X.InterfaceC21187717p2
    public final void LJI(int i) {
        String str;
        if (i != 17) {
            if (i != 80) {
                str = "other";
            } else {
                str = "bottom";
            }
        } else {
            str = "center";
        }
        this.LIZJ = str;
    }

    @Override // X.InterfaceC21187717p2
    public final void LJ(int i, int i2, int i3, int i4) {
        this.LIZLLL = Integer.valueOf(i);
        this.LJ = Integer.valueOf(i2);
        this.LJFF = Integer.valueOf(i3);
        this.LJI = Integer.valueOf(i4);
    }
}
