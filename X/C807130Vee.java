package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Vee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807130Vee {
    public final int LIZ;
    public final int LIZIZ = 1;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C807130Vee) {
            return CheckNpe.checkEqual(((C807130Vee) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InteractionTextUI:%s,%s,%s", LIZ());
    }

    public C807130Vee(int i, int i2) {
        this.LIZ = i;
        this.LIZJ = i2;
    }
}
