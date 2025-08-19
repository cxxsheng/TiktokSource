package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b06, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960790b06 {
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960790b06) {
            return CheckNpe.checkEqual(((C960790b06) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PaymentAwardTimingParam:%s", LIZ());
    }

    public C960790b06(long j) {
        this.LIZ = j;
    }
}
