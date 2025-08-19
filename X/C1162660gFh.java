package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0gFh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1162660gFh {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1162660gFh) {
            return CheckNpe.checkEqual(((C1162660gFh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SwipeBackSession:%s,%s,%s", LIZ());
    }

    public C1162660gFh() {
        this(false, false, false);
    }

    public C1162660gFh(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
