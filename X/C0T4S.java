package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0T4S, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T4S {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final int LJFF;
    public final long LJI;
    public final boolean LJII;
    public final long LJIIIIZZ;
    public final long LJIIIZ;

    public C0T4S() {
        this(0L, 0L, 0L, 0L, 0L, 0, 0L, 0L, 0L, 1023);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Integer.valueOf(this.LJFF), Long.valueOf(this.LJI), Boolean.valueOf(this.LJII), Long.valueOf(this.LJIIIIZZ), Long.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0T4S) {
            return CheckNpe.checkEqual(((C0T4S) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UploadTaskResult$ProcessData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final long LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final long LIZJ() {
        return this.LJIIIZ;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public final long LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LJII;
    }

    public C0T4S(long j, long j2, long j3, long j4, long j5, int i, long j6, long j7, long j8, int i2) {
        long j9 = j2;
        long j10 = j4;
        long j11 = j3;
        int i3 = i;
        long j12 = j5;
        long j13 = j7;
        long j14 = j6;
        long j15 = j8;
        long j16 = (i2 & 1) != 0 ? -1L : j;
        j9 = (i2 & 2) != 0 ? -1L : j9;
        j11 = (i2 & 4) != 0 ? -1L : j11;
        j10 = (i2 & 8) != 0 ? -1L : j10;
        j12 = (i2 & 16) != 0 ? -1L : j12;
        i3 = (i2 & 32) != 0 ? 0 : i3;
        j14 = (i2 & 64) != 0 ? -1L : j14;
        j13 = (i2 & 256) != 0 ? -1L : j13;
        j15 = (i2 & 512) != 0 ? -1L : j15;
        this.LIZ = j16;
        this.LIZIZ = j9;
        this.LIZJ = j11;
        this.LIZLLL = j10;
        this.LJ = j12;
        this.LJFF = i3;
        this.LJI = j14;
        this.LJII = false;
        this.LJIIIIZZ = j13;
        this.LJIIIZ = j15;
    }
}
