package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0o1Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1461420o1Z {
    public final long LIZ;
    public final float LIZIZ;
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1461420o1Z) {
            return CheckNpe.checkEqual(((C1461420o1Z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DoubleTabChecker$DownEvent:%s,%s,%s", LIZ());
    }

    public C1461420o1Z(float f, float f2, long j) {
        this.LIZ = j;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
