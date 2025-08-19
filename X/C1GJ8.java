package X;

import java.io.File;

/* renamed from: X.1GJ8, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GJ8 {
    public String LIZ;
    public final int LIZIZ = C2334221GIn.LJIILLIIL;
    public final int LIZJ = C2334221GIn.LJIIZILJ;
    public boolean LIZLLL;
    public C1GJ2 LJ;

    public final void LIZ() {
        if (C1GJB.LIZIZ) {
            C2334241GIp.LJ(new IllegalStateException("SuperKV must not be initialized twice!"));
        }
        C1GJ2 c1gj2 = this.LJ;
        if (c1gj2 != null) {
            C2334241GIp.LIZIZ = c1gj2;
        }
        if (this.LIZIZ <= 128) {
            C2334241GIp.LJ(new IllegalArgumentException("Initial file size must > 128"));
        }
        File file = new File(this.LIZ);
        if (!file.exists()) {
            file.mkdir();
        }
        C1GJA c1gja = C1GJB.LIZ;
        c1gja.LIZIZ = this.LIZ;
        c1gja.LIZJ = 64;
        C2334241GIp.LIZ = this.LIZLLL;
        C2334221GIn.LJIILLIIL = this.LIZIZ;
        C2334221GIn.LJIIZILJ = this.LIZJ;
        C1GJB.LIZIZ = true;
    }
}
