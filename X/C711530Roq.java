package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Roq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C711530Roq {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ = 0;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C711530Roq) {
            return CheckNpe.checkEqual(((C711530Roq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniMediaCount:%s,%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        if (this.LIZ + this.LIZIZ > 1) {
            return true;
        }
        return false;
    }

    public C711530Roq(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZLLL = i3;
    }
}
