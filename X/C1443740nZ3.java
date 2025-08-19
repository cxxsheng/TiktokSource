package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0nZ3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1443740nZ3 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1443740nZ3) {
            return CheckNpe.checkEqual(((C1443740nZ3) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreviewInteractModeChooserWidget$VisibilityParams:%s,%s,%s", LIZIZ());
    }

    public C1443740nZ3() {
        this(false, false, false);
    }

    public C1443740nZ3(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }

    public static C1443740nZ3 LIZ(C1443740nZ3 c1443740nZ3, boolean z, boolean z2, boolean z3, int i) {
        if ((i & 1) != 0) {
            z = c1443740nZ3.LIZ;
        }
        if ((i & 2) != 0) {
            z2 = c1443740nZ3.LIZIZ;
        }
        if ((i & 4) != 0) {
            z3 = c1443740nZ3.LIZJ;
        }
        c1443740nZ3.getClass();
        return new C1443740nZ3(z, z2, z3);
    }
}
