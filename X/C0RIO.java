package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RIO, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RIO {
    public final long LIZ;
    public final float LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final long LJFF;
    public final long LJI;
    public final float LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final boolean LJIIJ;
    public final long LJIIJJI;
    public final long LJIIL;
    public final long LJIILIIL;
    public final List<String> LJIILJJIL;

    public C0RIO() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Long.valueOf(this.LJFF), Long.valueOf(this.LJI), Float.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Boolean.valueOf(this.LJIIJ), Long.valueOf(this.LJIIJJI), Long.valueOf(this.LJIIL), Long.valueOf(this.LJIILIIL), this.LJIILJJIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0RIO) {
            return CheckNpe.checkEqual(((C0RIO) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AVRecordPowerMonitor$RecordPowerInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C0RIO(int i) {
        this(0L, 0.0f, 0, 0, false, 0L, 0L, 0.0f, 0, 0, false, 0L, 0L, 0L, new ArrayList());
    }

    public C0RIO(long j, float f, int i, int i2, boolean z, long j2, long j3, float f2, int i3, int i4, boolean z2, long j4, long j5, long j6, List<String> propList) {
        Intrinsics.checkNotNullParameter(propList, "propList");
        this.LIZ = j;
        this.LIZIZ = f;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = z;
        this.LJFF = j2;
        this.LJI = j3;
        this.LJII = f2;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = i4;
        this.LJIIJ = z2;
        this.LJIIJJI = j4;
        this.LJIIL = j5;
        this.LJIILIIL = j6;
        this.LJIILJJIL = propList;
    }

    public static C0RIO LIZ(C0RIO c0rio, long j, float f, int i, int i2, boolean z, long j2, long j3, float f2, int i3, int i4, boolean z2, long j4, long j5, long j6, int i5) {
        List<String> propList;
        long j7 = j6;
        boolean z3 = z2;
        int i6 = i4;
        float f3 = f2;
        long j8 = j5;
        long j9 = j3;
        long j10 = j2;
        int i7 = i2;
        long j11 = j4;
        int i8 = i;
        float f4 = f;
        boolean z4 = z;
        int i9 = i3;
        long j12 = j;
        if ((i5 & 1) != 0) {
            j12 = c0rio.LIZ;
        }
        if ((i5 & 2) != 0) {
            f4 = c0rio.LIZIZ;
        }
        if ((i5 & 4) != 0) {
            i8 = c0rio.LIZJ;
        }
        if ((i5 & 8) != 0) {
            i7 = c0rio.LIZLLL;
        }
        if ((i5 & 16) != 0) {
            z4 = c0rio.LJ;
        }
        if ((i5 & 32) != 0) {
            j10 = c0rio.LJFF;
        }
        if ((i5 & 64) != 0) {
            j9 = c0rio.LJI;
        }
        if ((i5 & 128) != 0) {
            f3 = c0rio.LJII;
        }
        if ((i5 & 256) != 0) {
            i9 = c0rio.LJIIIIZZ;
        }
        if ((i5 & 512) != 0) {
            i6 = c0rio.LJIIIZ;
        }
        if ((i5 & 1024) != 0) {
            z3 = c0rio.LJIIJ;
        }
        if ((i5 & 2048) != 0) {
            j11 = c0rio.LJIIJJI;
        }
        if ((i5 & 4096) != 0) {
            j8 = c0rio.LJIIL;
        }
        if ((i5 & 8192) != 0) {
            j7 = c0rio.LJIILIIL;
        }
        if ((i5 & 16384) != 0) {
            propList = c0rio.LJIILJJIL;
        } else {
            propList = null;
        }
        c0rio.getClass();
        Intrinsics.checkNotNullParameter(propList, "propList");
        float f5 = f3;
        int i10 = i9;
        return new C0RIO(j12, f4, i8, i7, z4, j10, j9, f5, i10, i6, z3, j11, j8, j7, propList);
    }
}
