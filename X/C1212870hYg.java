package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hYg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212870hYg {
    public final String LIZ;
    public final long LIZIZ;
    public final float LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final float LJFF;
    public final long LJI;
    public final float LJII;
    public final float LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Float.valueOf(this.LJFF), Long.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1212870hYg) {
            return CheckNpe.checkEqual(((C1212870hYg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScrollRecordInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1212870hYg(String direction, long j, float f, long j2, long j3, float f2, long j4) {
        float f3;
        Intrinsics.checkNotNullParameter(direction, "direction");
        this.LIZ = direction;
        this.LIZIZ = j;
        this.LIZJ = f;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = f2;
        this.LJI = j4;
        if (j4 != 0) {
            f3 = f2 / j4;
        } else {
            f3 = 0.0f;
        }
        this.LJII = f3;
        this.LJIIIIZZ = j2 != 0 ? f / j2 : 0.0f;
    }
}
