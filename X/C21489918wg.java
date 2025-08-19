package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.18wg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21489918wg {
    public final boolean LIZ;
    public final long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ = 0;
    public boolean LJFF = false;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21489918wg) {
            return CheckNpe.checkEqual(((C21489918wg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimeRecord:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        if (!this.LIZ) {
            if (this.LJ >= this.LIZIZ && this.LJFF) {
                return true;
            }
            return false;
        }
        if (this.LJ >= this.LIZIZ) {
            return true;
        }
        return false;
    }

    public C21489918wg(boolean z, long j, long j2, long j3) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
    }
}
