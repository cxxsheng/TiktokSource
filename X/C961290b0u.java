package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b0u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961290b0u {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961290b0u) {
            return CheckNpe.checkEqual(((C961290b0u) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IndexInfo:%s,%s", LIZ());
    }

    public C961290b0u(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
