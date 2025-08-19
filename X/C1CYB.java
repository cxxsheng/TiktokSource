package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1CYB, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1CYB extends C1CYC {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1CYB) {
            return CheckNpe.checkEqual(((C1CYB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IListScrollerView$ViewEvent$ScrollEnd:%s", LIZ());
    }

    public C1CYB(boolean z) {
        this.LIZ = z;
    }
}
