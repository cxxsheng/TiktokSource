package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.08gE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2220708gE {
    public final int LIZ;
    public final int LIZIZ;
    public int LIZJ = -65536;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2220708gE) {
            return CheckNpe.checkEqual(((C2220708gE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Anchor:%s,%s,%s", LIZ());
    }

    public C2220708gE(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
