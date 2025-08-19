package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gpw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2348651Gpw {
    public String LIZ;
    public Integer LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public Long LJ;
    public Long LJFF;
    public Long LJI;
    public Long LJII;
    public Long LJIIIIZZ;
    public Long LJIIIZ;
    public Long LJIIJ;
    public Long LJIIJJI;
    public Long LJIIL;

    public C2348651Gpw() {
        this(null, 8191);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2348651Gpw)) {
            return false;
        }
        C2348651Gpw c2348651Gpw = (C2348651Gpw) obj;
        return Intrinsics.areEqual(this.LIZ, c2348651Gpw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2348651Gpw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2348651Gpw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2348651Gpw.LIZLLL) && Intrinsics.areEqual(this.LJ, c2348651Gpw.LJ) && Intrinsics.areEqual(this.LJFF, c2348651Gpw.LJFF) && Intrinsics.areEqual(this.LJI, c2348651Gpw.LJI) && Intrinsics.areEqual(this.LJII, c2348651Gpw.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2348651Gpw.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2348651Gpw.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2348651Gpw.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2348651Gpw.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c2348651Gpw.LJIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LJII;
        int iHashCode8 = (iHashCode7 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Long l8 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (l8 == null ? 0 : l8.hashCode())) * 31;
        Long l9 = this.LJIIL;
        return iHashCode12 + (l9 != null ? l9.hashCode() : 0);
    }

    public final String toString() {
        return "DanmuEmojiMob(scene=" + this.LIZ + ", status=" + this.LIZIZ + ", errorStage=" + this.LIZJ + ", errorCode=" + this.LIZLLL + ", validContentDuration=" + this.LJ + ", createImageDuration=" + this.LJFF + ", checkMd5Duration=" + this.LJI + ", uploadDuration=" + this.LJII + ", createEmoticonDuration=" + this.LJIIIIZZ + ", sendEmotionDuration=" + this.LJIIIZ + ", wholeDuration=" + this.LJIIJ + ", reqDuration=" + this.LJIIJJI + ", sendStartTime=" + this.LJIIL + ')';
    }

    public C2348651Gpw(String str, int i) {
        this.LIZ = (i & 1) != 0 ? null : str;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
    }
}
