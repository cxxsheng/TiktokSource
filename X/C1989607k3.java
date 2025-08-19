package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07k3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1989607k3 {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1989607k3) {
            return CheckNpe.checkEqual(((C1989607k3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IPKLinkDataService$LinkOptParams:%s", LIZ());
    }

    public C1989607k3() {
        this(false);
    }

    public C1989607k3(boolean z) {
        this.LIZ = z;
    }
}
