package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1CYD, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1CYD extends C1CYC {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1CYD) {
            return CheckNpe.checkEqual(((C1CYD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IListScrollerView$ViewEvent$ScrollStart:%s", LIZ());
    }

    public C1CYD(boolean z) {
        this.LIZ = z;
    }
}
