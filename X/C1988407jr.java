package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07jr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1988407jr {
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1988407jr) {
            return CheckNpe.checkEqual(((C1988407jr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CeremonyEffectPlayEvent:%s", LIZ());
    }

    public C1988407jr(long j) {
        this.LIZ = j;
    }
}
