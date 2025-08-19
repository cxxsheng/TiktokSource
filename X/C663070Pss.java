package X;

import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;

/* renamed from: X.0Pss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C663070Pss extends AbstractC664820Pvh {
    public final int LJIIJ;
    public LinkmicPositionItem LJIIJJI;
    public C662760PsN LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public final boolean LJIIZILJ;
    public final boolean LJIJ;
    public final int LJIJI;

    public void LJIIJ() {
        this.LJIILLIIL = true;
    }

    public C662760PsN LIZ() {
        return this.LJIIL;
    }

    public int LIZIZ() {
        return this.LJIIJ;
    }

    public LinkmicPositionItem LIZJ() {
        return this.LJIIJJI;
    }

    public boolean LIZLLL() {
        return this.LJIIZILJ;
    }

    public boolean LJ() {
        return this.LJIILJJIL;
    }

    public boolean LJFF() {
        return this.LJIILLIIL;
    }

    public boolean LJI() {
        return this.LJIILIIL;
    }

    public boolean LJII() {
        return this.LJIILL;
    }

    public boolean LJIIIIZZ() {
        return this.LJIJ;
    }

    public void LJIIIZ(C662760PsN c662760PsN) {
        this.LJIIL = c662760PsN;
    }

    public void LJIIJJI(LinkmicPositionItem linkmicPositionItem) {
        this.LJIIJJI = linkmicPositionItem;
    }

    public void LJIIL(boolean z) {
        this.LJIILL = z;
    }

    public C663070Pss(int i, LinkmicPositionItem linkmicPositionItem, C662760PsN c662760PsN, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2) {
        linkmicPositionItem = (i2 & 2) != 0 ? null : linkmicPositionItem;
        c662760PsN = (i2 & 4) != 0 ? null : c662760PsN;
        z = (i2 & 8) != 0 ? false : z;
        z2 = (i2 & 16) != 0 ? false : z2;
        z3 = (i2 & 32) != 0 ? false : z3;
        z4 = (i2 & 64) != 0 ? false : z4;
        z5 = (i2 & 128) != 0 ? false : z5;
        z6 = (i2 & 256) != 0 ? false : z6;
        int i3 = (i2 & 512) != 0 ? -1 : 0;
        this.LJIIJ = i;
        this.LJIIJJI = linkmicPositionItem;
        this.LJIIL = c662760PsN;
        this.LJIILIIL = z;
        this.LJIILJJIL = z2;
        this.LJIILL = z3;
        this.LJIILLIIL = z4;
        this.LJIIZILJ = z5;
        this.LJIJ = z6;
        this.LJIJI = i3;
    }
}
