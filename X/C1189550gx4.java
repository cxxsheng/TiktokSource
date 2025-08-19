package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gx4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189550gx4 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final long LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Long.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1189550gx4) {
            return CheckNpe.checkEqual(((C1189550gx4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyForSearchBarFmpData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1189550gx4(boolean z, boolean z2, String cacheMode, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, long j) {
        Intrinsics.checkNotNullParameter(cacheMode, "cacheMode");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = cacheMode;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = z6;
        this.LJII = z7;
        this.LJIIIIZZ = z8;
        this.LJIIIZ = j;
    }
}
