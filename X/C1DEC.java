package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1DEC, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DEC {
    public final int LIZ;
    public final boolean LIZIZ;
    public final C1DED LIZJ;
    public final Function0<Unit> LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;

    public C1DEC(int i, C1DED c1ded, boolean z, int i2) {
        boolean z2;
        i = (i2 & 1) != 0 ? -1 : i;
        c1ded = (i2 & 4) != 0 ? null : c1ded;
        if ((i2 & 16) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        z = (i2 & 32) != 0 ? false : z;
        this.LIZ = i;
        this.LIZIZ = false;
        this.LIZJ = c1ded;
        this.LIZLLL = null;
        this.LJ = z2;
        this.LJFF = z;
        this.LJI = false;
        this.LJII = false;
        this.LJIIIIZZ = false;
        this.LJIIIZ = false;
    }
}
