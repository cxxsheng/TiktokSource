package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.08iP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2234208iP {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2234208iP) {
            return CheckNpe.checkEqual(((C2234208iP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TransitContext:%s,%s", LIZ());
    }

    public C2234208iP() {
        this(false, false);
    }

    public C2234208iP(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
