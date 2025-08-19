package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GhN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343341GhN {
    public final C1GM8 LIZ;
    public final C2341331Ge8 LIZIZ;
    public final C2341311Ge6 LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final String LJI;
    public final String LJII;
    public final long LJIIIIZZ;
    public long LJIIIZ;
    public int LJIIJ;

    public C2343341GhN() {
        this(null, null, null, 0L, 0L, 0L, null, null, 0L, 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2343341GhN)) {
            return false;
        }
        C2343341GhN c2343341GhN = (C2343341GhN) obj;
        return Intrinsics.areEqual(this.LIZ, c2343341GhN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2343341GhN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2343341GhN.LIZJ) && this.LIZLLL == c2343341GhN.LIZLLL && this.LJ == c2343341GhN.LJ && this.LJFF == c2343341GhN.LJFF && Intrinsics.areEqual(this.LJI, c2343341GhN.LJI) && Intrinsics.areEqual(this.LJII, c2343341GhN.LJII) && this.LJIIIIZZ == c2343341GhN.LJIIIIZZ && this.LJIIIZ == c2343341GhN.LJIIIZ && this.LJIIJ == c2343341GhN.LJIIJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C2341331Ge8 c2341331Ge8 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c2341331Ge8 == null ? 0 : c2341331Ge8.hashCode())) * 31;
        C2341311Ge6 c2341311Ge6 = this.LIZJ;
        int iHashCode3 = c2341311Ge6 == null ? 0 : c2341311Ge6.hashCode();
        long j = this.LIZLLL;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJFF;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str = this.LJI;
        int iHashCode4 = (i3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode5 = str2 != null ? str2.hashCode() : 0;
        long j4 = this.LJIIIIZZ;
        int i4 = (((iHashCode4 + iHashCode5) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJIIIZ;
        return ((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.LJIIJ;
    }

    public final String toString() {
        return "CardData(currentState=" + this.LIZ + ", groupPurchaseCardInfo=" + this.LIZIZ + ", groupPurchaseExtra=" + this.LIZJ + ", requestStartTime=" + this.LIZLLL + ", requestDuration=" + this.LJ + ", requestTime=" + this.LJFF + ", requestFrom=" + this.LJI + ", from=" + this.LJII + ", requestEndTime=" + this.LJIIIIZZ + ", livePlatformDuration=" + this.LJIIIZ + ", enterType=" + this.LJIIJ + ')';
    }

    public C2343341GhN(C1GM8 currentState, C2341331Ge8 c2341331Ge8, C2341311Ge6 c2341311Ge6, long j, long j2, long j3, String str, String str2, long j4, int i) {
        currentState = (i & 1) != 0 ? C1GM8.LIZ : currentState;
        c2341331Ge8 = (i & 2) != 0 ? null : c2341331Ge8;
        c2341311Ge6 = (i & 4) != 0 ? null : c2341311Ge6;
        j = (i & 8) != 0 ? 0L : j;
        j2 = (i & 16) != 0 ? 0L : j2;
        j3 = (i & 32) != 0 ? 0L : j3;
        str = (i & 64) != 0 ? null : str;
        String str3 = (i & 128) == 0 ? str2 : null;
        j4 = (i & 256) != 0 ? 0L : j4;
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        this.LIZ = currentState;
        this.LIZIZ = c2341331Ge8;
        this.LIZJ = c2341311Ge6;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = j3;
        this.LJI = str;
        this.LJII = str3;
        this.LJIIIIZZ = j4;
        this.LJIIIZ = 0L;
        this.LJIIJ = 0;
    }
}
