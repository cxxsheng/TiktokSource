package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04If, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1116604If {
    public Boolean LIZ;
    public Boolean LIZIZ;
    public long LIZJ;
    public Boolean LIZLLL;
    public Boolean LJ;
    public Boolean LJFF;
    public Boolean LJI;
    public Boolean LJII;
    public Boolean LJIIIIZZ;
    public String LJIIIZ;
    public Boolean LJIIJ;
    public long LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;

    public C1116604If() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1116604If)) {
            return false;
        }
        C1116604If c1116604If = (C1116604If) obj;
        return Intrinsics.areEqual(this.LIZ, c1116604If.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1116604If.LIZIZ) && this.LIZJ == c1116604If.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1116604If.LIZLLL) && Intrinsics.areEqual(this.LJ, c1116604If.LJ) && Intrinsics.areEqual(this.LJFF, c1116604If.LJFF) && Intrinsics.areEqual(this.LJI, c1116604If.LJI) && Intrinsics.areEqual(this.LJII, c1116604If.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1116604If.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1116604If.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1116604If.LJIIJ) && this.LJIIJJI == c1116604If.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1116604If.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1116604If.LJIILIIL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = bool2 == null ? 0 : bool2.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Boolean bool3 = this.LIZLLL;
        int iHashCode3 = (i + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.LJI;
        int iHashCode6 = (iHashCode5 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.LJII;
        int iHashCode7 = (iHashCode6 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        String str = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool9 = this.LJIIJ;
        int iHashCode10 = bool9 == null ? 0 : bool9.hashCode();
        long j2 = this.LJIIJJI;
        int i2 = (((iHashCode9 + iHashCode10) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.LJIIL;
        int iHashCode11 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIILIIL;
        return iHashCode11 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "LiveRoomNodeMonitor(isFirstRoom=" + this.LIZ + ", isOnCreateSuccess=" + this.LIZIZ + ", startRoomStartTime=" + this.LIZJ + ", startRoomSuccess=" + this.LIZLLL + ", playWidgetLoadSuccess=" + this.LJ + ", enterRoomPreApiSuccess=" + this.LJFF + ", enterRoomApiSuccess=" + this.LJI + ", firstFrameSuccess=" + this.LJII + ", componentLoadSuccess=" + this.LJIIIIZZ + ", lastWidgetLevel=" + this.LJIIIZ + ", stopRoomSuccess=" + this.LJIIJ + ", stopRoomTime=" + this.LJIIJJI + ", enterMethod=" + this.LJIIL + ", enterFromMerge=" + this.LJIILIIL + ')';
    }

    public C1116604If(int i) {
        Boolean bool = Boolean.FALSE;
        this.LIZ = bool;
        this.LIZIZ = bool;
        this.LIZJ = 0L;
        this.LIZLLL = bool;
        this.LJ = bool;
        this.LJFF = bool;
        this.LJI = bool;
        this.LJII = bool;
        this.LJIIIIZZ = bool;
        this.LJIIIZ = "";
        this.LJIIJ = bool;
        this.LJIIJJI = 0L;
        this.LJIIL = "";
        this.LJIILIIL = "";
    }
}
