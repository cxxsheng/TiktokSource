package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07VL, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07VL {
    public final C07UR LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final long LJFF;
    public final long LJI;
    public final boolean LJII;
    public final C07V8 LJIIIIZZ;
    public final boolean LJIIIZ;
    public final C07U0 LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C07VL)) {
            return false;
        }
        C07VL c07vl = (C07VL) obj;
        return Intrinsics.areEqual(this.LIZ, c07vl.LIZ) && this.LIZIZ == c07vl.LIZIZ && this.LIZJ == c07vl.LIZJ && this.LIZLLL == c07vl.LIZLLL && Intrinsics.areEqual(this.LJ, c07vl.LJ) && this.LJFF == c07vl.LJFF && this.LJI == c07vl.LJI && this.LJII == c07vl.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c07vl.LJIIIIZZ) && this.LJIIIZ == c07vl.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c07vl.LJIIJ);
    }

    public final int hashCode() {
        C07UR c07ur = this.LIZ;
        int iHashCode = (((((((((c07ur == null ? 0 : c07ur.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31;
        long j = this.LJFF;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        C07V8 c07v8 = this.LJIIIIZZ;
        int iHashCode2 = (((i2 + (c07v8 == null ? 0 : c07v8.hashCode())) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        C07U0 c07u0 = this.LJIIJ;
        return iHashCode2 + (c07u0 != null ? c07u0.hashCode() : 0);
    }

    public final String toString() {
        return "PaidTempWatchConfig(sceneStateMachine=" + this.LIZ + ", needTimeCount=" + this.LIZIZ + ", needAdjustRemainDuration=" + this.LIZJ + ", needTimeCountAfterFirstFrame=" + this.LIZLLL + ", tempTimeCountId=" + this.LJ + ", maxDuration=" + this.LJFF + ", curWatchDuration=" + this.LJI + ", loadTempWatchConversionCard=" + this.LJII + ", conversionCard=" + this.LJIIIIZZ + ", loadPlayerTempWatchTip=" + this.LJIIIZ + ", playerTip=" + this.LJIIJ + ')';
    }

    public C07VL(C07UR c07ur, boolean z, boolean z2, boolean z3, String tempTimeCountId, long j, long j2, C07V8 c07v8, boolean z4, C07U0 c07u0, int i) {
        c07ur = (i & 1) != 0 ? null : c07ur;
        z = (i & 2) != 0 ? true : z;
        z2 = (i & 4) != 0 ? true : z2;
        z3 = (i & 8) != 0 ? false : z3;
        j = (i & 32) != 0 ? -1L : j;
        j2 = (i & 64) != 0 ? 0L : j2;
        c07v8 = (i & 256) != 0 ? null : c07v8;
        boolean z5 = (i & 512) == 0 ? z4 : false;
        C07U0 c07u02 = (i & 1024) == 0 ? c07u0 : null;
        Intrinsics.checkNotNullParameter(tempTimeCountId, "tempTimeCountId");
        this.LIZ = c07ur;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = tempTimeCountId;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = true;
        this.LJIIIIZZ = c07v8;
        this.LJIIIZ = z5;
        this.LJIIJ = c07u02;
    }
}
