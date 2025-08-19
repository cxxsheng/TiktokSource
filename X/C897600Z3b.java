package X;

import com.ss.android.ugc.aweme.R;

/* renamed from: X.0Z3b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897600Z3b {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final Integer LJ;
    public final int LJFF;
    public final int LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;
    public final int LJIIIZ;
    public final Integer LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;

    public C897600Z3b() {
        this(0, false, false, 0, null, 0, 0, null, null, 0, null, false, false, 16383);
    }

    public C897600Z3b(int i, boolean z, boolean z2, int i2, Integer num, int i3, int i4, Integer num2, Integer num3, int i5, Integer num4, boolean z3, boolean z4, int i6) {
        Integer num5 = num2;
        Integer num6 = num3;
        int i7 = i5;
        boolean z5 = z3;
        i = (i6 & 1) != 0 ? 12 : i;
        z = (i6 & 2) != 0 ? false : z;
        z2 = (i6 & 4) != 0 ? false : z2;
        i2 = (i6 & 8) != 0 ? R.color.__res_0x7f060114 : i2;
        num = (i6 & 16) != 0 ? null : num;
        i3 = (i6 & 32) != 0 ? 8 : i3;
        int i8 = (i6 & 64) == 0 ? i4 : 8;
        num5 = (i6 & 128) != 0 ? null : num5;
        num6 = (i6 & 256) != 0 ? null : num6;
        i7 = (i6 & 512) != 0 ? 16 : i7;
        Integer num7 = (i6 & 1024) == 0 ? num4 : null;
        z5 = (i6 & 2048) != 0 ? false : z5;
        boolean z6 = (i6 & 4096) == 0 ? z4 : false;
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = i2;
        this.LJ = num;
        this.LJFF = i3;
        this.LJI = i8;
        this.LJII = num5;
        this.LJIIIIZZ = num6;
        this.LJIIIZ = i7;
        this.LJIIJ = num7;
        this.LJIIJJI = z5;
        this.LJIIL = z6;
    }
}
