package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0rio, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1603550rio {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final boolean LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;
    public final int LJIJ;

    public C1603550rio() {
        this(0, 524287);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), Integer.valueOf(this.LJIIJJI), Integer.valueOf(this.LJIIL), Integer.valueOf(this.LJIILIIL), Integer.valueOf(this.LJIILJJIL), Integer.valueOf(this.LJIILL), Integer.valueOf(this.LJIILLIIL), Integer.valueOf(this.LJIIZILJ), Integer.valueOf(this.LJIJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1603550rio) {
            return CheckNpe.checkEqual(((C1603550rio) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RangeSeekBarConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1603550rio(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18 = i;
        if ((i2 & 1) != 0) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        if ((i2 & 2) != 0) {
            i4 = 1;
        } else {
            i4 = 0;
        }
        if ((i2 & 4) != 0) {
            i5 = R.color.__res_0x7f06228c;
        } else {
            i5 = 0;
        }
        if ((i2 & 8) != 0) {
            i6 = R.color.__res_0x7f06228d;
        } else {
            i6 = 0;
        }
        if ((i2 & 16) != 0) {
            i7 = 3;
        } else {
            i7 = 0;
        }
        int i19 = (i2 & 32) == 0 ? 0 : 2;
        if ((i2 & 64) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i2 & 128) != 0) {
            i8 = R.color.__res_0x7f062290;
        } else {
            i8 = 0;
        }
        if ((i2 & 256) != 0) {
            i9 = R.color.__res_0x7f06228f;
        } else {
            i9 = 0;
        }
        if ((i2 & 512) != 0) {
            i10 = 3;
        } else {
            i10 = 0;
        }
        int i20 = (i2 & 1024) == 0 ? 0 : 3;
        if ((i2 & 2048) != 0) {
            i11 = R.color.__res_0x7f062291;
        } else {
            i11 = 0;
        }
        if ((i2 & 4096) != 0) {
            i12 = 12;
        } else {
            i12 = 0;
        }
        if ((i2 & 8192) != 0) {
            i13 = 12;
        } else {
            i13 = 0;
        }
        if ((i2 & 16384) != 0) {
            i14 = 12;
        } else {
            i14 = 0;
        }
        if ((32768 & i2) != 0) {
            i15 = 12;
        } else {
            i15 = 0;
        }
        if ((65536 & i2) != 0) {
            i16 = 1;
        } else {
            i16 = 0;
        }
        if ((131072 & i2) != 0) {
            i17 = 1;
        } else {
            i17 = 0;
        }
        i18 = (i2 & 262144) != 0 ? 0 : i18;
        this.LIZ = i3;
        this.LIZIZ = i4;
        this.LIZJ = i5;
        this.LIZLLL = i6;
        this.LJ = i7;
        this.LJFF = i19;
        this.LJI = z;
        this.LJII = i8;
        this.LJIIIIZZ = i9;
        this.LJIIIZ = i10;
        this.LJIIJ = i20;
        this.LJIIJJI = i11;
        this.LJIIL = i12;
        this.LJIILIIL = i13;
        this.LJIILJJIL = i14;
        this.LJIILL = i15;
        this.LJIILLIIL = i16;
        this.LJIIZILJ = i17;
        this.LJIJ = i18;
    }
}
