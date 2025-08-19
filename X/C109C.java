package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.109C, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C109C {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;

    public C109C() {
        this(0, 0, 0, 0, 0, 0, 0, 255);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C109C) {
            return CheckNpe.checkEqual(((C109C) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ColorConfig:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C109C(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        i = (i8 & 1) != 0 ? R.color.__res_0x7f0607cd : i;
        i2 = (i8 & 2) != 0 ? R.color.__res_0x7f0607cb : i2;
        i3 = (i8 & 4) != 0 ? R.color.__res_0x7f0607c9 : i3;
        i4 = (i8 & 8) != 0 ? R.color.__res_0x7f0607cc : i4;
        i5 = (i8 & 16) != 0 ? R.color.__res_0x7f0607ca : i5;
        if ((i8 & 32) != 0) {
            i9 = R.color.__res_0x7f0623e6;
        } else {
            i9 = 0;
        }
        i6 = (i8 & 64) != 0 ? R.color.__res_0x7f060127 : i6;
        i7 = (i8 & 128) != 0 ? R.drawable.__res_0x7f084294 : i7;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i9;
        this.LJI = i6;
        this.LJII = i7;
    }
}
