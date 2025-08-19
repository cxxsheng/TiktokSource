package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17k3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21156817k3 extends AbstractC21156117jw {
    public final long LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final String LJI;
    public final boolean LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final String LJIIJ;

    public final Object[] LJIIIZ() {
        return new Object[]{Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF, this.LJI, Boolean.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), this.LJIIJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21156817k3) {
            return CheckNpe.checkEqual(((C21156817k3) obj).LJIIIZ(), LJIIIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RegularDeal:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIIZ());
    }

    @Override // X.AbstractC21156117jw
    public final long LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC21156117jw
    public final String LIZLLL() {
        return this.LJFF;
    }

    @Override // X.AbstractC21156117jw
    public final int LJ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21156117jw
    public final String LJFF() {
        return this.LJI;
    }

    @Override // X.AbstractC21156117jw
    public final long LJI() {
        return this.LIZJ;
    }

    @Override // X.AbstractC21156117jw
    public final int LJII() {
        return this.LJ;
    }

    public C21156817k3(long j, long j2, int i, int i2, String description, String iapProductId, boolean z, int i3, int i4, String diamondSignInfo) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(iapProductId, "iapProductId");
        Intrinsics.checkNotNullParameter(diamondSignInfo, "diamondSignInfo");
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = description;
        this.LJI = iapProductId;
        this.LJII = z;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = i4;
        this.LJIIJ = diamondSignInfo;
    }
}
