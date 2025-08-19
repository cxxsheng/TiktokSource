package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1Cib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242181Cib {
    public double LIZ;
    public final double LIZIZ;
    public double LIZJ;
    public final double LIZLLL;

    public C2242181Cib() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ), Double.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2242181Cib) {
            return CheckNpe.checkEqual(((C2242181Cib) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MarginConfig:%s,%s,%s,%s", LIZ());
    }

    public C2242181Cib(int i) {
        this.LIZ = 0.0d;
        this.LIZIZ = 0.0d;
        this.LIZJ = 0.0d;
        this.LIZLLL = 0.0d;
    }
}
