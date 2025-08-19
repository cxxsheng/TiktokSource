package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0nI7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1433240nI7 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public C1433240nI7() {
        this(false, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1433240nI7) {
            return CheckNpe.checkEqual(((C1433240nI7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdjustBarStyleConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C1433240nI7(boolean z, int i) {
        int iLJ;
        int iLJ2;
        int iLJ3;
        if ((i & 1) != 0) {
            iLJ = C1621630sBy.LJ(R.color.__res_0x7f061efd);
        } else {
            iLJ = 0;
        }
        if ((i & 2) != 0) {
            iLJ2 = C1621630sBy.LJ(R.color.__res_0x7f061eef);
        } else {
            iLJ2 = 0;
        }
        if ((i & 4) != 0) {
            iLJ3 = C1621630sBy.LJ(R.color.__res_0x7f061eee);
        } else {
            iLJ3 = 0;
        }
        z = (i & 8) != 0 ? false : z;
        this.LIZ = iLJ;
        this.LIZIZ = iLJ2;
        this.LIZJ = iLJ3;
        this.LIZLLL = z;
        this.LJ = false;
    }
}
