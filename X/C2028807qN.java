package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07qN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2028807qN {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2028807qN) {
            return CheckNpe.checkEqual(((C2028807qN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChangeScrollEvent:%s", LIZ());
    }

    public C2028807qN(boolean z) {
        this.LIZ = z;
    }
}
