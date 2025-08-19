package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0M82, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M82 implements InterfaceC534800KrT {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0M82) {
            return CheckNpe.checkEqual(((C0M82) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FirstVisibleItemEvent:%s", LIZ());
    }

    public C0M82(int i) {
        this.LIZ = i;
    }
}
