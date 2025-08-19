package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Eyf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386380Eyf {
    public double LIZ;
    public double LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C386380Eyf) {
            return CheckNpe.checkEqual(((C386380Eyf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComplexDouble:%s,%s", LIZ());
    }

    public C386380Eyf(double d, double d2) {
        this.LIZ = d;
        this.LIZIZ = d2;
    }
}
