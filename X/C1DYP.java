package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DYP, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DYP {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final String LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1DYP) {
            return CheckNpe.checkEqual(((C1DYP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HolderCostParams:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1DYP(int i, int i2, String methodType, int i3, String curActivity, String enterFrom, boolean z) {
        Intrinsics.checkNotNullParameter(methodType, "methodType");
        Intrinsics.checkNotNullParameter(curActivity, "curActivity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = methodType;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z;
        this.LJ = i3;
        this.LJFF = curActivity;
        this.LJI = enterFrom;
    }
}
