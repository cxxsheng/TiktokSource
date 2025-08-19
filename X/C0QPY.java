package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0QPY, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QPY {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0QPY) {
            return CheckNpe.checkEqual(((C0QPY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReserveButtonParams:%s,%s", LIZ());
    }

    public C0QPY() {
        this(false, false);
    }

    public C0QPY(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
