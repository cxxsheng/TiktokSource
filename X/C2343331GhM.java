package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GhM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343331GhM {
    public final C1GM4 LIZ;
    public final C2341321Ge7 LIZIZ;
    public final C2341301Ge5 LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final String LJI;
    public final String LJII;
    public final long LJIIIIZZ;
    public long LJIIIZ;
    public int LJIIJ;

    public C2343331GhM() {
        this(null, null, null, 0L, 0L, 0L, null, null, 0L, 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2343331GhM)) {
            return false;
        }
        C2343331GhM c2343331GhM = (C2343331GhM) obj;
        return Intrinsics.areEqual(this.LIZ, c2343331GhM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2343331GhM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2343331GhM.LIZJ) && this.LIZLLL == c2343331GhM.LIZLLL && this.LJ == c2343331GhM.LJ && this.LJFF == c2343331GhM.LJFF && Intrinsics.areEqual(this.LJI, c2343331GhM.LJI) && Intrinsics.areEqual(this.LJII, c2343331GhM.LJII) && this.LJIIIIZZ == c2343331GhM.LJIIIIZZ && this.LJIIIZ == c2343331GhM.LJIIIZ && this.LJIIJ == c2343331GhM.LJIIJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C2341321Ge7 c2341321Ge7 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c2341321Ge7 == null ? 0 : c2341321Ge7.hashCode())) * 31;
        C2341301Ge5 c2341301Ge5 = this.LIZJ;
        int iHashCode3 = c2341301Ge5 == null ? 0 : c2341301Ge5.hashCode();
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

    public C2343331GhM(C1GM4 currentState, C2341321Ge7 c2341321Ge7, C2341301Ge5 c2341301Ge5, long j, long j2, long j3, String str, String str2, long j4, int i) {
        currentState = (i & 1) != 0 ? C1GM4.LIZ : currentState;
        c2341321Ge7 = (i & 2) != 0 ? null : c2341321Ge7;
        c2341301Ge5 = (i & 4) != 0 ? null : c2341301Ge5;
        j = (i & 8) != 0 ? 0L : j;
        j2 = (i & 16) != 0 ? 0L : j2;
        j3 = (i & 32) != 0 ? 0L : j3;
        str = (i & 64) != 0 ? null : str;
        String str3 = (i & 128) == 0 ? str2 : null;
        j4 = (i & 256) != 0 ? 0L : j4;
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        this.LIZ = currentState;
        this.LIZIZ = c2341321Ge7;
        this.LIZJ = c2341301Ge5;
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
