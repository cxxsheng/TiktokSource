package X;

import java.util.HashMap;

/* renamed from: X.0j0t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1268800j0t extends C1268820j0v {
    public final HashMap<String, C1268870j10> LJIIJ;
    public final C1268860j0z LJIIJJI;
    public final C1268840j0x LJIIL;
    public C1268870j10 LJIILIIL;

    @Override // X.C1268820j0v
    public final void LIZLLL() {
        super.LIZLLL();
        this.LJIILIIL = null;
        for (C1268870j10 c1268870j10 : this.LJIIJ.values()) {
            if (c1268870j10 != null) {
                C1268860j0z c1268860j0z = this.LJIIJJI;
                c1268870j10.LJII = c1268860j0z.LIZ;
                c1268860j0z.LIZ = c1268870j10;
            }
        }
        this.LJIIJ.clear();
    }

    public C1268800j0t(C1268840j0x c1268840j0x) {
        super(0);
        this.LJIIJ = new HashMap<>(30);
        this.LJIIJJI = new C1268860j0z();
        this.LJIIL = c1268840j0x;
    }

    public final void LJ(boolean z) {
        long j = this.LJ;
        if (j != 0 || this.LJI != 0) {
            if (!z && j <= 200) {
                return;
            }
            C1268840j0x c1268840j0x = this.LJIIL;
            int i = c1268840j0x.LIZJ + 1;
            c1268840j0x.LIZJ = i;
            if (i == c1268840j0x.LIZIZ) {
                c1268840j0x.LIZJ = 0;
            }
            C1268810j0u c1268810j0u = c1268840j0x.LIZ[c1268840j0x.LIZJ];
            c1268810j0u.LIZLLL();
            c1268810j0u.LJI = this.LJI;
            c1268810j0u.LJ = this.LJ;
            c1268810j0u.LJFF = this.LJFF;
            c1268810j0u.LIZJ = this.LIZJ;
            c1268810j0u.LJIIIZ = this.LJIIIZ;
            c1268810j0u.LJII = this.LJII;
            c1268810j0u.LJIIIIZZ = this.LJIIIIZZ;
            C1268870j10 c1268870j10 = this.LJIILIIL;
            if (c1268870j10 != null) {
                c1268810j0u.LJIIJ = c1268870j10.LJI;
                c1268810j0u.LJIIJJI = c1268870j10.LJ;
                c1268810j0u.LJIIL = c1268870j10.LJFF;
                c1268810j0u.LJIILIIL = c1268870j10.LIZJ;
                c1268810j0u.LIZ = c1268870j10.LIZ;
                c1268810j0u.LIZIZ = c1268870j10.LIZIZ;
                c1268810j0u.LIZLLL = c1268870j10.LIZLLL;
            }
            LIZLLL();
        }
    }
}
