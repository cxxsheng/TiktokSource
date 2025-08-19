package X;

import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.bubble.BubbleInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ciJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1026640ciJ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final C1026610ciG LJ;
    public final C1026630ciI LJFF;
    public final C1026650ciK LJI;
    public final String LJII;
    public final Boolean LJIIIIZZ;
    public final String LJIIIZ;
    public final Boolean LJIIJ;
    public final Boolean LJIIJJI;
    public final BubbleInfo LJIIL;
    public final BubbleInfo LJIILIIL;
    public final String LJIILJJIL;
    public final Integer LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1026640ciJ)) {
            return false;
        }
        C1026640ciJ c1026640ciJ = (C1026640ciJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1026640ciJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1026640ciJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1026640ciJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1026640ciJ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1026640ciJ.LJ) && Intrinsics.areEqual(this.LJFF, c1026640ciJ.LJFF) && Intrinsics.areEqual(this.LJI, c1026640ciJ.LJI) && Intrinsics.areEqual(this.LJII, c1026640ciJ.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1026640ciJ.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1026640ciJ.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1026640ciJ.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1026640ciJ.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1026640ciJ.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1026640ciJ.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1026640ciJ.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1026640ciJ.LJIILL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C1026610ciG c1026610ciG = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1026610ciG == null ? 0 : c1026610ciG.hashCode())) * 31;
        C1026630ciI c1026630ciI = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1026630ciI == null ? 0 : c1026630ciI.hashCode())) * 31;
        C1026650ciK c1026650ciK = this.LJI;
        int iHashCode7 = (((iHashCode6 + (c1026650ciK == null ? 0 : c1026650ciK.hashCode())) * 31) + this.LJII.hashCode()) * 31;
        Boolean bool = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool2 = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        BubbleInfo bubbleInfo = this.LJIIL;
        int iHashCode12 = (iHashCode11 + (bubbleInfo == null ? 0 : bubbleInfo.hashCode())) * 31;
        BubbleInfo bubbleInfo2 = this.LJIILIIL;
        int iHashCode13 = (iHashCode12 + (bubbleInfo2 == null ? 0 : bubbleInfo2.hashCode())) * 31;
        String str6 = this.LJIILJJIL;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.LJIILL;
        return iHashCode14 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "DebugGrassParams(awemeId=" + this.LIZ + ", currentAwemeId=" + this.LIZIZ + ", enterFrom=" + this.LIZJ + ", currentEnterFrom=" + this.LIZLLL + ", implicitAction=" + this.LJ + ", interestAction=" + this.LJFF + ", reqAction=" + this.LJI + ", grassSourceType=" + this.LJII + ", canShowTab=" + this.LJIIIIZZ + ", grassLevel=" + this.LJIIIZ + ", supportLeftSlide=" + this.LJIIJ + ", supportLeftSlideV2=" + this.LJIIJJI + ", bubbleInfo=" + this.LJIIL + ", pitayaBubbleInfo=" + this.LJIILIIL + ", grassTime=" + this.LJIILJJIL + ", kind=" + this.LJIILL + ')';
    }

    public C1026640ciJ(String str, String str2, String str3, String str4, C1026610ciG c1026610ciG, C1026630ciI c1026630ciI, C1026650ciK c1026650ciK, String grassSourceType, Boolean bool, String str5, Boolean bool2, Boolean bool3, BubbleInfo bubbleInfo, BubbleInfo bubbleInfo2, String str6, Integer num) {
        Intrinsics.checkNotNullParameter(grassSourceType, "grassSourceType");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = c1026610ciG;
        this.LJFF = c1026630ciI;
        this.LJI = c1026650ciK;
        this.LJII = grassSourceType;
        this.LJIIIIZZ = bool;
        this.LJIIIZ = str5;
        this.LJIIJ = bool2;
        this.LJIIJJI = bool3;
        this.LJIIL = bubbleInfo;
        this.LJIILIIL = bubbleInfo2;
        this.LJIILJJIL = str6;
        this.LJIILL = num;
    }
}
