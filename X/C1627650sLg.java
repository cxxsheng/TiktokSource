package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0sLg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627650sLg extends AbstractC1627620sLd {
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1627650sLg) {
            return CheckNpe.checkEqual(((C1627650sLg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Plan$Tok:%s", LIZ());
    }

    public C1627650sLg(long j) {
        this.LIZ = j;
    }
}
