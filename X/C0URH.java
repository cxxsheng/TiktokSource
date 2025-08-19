package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0URH, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0URH {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0URH) {
            return CheckNpe.checkEqual(((C0URH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ViewPositionSize:%s,%s", LIZ());
    }

    public C0URH(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
