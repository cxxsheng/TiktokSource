package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07tj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2049607tj {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ;

    public C2049607tj() {
        this(0, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2049607tj) {
            return CheckNpe.checkEqual(((C2049607tj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CastPlayControlData:%s,%s,%s", LIZ());
    }

    public C2049607tj(int i, int i2) {
        this.LIZ = (i2 & 1) != 0 ? 0 : i;
        this.LIZIZ = 0;
        this.LIZJ = 0.0f;
    }
}
