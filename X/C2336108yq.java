package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.08yq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2336108yq {
    public final boolean LIZ;
    public final float LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2336108yq) {
            return CheckNpe.checkEqual(((C2336108yq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OPhysicalValueChangeEvent:%s,%s,%s,%s", LIZ());
    }

    public C2336108yq(boolean z, boolean z2, boolean z3, float f) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = z2;
        this.LIZLLL = z3;
    }
}
