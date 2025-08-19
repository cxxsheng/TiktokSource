package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0SUz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726500SUz {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final boolean LJII;

    public C726500SUz() {
        this(0, 0, 0, 255);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C726500SUz) {
            return CheckNpe.checkEqual(((C726500SUz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ResourceImageConfig:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C726500SUz(int i, int i2, int i3, int i4) {
        boolean z;
        int i5;
        if ((i4 & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        i = (i4 & 2) != 0 ? 45 : i;
        i2 = (i4 & 4) != 0 ? 45 : i2;
        i3 = (i4 & 8) != 0 ? 0 : i3;
        int i6 = i4 & 16;
        int i7 = R.drawable.__res_0x7f081bcf;
        if (i6 != 0) {
            i5 = R.drawable.__res_0x7f081bcf;
        } else {
            i5 = 0;
        }
        i7 = (i4 & 32) == 0 ? 0 : i7;
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i5;
        this.LJFF = i7;
        this.LJI = 0;
        this.LJII = false;
    }
}
