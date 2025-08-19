package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.095l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23574095l {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ = 48;
    public final int LIZLLL = 3;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C23574095l) {
            return CheckNpe.checkEqual(((C23574095l) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoCreateUI:%s,%s,%s,%s,%s", LIZ());
    }

    public C23574095l(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LJ = i3;
    }
}
