package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0QPV, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QPV implements InterfaceC19675511ri {
    public final boolean LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0QPV) {
            return CheckNpe.checkEqual(((C0QPV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return true;
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OrderButtonClickIntent:%s,%s", LIZ());
    }

    public C0QPV(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
