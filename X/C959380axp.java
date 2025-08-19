package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959380axp {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959380axp) {
            return CheckNpe.checkEqual(((C959380axp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatLiveExplainSEIEvent:%s", LIZ());
    }

    public C959380axp(boolean z) {
        this.LIZ = z;
    }
}
