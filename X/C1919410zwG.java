package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zwG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919410zwG {
    public double LIZ;
    public double LIZIZ;

    public C1919410zwG() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919410zwG) {
            return CheckNpe.checkEqual(((C1919410zwG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Location:%s,%s", LIZ());
    }

    public C1919410zwG(int i) {
        this.LIZ = 0.0d;
        this.LIZIZ = 0.0d;
    }
}
