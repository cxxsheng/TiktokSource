package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cCh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007040cCh {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1007040cCh) {
            return CheckNpe.checkEqual(((C1007040cCh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("INearbyGuide$Props:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1007040cCh(String name, int i, int i2, boolean z, boolean z2, int i3) {
        z = (i3 & 8) != 0 ? true : z;
        boolean z3 = (i3 & 16) != 0;
        z2 = (i3 & 32) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z;
        this.LJ = z3;
        this.LJFF = z2;
        this.LJI = false;
    }
}
