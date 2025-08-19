package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ctF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033420ctF extends AbstractC1033500ctN {
    public final long LIZ;
    public final int LIZIZ;
    public boolean LIZJ;
    public final int LIZLLL = 2;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1033420ctF) {
            return CheckNpe.checkEqual(((C1033420ctF) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CouponStatisticsVo:%s,%s,%s", LIZIZ());
    }

    @Override // X.AbstractC1033500ctN
    public final int LIZ() {
        return this.LIZLLL;
    }

    public C1033420ctF(long j, int i, boolean z) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = z;
    }
}
