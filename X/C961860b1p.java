package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b1p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961860b1p implements InterfaceC374110Ees {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;

    public C961860b1p() {
        this(false, 0, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961860b1p) {
            return CheckNpe.checkEqual(((C961860b1p) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InputBarContentState:%s,%s,%s", LIZ());
    }

    public C961860b1p(boolean z, int i, int i2) {
        z = (i2 & 1) != 0 ? false : z;
        i = (i2 & 4) != 0 ? 0 : i;
        this.LIZ = z;
        this.LIZIZ = false;
        this.LIZJ = i;
    }
}
