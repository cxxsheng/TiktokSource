package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07qm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2031307qm {
    public double LIZ;
    public double LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2031307qm) {
            return CheckNpe.checkEqual(((C2031307qm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DPoint:%s,%s", LIZ());
    }

    public C2031307qm(double d, double d2) {
        this.LIZ = d;
        this.LIZIZ = d2;
    }
}
