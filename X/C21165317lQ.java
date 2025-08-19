package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17lQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21165317lQ extends AbstractC21156117jw {
    public final long LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final long LJI;
    public final long LJII;
    public final float LJIIIIZZ;
    public final String LJIIIZ;
    public final boolean LJIIJ;

    public final Object[] LJIIJ() {
        return new Object[]{Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, Long.valueOf(this.LJI), Long.valueOf(this.LJII), Float.valueOf(this.LJIIIIZZ), this.LJIIIZ, Boolean.valueOf(this.LJIIJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21165317lQ) {
            return CheckNpe.checkEqual(((C21165317lQ) obj).LJIIJ(), LJIIJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CustomDeal:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIJ());
    }

    @Override // X.AbstractC21156117jw
    public final long LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC21156117jw
    public final String LIZLLL() {
        return this.LJ;
    }

    @Override // X.AbstractC21156117jw
    public final String LJFF() {
        return this.LJFF;
    }

    @Override // X.AbstractC21156117jw
    public final long LJI() {
        return this.LIZJ;
    }

    @Override // X.AbstractC21156117jw
    public final int LJII() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21156117jw
    public final int LJ() {
        return (int) (this.LJIIIIZZ * this.LIZJ);
    }

    public static C21165317lQ LJIIIZ(C21165317lQ c21165317lQ, long j, boolean z, int i) {
        long j2;
        int i2;
        String description;
        String iapProductId;
        long j3;
        float f;
        boolean z2 = z;
        long j4 = j;
        long j5 = 0;
        if ((i & 1) != 0) {
            j2 = c21165317lQ.LIZIZ;
        } else {
            j2 = 0;
        }
        if ((i & 2) != 0) {
            j4 = c21165317lQ.LIZJ;
        }
        if ((i & 4) != 0) {
            i2 = c21165317lQ.LIZLLL;
        } else {
            i2 = 0;
        }
        String couponId = null;
        if ((i & 8) != 0) {
            description = c21165317lQ.LJ;
        } else {
            description = null;
        }
        if ((i & 16) != 0) {
            iapProductId = c21165317lQ.LJFF;
        } else {
            iapProductId = null;
        }
        if ((i & 32) != 0) {
            j3 = c21165317lQ.LJI;
        } else {
            j3 = 0;
        }
        if ((i & 64) != 0) {
            j5 = c21165317lQ.LJII;
        }
        if ((i & 128) != 0) {
            f = c21165317lQ.LJIIIIZZ;
        } else {
            f = 0.0f;
        }
        if ((i & 256) != 0) {
            couponId = c21165317lQ.LJIIIZ;
        }
        if ((i & 512) != 0) {
            z2 = c21165317lQ.LJIIJ;
        }
        c21165317lQ.getClass();
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(iapProductId, "iapProductId");
        Intrinsics.checkNotNullParameter(couponId, "couponId");
        return new C21165317lQ(j2, j4, i2, description, iapProductId, j3, j5, f, couponId, z2);
    }

    public C21165317lQ(long j, long j2, int i, String description, String iapProductId, long j3, long j4, float f, String couponId, boolean z) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(iapProductId, "iapProductId");
        Intrinsics.checkNotNullParameter(couponId, "couponId");
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i;
        this.LJ = description;
        this.LJFF = iapProductId;
        this.LJI = j3;
        this.LJII = j4;
        this.LJIIIIZZ = f;
        this.LJIIIZ = couponId;
        this.LJIIJ = z;
    }
}
