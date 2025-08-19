package X;

import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.GrassTypeForKind;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ciH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1026620ciH {
    public final Aweme LIZ;
    public Aweme LIZIZ;
    public final C1026570ciC LIZJ;
    public C1026570ciC LIZLLL;
    public final String LJ;
    public String LJFF;
    public final C1026630ciI LJI;
    public final C1026610ciG LJII;
    public final C1026650ciK LJIIIIZZ;
    public final String LJIIIZ;
    public final Boolean LJIIJ;
    public final String LJIIJJI;
    public final Boolean LJIIL;
    public Boolean LJIILIIL;
    public final Long LJIILJJIL;
    public int LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1026620ciH)) {
            return false;
        }
        C1026620ciH c1026620ciH = (C1026620ciH) obj;
        return Intrinsics.areEqual(this.LIZ, c1026620ciH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1026620ciH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1026620ciH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1026620ciH.LIZLLL) && Intrinsics.areEqual(this.LJ, c1026620ciH.LJ) && Intrinsics.areEqual(this.LJFF, c1026620ciH.LJFF) && Intrinsics.areEqual(this.LJI, c1026620ciH.LJI) && Intrinsics.areEqual(this.LJII, c1026620ciH.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1026620ciH.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1026620ciH.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1026620ciH.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1026620ciH.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1026620ciH.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1026620ciH.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1026620ciH.LJIILJJIL) && this.LJIILL == c1026620ciH.LJIILL;
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        Aweme aweme2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (aweme2 == null ? 0 : aweme2.hashCode())) * 31;
        C1026570ciC c1026570ciC = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1026570ciC == null ? 0 : c1026570ciC.hashCode())) * 31;
        C1026570ciC c1026570ciC2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1026570ciC2 == null ? 0 : c1026570ciC2.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1026630ciI c1026630ciI = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1026630ciI == null ? 0 : c1026630ciI.hashCode())) * 31;
        C1026610ciG c1026610ciG = this.LJII;
        int iHashCode8 = (iHashCode7 + (c1026610ciG == null ? 0 : c1026610ciG.hashCode())) * 31;
        C1026650ciK c1026650ciK = this.LJIIIIZZ;
        int iHashCode9 = (((iHashCode8 + (c1026650ciK == null ? 0 : c1026650ciK.hashCode())) * 31) + this.LJIIIZ.hashCode()) * 31;
        Boolean bool = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool2 = this.LJIIL;
        int iHashCode12 = (iHashCode11 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJIILIIL;
        int iHashCode13 = (iHashCode12 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Long l = this.LJIILJJIL;
        return ((iHashCode13 + (l != null ? l.hashCode() : 0)) * 31) + this.LJIILL;
    }

    public final String toString() {
        return "GrassParams(aweme=" + this.LIZ + ", currentAweme=" + this.LIZIZ + ", mallTabExtra=" + this.LIZJ + ", currentMallTabExtra=" + this.LIZLLL + ", enterFrom=" + this.LJ + ", currentEnterFrom=" + this.LJFF + ", interestAction=" + this.LJI + ", implicitAction=" + this.LJII + ", reqAction=" + this.LJIIIIZZ + ", grassSourceType=" + this.LJIIIZ + ", canShowTab=" + this.LJIIJ + ", grassLevel=" + this.LJIIJJI + ", supportLeftSlide=" + this.LJIIL + ", supportLeftSlideV2=" + this.LJIILIIL + ", grassTime=" + this.LJIILJJIL + ", kind=" + this.LJIILL + ')';
    }

    public C1026620ciH(Aweme aweme, Aweme aweme2, C1026570ciC c1026570ciC, C1026570ciC c1026570ciC2, String str, String str2, C1026630ciI c1026630ciI, C1026610ciG c1026610ciG, C1026650ciK c1026650ciK, String grassSourceType, Boolean bool, String str3, Boolean bool2, Boolean bool3, Long l, int i, int i2) {
        C1026650ciK c1026650ciK2 = c1026650ciK;
        Boolean bool4 = bool2;
        String str4 = str3;
        Boolean bool5 = bool;
        int kind = i;
        Boolean bool6 = bool3;
        C1026610ciG c1026610ciG2 = (i2 & 128) != 0 ? null : c1026610ciG;
        c1026650ciK2 = (i2 & 256) != 0 ? null : c1026650ciK2;
        bool5 = (i2 & 1024) != 0 ? null : bool5;
        str4 = (i2 & 2048) != 0 ? null : str4;
        bool4 = (i2 & 4096) != 0 ? null : bool4;
        bool6 = (i2 & 8192) != 0 ? null : bool6;
        Long l2 = (i2 & 16384) == 0 ? l : null;
        kind = (i2 & 32768) != 0 ? GrassTypeForKind.INTEREST_ACTION.getKind() : kind;
        Intrinsics.checkNotNullParameter(grassSourceType, "grassSourceType");
        this.LIZ = aweme;
        this.LIZIZ = aweme2;
        this.LIZJ = c1026570ciC;
        this.LIZLLL = c1026570ciC2;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = c1026630ciI;
        this.LJII = c1026610ciG2;
        this.LJIIIIZZ = c1026650ciK2;
        this.LJIIIZ = grassSourceType;
        this.LJIIJ = bool5;
        this.LJIIJJI = str4;
        this.LJIIL = bool4;
        this.LJIILIIL = bool6;
        this.LJIILJJIL = l2;
        this.LJIILL = kind;
    }
}
