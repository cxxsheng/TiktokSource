package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Qm1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684300Qm1 {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C684300Qm1) {
            return CheckNpe.checkEqual(((C684300Qm1) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScanToolsStates:%s,%s", LIZIZ());
    }

    public C684300Qm1() {
        this(false, false);
    }

    public C684300Qm1(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }

    public static C684300Qm1 LIZ(C684300Qm1 c684300Qm1, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            z = c684300Qm1.LIZ;
        }
        if ((i & 2) != 0) {
            z2 = c684300Qm1.LIZIZ;
        }
        c684300Qm1.getClass();
        return new C684300Qm1(z, z2);
    }
}
