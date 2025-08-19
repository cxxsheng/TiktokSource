package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.03tn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1030803tn {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1030803tn) {
            return CheckNpe.checkEqual(((C1030803tn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BusinessChangeReason:%s", LIZ());
    }

    public final boolean LIZIZ() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (this.LIZ == 3) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        if (this.LIZ == 6) {
            return true;
        }
        return false;
    }

    public final boolean LJ() {
        if (this.LIZ == 4) {
            return true;
        }
        return false;
    }

    public C1030803tn(int i) {
        this.LIZ = i;
    }
}
