package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1EvJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301021EvJ {
    public final double LIZ;
    public final double LIZIZ;
    public double LIZJ;
    public double LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ), Double.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301021EvJ) {
            return CheckNpe.checkEqual(((C2301021EvJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MutableArea:%s,%s,%s,%s", LIZ());
    }

    public C2301021EvJ(double d, double d2, double d3, double d4) {
        this.LIZ = d;
        this.LIZIZ = d2;
        this.LIZJ = d3;
        this.LIZLLL = d4;
    }
}
