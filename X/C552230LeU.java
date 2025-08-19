package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LeU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552230LeU {
    public final int LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public C552230LeU() {
        this(0, false, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C552230LeU) {
            return CheckNpe.checkEqual(((C552230LeU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RetryConfig:%s,%s,%s,%s", LIZ());
    }

    public C552230LeU(int i, boolean z, int i2) {
        i = (i2 & 1) != 0 ? 0 : i;
        z = (i2 & 2) != 0 ? false : z;
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = 0;
        this.LIZLLL = 0;
    }
}
