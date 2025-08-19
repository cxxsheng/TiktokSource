package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1CYK, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1CYK {
    public final int LIZ;
    public final int LIZJ;
    public final int LIZIZ = 0;
    public final int LIZLLL = 0;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1CYK) {
            return CheckNpe.checkEqual(((C1CYK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TopCategoryStyleHelper$ItemPadding:%s,%s,%s,%s", LIZ());
    }

    public C1CYK(int i, int i2) {
        this.LIZ = i;
        this.LIZJ = i2;
    }
}
