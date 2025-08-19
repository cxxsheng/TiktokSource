package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0oUb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1479420oUb {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1479420oUb) {
            return CheckNpe.checkEqual(((C1479420oUb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Vec2i:%s,%s", LIZ());
    }

    public C1479420oUb() {
        this(0, 0);
    }

    public final Integer LIZIZ() {
        return Integer.valueOf(this.LIZ);
    }

    public final Integer LIZJ() {
        return Integer.valueOf(this.LIZIZ);
    }

    public C1479420oUb(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
