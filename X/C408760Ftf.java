package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ftf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408760Ftf {
    public final int LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final long LJFF;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C408760Ftf) {
            return CheckNpe.checkEqual(((C408760Ftf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProgressChangedParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C408760Ftf(int i, float f, float f2, long j, boolean z, long j2) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = j;
        this.LJ = z;
        this.LJFF = j2;
    }
}
