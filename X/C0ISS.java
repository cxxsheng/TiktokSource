package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ISS, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0ISS {
    public final double LIZ;
    public final double LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ISS) {
            return CheckNpe.checkEqual(((C0ISS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XGetLocationResult:%s,%s", LIZ());
    }

    public C0ISS(double d, double d2) {
        this.LIZ = d;
        this.LIZIZ = d2;
    }
}
