package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1DDy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2256591DDy {
    public final int LIZ;
    public final boolean LIZIZ;
    public final C1DE0 LIZJ;
    public final Function0<Unit> LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;

    public C2256591DDy(int i, boolean z, C1DE0 c1de0, Function0 function0, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i2) {
        boolean z8;
        i = (i2 & 1) != 0 ? -1 : i;
        z = (i2 & 2) != 0 ? false : z;
        c1de0 = (i2 & 4) != 0 ? null : c1de0;
        function0 = (i2 & 8) != 0 ? null : function0;
        z2 = (i2 & 16) != 0 ? true : z2;
        z3 = (i2 & 32) != 0 ? false : z3;
        z4 = (i2 & 64) != 0 ? false : z4;
        z5 = (i2 & 128) != 0 ? false : z5;
        z6 = (i2 & 256) != 0 ? false : z6;
        if ((i2 & 1024) != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        boolean z9 = (i2 & 2048) != 0;
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = c1de0;
        this.LIZLLL = function0;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = z4;
        this.LJII = z5;
        this.LJIIIIZZ = z6;
        this.LJIIIZ = z8;
        this.LJIIJ = z9;
    }
}
