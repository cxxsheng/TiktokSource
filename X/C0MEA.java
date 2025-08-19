package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0MEA, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MEA implements InterfaceC534800KrT {
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0MEA) {
            return CheckNpe.checkEqual(((C0MEA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ForbiddenScrollEvent:%s", LIZ());
    }

    public C0MEA(boolean z) {
        this.LIZ = z;
    }
}
