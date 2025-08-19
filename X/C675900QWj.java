package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0QWj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C675900QWj {
    public final float LIZ;
    public final float LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final float LJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Float.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C675900QWj) {
            return CheckNpe.checkEqual(((C675900QWj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VeQRInfoForCamera:%s,%s,%s,%s,%s", LIZ());
    }

    public C675900QWj(long j, float f, float f2, float f3, long j2) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = f3;
    }
}
