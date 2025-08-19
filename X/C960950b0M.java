package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b0M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960950b0M {
    public double LIZ;
    public int LIZIZ;

    public C960950b0M() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960950b0M) {
            return CheckNpe.checkEqual(((C960950b0M) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StrokeConfig:%s,%s", LIZ());
    }

    public C960950b0M(int i) {
        this.LIZ = 0.0d;
        this.LIZIZ = 0;
    }
}
