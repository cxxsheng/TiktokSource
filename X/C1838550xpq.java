package X;

import com.ss.android.ugc.aweme.im.picker.LOCATION;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xpq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838550xpq {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final LOCATION LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public final boolean LJIILJJIL;

    public C1838550xpq() {
        this(0, 0, 0, null, 0, 0, 0, 0, 0, false, false, 0, 0, false, 32767);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Boolean.valueOf(this.LJIIJ), Boolean.valueOf(this.LJIIJJI), Integer.valueOf(this.LJIIL), Integer.valueOf(this.LJIILIIL), Boolean.valueOf(this.LJIILJJIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1838550xpq) {
            return CheckNpe.checkEqual(((C1838550xpq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CellSizeConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1838550xpq(int i, int i2, int i3, LOCATION location, int i4, int i5, int i6, int i7, int i8, boolean z, boolean z2, int i9, int i10, boolean z3, int i11) {
        int i12 = i2;
        int i13 = i3;
        LOCATION avatarLc = location;
        int i14 = i4;
        int i15 = i5;
        int i16 = i6;
        int i17 = i7;
        int i18 = i8;
        boolean z4 = z;
        boolean z5 = z2;
        int i19 = i9;
        int i20 = i10;
        boolean z6 = z3;
        int i21 = (i11 & 2) != 0 ? 0 : i;
        i12 = (i11 & 4) != 0 ? 0 : i12;
        i13 = (i11 & 8) != 0 ? 0 : i13;
        avatarLc = (i11 & 16) != 0 ? LOCATION.DEFAULT : avatarLc;
        i14 = (i11 & 32) != 0 ? 0 : i14;
        i15 = (i11 & 64) != 0 ? 0 : i15;
        i16 = (i11 & 128) != 0 ? 0 : i16;
        i17 = (i11 & 256) != 0 ? 0 : i17;
        i18 = (i11 & 512) != 0 ? 0 : i18;
        z4 = (i11 & 1024) != 0 ? false : z4;
        z5 = (i11 & 2048) != 0 ? true : z5;
        i19 = (i11 & 4096) != 0 ? 0 : i19;
        i20 = (i11 & 8192) != 0 ? 0 : i20;
        z6 = (i11 & 16384) != 0 ? false : z6;
        Intrinsics.checkNotNullParameter(avatarLc, "avatarLc");
        this.LIZ = 0;
        this.LIZIZ = i21;
        this.LIZJ = i12;
        this.LIZLLL = i13;
        this.LJ = avatarLc;
        this.LJFF = i14;
        this.LJI = i15;
        this.LJII = i16;
        this.LJIIIIZZ = i17;
        this.LJIIIZ = i18;
        this.LJIIJ = z4;
        this.LJIIJJI = z5;
        this.LJIIL = i19;
        this.LJIILIIL = i20;
        this.LJIILJJIL = z6;
    }
}
