package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Snt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736420Snt {
    public final Integer LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;
    public final Float LIZLLL;
    public final Float LJ;
    public final Float LJFF;
    public final Float LJI;
    public final Float LJII;
    public final Float LJIIIIZZ;
    public final Float LJIIIZ;
    public final Float LJIIJ;
    public final Integer LJIIJJI;
    public final Long LJIIL;

    public C736420Snt() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C736420Snt)) {
            return false;
        }
        C736420Snt c736420Snt = (C736420Snt) obj;
        return Intrinsics.areEqual(this.LIZ, c736420Snt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c736420Snt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c736420Snt.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c736420Snt.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c736420Snt.LJ) && Intrinsics.areEqual((Object) this.LJFF, (Object) c736420Snt.LJFF) && Intrinsics.areEqual((Object) this.LJI, (Object) c736420Snt.LJI) && Intrinsics.areEqual((Object) this.LJII, (Object) c736420Snt.LJII) && Intrinsics.areEqual((Object) this.LJIIIIZZ, (Object) c736420Snt.LJIIIIZZ) && Intrinsics.areEqual((Object) this.LJIIIZ, (Object) c736420Snt.LJIIIZ) && Intrinsics.areEqual((Object) this.LJIIJ, (Object) c736420Snt.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c736420Snt.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c736420Snt.LJIIL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Float f = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (f5 == null ? 0 : f5.hashCode())) * 31;
        Float f6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (f6 == null ? 0 : f6.hashCode())) * 31;
        Float f7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (f7 == null ? 0 : f7.hashCode())) * 31;
        Float f8 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (f8 == null ? 0 : f8.hashCode())) * 31;
        Integer num2 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.LJIIL;
        return iHashCode12 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "PreviewScaleParams(backGroundColor=" + this.LIZ + ", scaleStart=" + this.LIZIZ + ", scaleUp=" + this.LIZJ + ", originScale=" + this.LIZLLL + ", targetScale=" + this.LJ + ", companionWidth=" + this.LJFF + ", companionHeight=" + this.LJI + ", originLeftMargin=" + this.LJII + ", originTopMargin=" + this.LJIIIIZZ + ", topMargin=" + this.LJIIIZ + ", leftMargin=" + this.LJIIJ + ", transY=" + this.LJIIJJI + ", animDuration=" + this.LJIIL + ')';
    }

    public C736420Snt(Integer num, Boolean bool, Boolean bool2, Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Float f7, Float f8, Integer num2, Long l, int i) {
        num = (i & 1) != 0 ? null : num;
        bool = (i & 2) != 0 ? null : bool;
        bool2 = (i & 4) != 0 ? null : bool2;
        f = (i & 8) != 0 ? null : f;
        f2 = (i & 16) != 0 ? null : f2;
        f3 = (i & 32) != 0 ? null : f3;
        f4 = (i & 64) != 0 ? null : f4;
        f5 = (i & 128) != 0 ? null : f5;
        f6 = (i & 256) != 0 ? null : f6;
        f7 = (i & 512) != 0 ? null : f7;
        f8 = (i & 1024) != 0 ? null : f8;
        num2 = (i & 2048) != 0 ? null : num2;
        Long l2 = (i & 4096) == 0 ? l : null;
        this.LIZ = num;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = f;
        this.LJ = f2;
        this.LJFF = f3;
        this.LJI = f4;
        this.LJII = f5;
        this.LJIIIIZZ = f6;
        this.LJIIIZ = f7;
        this.LJIIJ = f8;
        this.LJIIJJI = num2;
        this.LJIIL = l2;
    }
}
