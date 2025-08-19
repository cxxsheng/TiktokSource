package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Rj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21072017Rj {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final long LJI;
    public final long LJII;
    public final long LJIIIIZZ;
    public final String LJIIIZ;
    public final boolean LJIIJ;
    public final long LJIIJJI;
    public final long LJIIL;

    public C21072017Rj() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF), Long.valueOf(this.LJI), Long.valueOf(this.LJII), Long.valueOf(this.LJIIIIZZ), this.LJIIIZ, Boolean.valueOf(this.LJIIJ), Long.valueOf(this.LJIIJJI), Long.valueOf(this.LJIIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21072017Rj) {
            return CheckNpe.checkEqual(((C21072017Rj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LotteryTempStatusInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C21072017Rj(int i) {
        this(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, "", false, 0L, 0L);
    }

    public C21072017Rj(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, String dilatationConfigDetail, boolean z, long j10, long j11) {
        Intrinsics.checkNotNullParameter(dilatationConfigDetail, "dilatationConfigDetail");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = j5;
        this.LJFF = j6;
        this.LJI = j7;
        this.LJII = j8;
        this.LJIIIIZZ = j9;
        this.LJIIIZ = dilatationConfigDetail;
        this.LJIIJ = z;
        this.LJIIJJI = j10;
        this.LJIIL = j11;
    }
}
