package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CIt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315640CIt {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C315640CIt) {
            return CheckNpe.checkEqual(((C315640CIt) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SeiLinkerInfo:%s,%s,%s,%s,%s", LIZIZ());
    }

    public C315640CIt(int i, int i2, String interactId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        this.LIZ = interactId;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = z2;
    }

    public static C315640CIt LIZ(C315640CIt c315640CIt, boolean z, int i, int i2, boolean z2, int i3) {
        String interactId;
        boolean z3 = z2;
        int i4 = i2;
        int i5 = i;
        boolean z4 = z;
        if ((i3 & 1) != 0) {
            interactId = c315640CIt.LIZ;
        } else {
            interactId = null;
        }
        if ((i3 & 2) != 0) {
            z4 = c315640CIt.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            i5 = c315640CIt.LIZJ;
        }
        if ((i3 & 8) != 0) {
            i4 = c315640CIt.LIZLLL;
        }
        if ((i3 & 16) != 0) {
            z3 = c315640CIt.LJ;
        }
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        return new C315640CIt(i5, i4, interactId, z4, z3);
    }
}
