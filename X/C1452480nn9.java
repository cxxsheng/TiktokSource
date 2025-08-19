package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0nn9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452480nn9 {
    public final int LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public C1452480nn9() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1452480nn9) {
            return CheckNpe.checkEqual(((C1452480nn9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorFloatBallDownloadData:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1452480nn9(int i) {
        this(0, 0, false, false, false);
    }

    public C1452480nn9(int i, int i2, boolean z, boolean z2, boolean z3) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = i2;
        this.LIZLLL = z2;
        this.LJ = z3;
    }
}
