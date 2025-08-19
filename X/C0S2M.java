package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0S2M, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S2M {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0S2M) {
            return CheckNpe.checkEqual(((C0S2M) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VEVideoDecodeInfo:%s,%s,%s", LIZ());
    }

    public C0S2M() {
        this(0, 0, 0);
    }

    public C0S2M(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
