package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LTp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547780LTp {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final float LJFF;
    public final float LJI;
    public final long LJII;
    public final long LJIIIIZZ;
    public final long LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Float.valueOf(this.LJFF), Float.valueOf(this.LJI), Long.valueOf(this.LJII), Long.valueOf(this.LJIIIIZZ), Long.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C547780LTp) {
            return CheckNpe.checkEqual(((C547780LTp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BlankDetectorConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C547780LTp() {
        this(false, false, false, 1500L, 500L, 360.0f, 0.9f, 500L, 500L, 60000L);
    }

    public C547780LTp(boolean z, boolean z2, boolean z3, long j, long j2, float f, float f2, long j3, long j4, long j5) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = f;
        this.LJI = f2;
        this.LJII = j3;
        this.LJIIIIZZ = j4;
        this.LJIIIZ = j5;
    }
}
