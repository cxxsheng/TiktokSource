package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qYi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558850qYi {
    public Aweme LIZ;
    public long LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public String LJ;
    public int LJFF;
    public int LJI;
    public C21615119bm LJII;
    public final InterfaceC934420aJZ LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public final boolean LJIIL;
    public InterfaceC1564960qiZ LJIILIIL;
    public int LJIILJJIL;
    public C18YM LJIILL;
    public int LJIILLIIL;
    public Function0<Boolean> LJIIZILJ;
    public boolean LJIJ;
    public C1566350qko LJIJI;
    public String LJIJJ;

    public C1558850qYi() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1558850qYi)) {
            return false;
        }
        C1558850qYi c1558850qYi = (C1558850qYi) obj;
        return Intrinsics.areEqual(this.LIZ, c1558850qYi.LIZ) && this.LIZIZ == c1558850qYi.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1558850qYi.LIZJ) && this.LIZLLL == c1558850qYi.LIZLLL && Intrinsics.areEqual(this.LJ, c1558850qYi.LJ) && this.LJFF == c1558850qYi.LJFF && this.LJI == c1558850qYi.LJI && Intrinsics.areEqual(this.LJII, c1558850qYi.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1558850qYi.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1558850qYi.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1558850qYi.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1558850qYi.LJIIJJI) && this.LJIIL == c1558850qYi.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c1558850qYi.LJIILIIL) && this.LJIILJJIL == c1558850qYi.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c1558850qYi.LJIILL) && this.LJIILLIIL == c1558850qYi.LJIILLIIL && Intrinsics.areEqual(this.LJIIZILJ, c1558850qYi.LJIIZILJ) && this.LJIJ == c1558850qYi.LJIJ && Intrinsics.areEqual(this.LJIJI, c1558850qYi.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c1558850qYi.LJIJJ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = aweme == null ? 0 : aweme.hashCode();
        long j = this.LIZIZ;
        int iHashCode2 = ((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ.hashCode()) * 31;
        long j2 = this.LIZLLL;
        int iHashCode3 = (((((((iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        C21615119bm c21615119bm = this.LJII;
        int iHashCode4 = (iHashCode3 + (c21615119bm == null ? 0 : c21615119bm.hashCode())) * 31;
        InterfaceC934420aJZ interfaceC934420aJZ = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (interfaceC934420aJZ == null ? 0 : interfaceC934420aJZ.hashCode())) * 31;
        String str = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIJ;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIJJI;
        int iHashCode8 = (((iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJIIL ? 1231 : 1237)) * 31;
        InterfaceC1564960qiZ interfaceC1564960qiZ = this.LJIILIIL;
        int iHashCode9 = (((iHashCode8 + (interfaceC1564960qiZ == null ? 0 : interfaceC1564960qiZ.hashCode())) * 31) + this.LJIILJJIL) * 31;
        C18YM c18ym = this.LJIILL;
        int iHashCode10 = (((iHashCode9 + (c18ym == null ? 0 : c18ym.hashCode())) * 31) + this.LJIILLIIL) * 31;
        Function0<Boolean> function0 = this.LJIIZILJ;
        int iHashCode11 = (((iHashCode10 + (function0 == null ? 0 : function0.hashCode())) * 31) + (this.LJIJ ? 1231 : 1237)) * 31;
        C1566350qko c1566350qko = this.LJIJI;
        int iHashCode12 = (iHashCode11 + (c1566350qko == null ? 0 : c1566350qko.hashCode())) * 31;
        String str4 = this.LJIJJ;
        return iHashCode12 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return "CommonData(aweme=" + this.LIZ + ", creativeId=" + this.LIZIZ + ", logExtra=" + this.LIZJ + ", groupId=" + this.LIZLLL + ", adType=" + this.LJ + ", adSystemOrigin=" + this.LJFF + ", clickFrom=" + this.LJI + ", adViewController=" + this.LJII + ", topviewClickCallback=" + this.LJIIIIZZ + ", enterMethod=" + this.LJIIIZ + ", eventType=" + this.LJIIJ + ", btmToken=" + this.LJIIJJI + ", smoothScroll=" + this.LJIIL + ", adOpenCallback=" + this.LJIILIIL + ", scene=" + this.LJIILJJIL + ", splashAdInfo=" + this.LJIILL + ", splashClickType=" + this.LJIILLIIL + ", scrollSwitchFun=" + this.LJIIZILJ + ", isFromSearchResult=" + this.LJIJ + ", extraControlData=" + this.LJIJI + ", skuSessionId=" + this.LJIJJ + ')';
    }

    public C1558850qYi(Object obj) {
        this.LIZ = null;
        this.LIZIZ = 0L;
        this.LIZJ = "";
        this.LIZLLL = 0L;
        this.LJ = "";
        this.LJFF = 0;
        this.LJI = 0;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = true;
        this.LJIILIIL = null;
        this.LJIILJJIL = 0;
        this.LJIILL = null;
        this.LJIILLIIL = 0;
        this.LJIIZILJ = null;
        this.LJIJ = false;
        this.LJIJI = null;
        this.LJIJJ = null;
    }
}
