package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yer, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870180yer {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1870180yer) {
            return CheckNpe.checkEqual(((C1870180yer) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TempoTextOptions:%s", LIZ());
    }

    public C1870180yer() {
        this(false);
    }

    public C1870180yer(boolean z) {
        this.LIZ = z;
    }
}
