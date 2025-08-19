package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0mTO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401790mTO {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final boolean LJI;

    public C1401790mTO() {
        this(0, 0, 0, 0, 0, false, NitaOptAB.OPEN_ALL);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1401790mTO) {
            return CheckNpe.checkEqual(((C1401790mTO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MomentRecordViewParams:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1401790mTO(int i, int i2, int i3, int i4, int i5, boolean z, int i6) {
        i = (i6 & 1) != 0 ? 32 : i;
        i2 = (i6 & 2) != 0 ? 3 : i2;
        i3 = (i6 & 4) != 0 ? 24 : i3;
        i4 = (i6 & 8) != 0 ? -1 : i4;
        i5 = (i6 & 16) != 0 ? 0 : i5;
        z = (i6 & 32) != 0 ? false : z;
        boolean z2 = (i6 & 64) != 0;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = z;
        this.LJI = z2;
    }
}
