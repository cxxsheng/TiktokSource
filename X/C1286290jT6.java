package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jT6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286290jT6 {
    public int LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI = -1;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF), Long.valueOf(this.LJI), Long.valueOf(this.LJII), Long.valueOf(this.LJIIIIZZ), Long.valueOf(this.LJIIIZ), Long.valueOf(this.LJIIJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1286290jT6) {
            return CheckNpe.checkEqual(((C1286290jT6) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GcInfoNew:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final C935090aKe LIZ(C1286290jT6 old) {
        Intrinsics.checkNotNullParameter(old, "old");
        float f = (this.LJIIJ - old.LJIIJ) / 1000.0f;
        return new C935090aKe(this.LIZ, (this.LIZIZ - old.LIZIZ) / f, (this.LIZJ - old.LIZJ) / f, (this.LIZLLL - old.LIZLLL) / f, (this.LJ - old.LJ) / f, (this.LJFF - old.LJFF) / f, (this.LJIIJJI - old.LJIIJJI) / f, (this.LJI - old.LJI) / f, (this.LJII - old.LJII) / f, (this.LJIIIIZZ - old.LJIIIIZZ) / f, (this.LJIIIZ - old.LJIIIZ) / f);
    }

    public C1286290jT6(int i, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = j4;
        this.LJFF = j5;
        this.LJI = j6;
        this.LJII = j7;
        this.LJIIIIZZ = j8;
        this.LJIIIZ = j9;
        this.LJIIJ = j10;
    }
}
