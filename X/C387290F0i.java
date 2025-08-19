package X;

import androidx.compose.foundation.gestures.Orientation;
import java.util.List;
import java.util.Map;

/* renamed from: X.0F0i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387290F0i implements InterfaceC384660Evt, InterfaceC387300F0j {
    public final C387310F0k LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public float LIZLLL;
    public final float LJ;
    public final boolean LJFF;
    public final List<C387310F0k> LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final Orientation LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final /* synthetic */ InterfaceC387300F0j LJIILIIL;

    @Override // X.InterfaceC387300F0j
    public final Map<C0EZT, Integer> LIZLLL() {
        return this.LJIILIIL.LIZLLL();
    }

    @Override // X.InterfaceC387300F0j
    public final void LJFF() {
        this.LJIILIIL.LJFF();
    }

    @Override // X.InterfaceC387300F0j
    public final int getHeight() {
        return this.LJIILIIL.getHeight();
    }

    @Override // X.InterfaceC387300F0j
    public final int getWidth() {
        return this.LJIILIIL.getWidth();
    }

    @Override // X.InterfaceC384660Evt
    public final int LJIIIIZZ() {
        return -this.LJII;
    }

    @Override // X.InterfaceC384660Evt
    public final List<C387310F0k> LIZ() {
        return this.LJI;
    }

    @Override // X.InterfaceC384660Evt
    public final int LIZIZ() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC384660Evt
    public final int LIZJ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC384660Evt
    public final int LJ() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC384660Evt
    public final int LJI() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC384660Evt
    public final int LJIIIZ() {
        return this.LJII;
    }

    @Override // X.InterfaceC384660Evt
    public final Orientation getOrientation() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC384660Evt
    public final long LJII() {
        return C386400Eyh.LIZ(getWidth(), getHeight());
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJ(int r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C387290F0i.LJIIJ(int, boolean):boolean");
    }

    public C387290F0i(C387310F0k c387310F0k, int i, boolean z, float f, InterfaceC387300F0j interfaceC387300F0j, float f2, boolean z2, List list, int i2, int i3, int i4, Orientation orientation, int i5, int i6) {
        this.LIZ = c387310F0k;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = f;
        this.LJ = f2;
        this.LJFF = z2;
        this.LJI = list;
        this.LJII = i2;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = i4;
        this.LJIIJ = orientation;
        this.LJIIJJI = i5;
        this.LJIIL = i6;
        this.LJIILIIL = interfaceC387300F0j;
    }
}
