package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21072517Ro {
    public final long LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public long LJ;
    public final long LJFF;
    public final List<Integer> LJI;
    public final boolean LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final C21072617Rp LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21072517Ro)) {
            return false;
        }
        C21072517Ro c21072517Ro = (C21072517Ro) obj;
        return this.LIZ == c21072517Ro.LIZ && this.LIZIZ == c21072517Ro.LIZIZ && this.LIZJ == c21072517Ro.LIZJ && this.LIZLLL == c21072517Ro.LIZLLL && this.LJ == c21072517Ro.LJ && this.LJFF == c21072517Ro.LJFF && Intrinsics.areEqual(this.LJI, c21072517Ro.LJI) && this.LJII == c21072517Ro.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c21072517Ro.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c21072517Ro.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c21072517Ro.LJIIJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31;
        long j2 = this.LIZJ;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZLLL) * 31;
        long j3 = this.LJ;
        long j4 = this.LJFF;
        int iHashCode = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + ((int) ((j4 >>> 32) ^ j4))) * 31) + this.LJI.hashCode()) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        String str = this.LJIIIIZZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIZ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C21072617Rp c21072617Rp = this.LJIIJ;
        return iHashCode3 + (c21072617Rp != null ? c21072617Rp.hashCode() : 0);
    }

    public final String toString() {
        return "LocalLotteryInfo(lotteryId=" + this.LIZ + ", status=" + this.LIZIZ + ", localDrawTime=" + this.LIZJ + ", prizeType=" + this.LIZLLL + ", prizeCount=" + this.LJ + ", maxRandomDelayDurationByMs=" + this.LJFF + ", conditionTypes=" + this.LJI + ", useNewDrawInteraction=" + this.LJII + ", serverBizData=" + this.LJIIIIZZ + ", uiConfig=" + this.LJIIIZ + ", extra=" + this.LJIIJ + ')';
    }

    public C21072517Ro(long j, int i, long j2, int i2, long j3, long j4, List<Integer> conditionTypes, boolean z, String str, String str2, C21072617Rp c21072617Rp) {
        Intrinsics.checkNotNullParameter(conditionTypes, "conditionTypes");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = j2;
        this.LIZLLL = i2;
        this.LJ = j3;
        this.LJFF = j4;
        this.LJI = conditionTypes;
        this.LJII = z;
        this.LJIIIIZZ = str;
        this.LJIIIZ = str2;
        this.LJIIJ = c21072617Rp;
    }
}
