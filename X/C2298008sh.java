package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.08sh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2298008sh {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2298008sh) {
            return CheckNpe.checkEqual(((C2298008sh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Size:%s,%s", LIZ());
    }

    public C2298008sh(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
