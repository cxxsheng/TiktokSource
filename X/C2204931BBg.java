package X;

import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BBg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204931BBg {
    public final Function1<Aweme, Unit> LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final Function2<InterfaceC2205021BBp, Aweme, Unit> LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Function1<C2204431B9i, Unit> LJIIJ;
    public final Function1<C2204431B9i, Unit> LJIIJJI;
    public final Integer LJIIL;
    public final C1BA0 LJIILIIL;
    public final boolean LJIILJJIL;
    public final boolean LJIILL;
    public final float LJIILLIIL;
    public final boolean LJIIZILJ;
    public final Function1<Aweme, Boolean> LJIJ;
    public final Function2<Aweme, LightenImageRequestBuilder, Unit> LJIJI;
    public final Function1<Boolean, Unit> LJIJJ;
    public final int LJIJJLI;
    public final Integer LJIL;
    public final boolean LJJ;
    public final boolean LJJI;

    public C2204931BBg() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2204931BBg)) {
            return false;
        }
        C2204931BBg c2204931BBg = (C2204931BBg) obj;
        return Intrinsics.areEqual(this.LIZ, c2204931BBg.LIZ) && this.LIZIZ == c2204931BBg.LIZIZ && this.LIZJ == c2204931BBg.LIZJ && this.LIZLLL == c2204931BBg.LIZLLL && this.LJ == c2204931BBg.LJ && this.LJFF == c2204931BBg.LJFF && this.LJI == c2204931BBg.LJI && Intrinsics.areEqual(this.LJII, c2204931BBg.LJII) && this.LJIIIIZZ == c2204931BBg.LJIIIIZZ && this.LJIIIZ == c2204931BBg.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c2204931BBg.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2204931BBg.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c2204931BBg.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c2204931BBg.LJIILIIL) && this.LJIILJJIL == c2204931BBg.LJIILJJIL && Intrinsics.areEqual((Object) null, (Object) null) && this.LJIILL == c2204931BBg.LJIILL && Float.compare(this.LJIILLIIL, c2204931BBg.LJIILLIIL) == 0 && this.LJIIZILJ == c2204931BBg.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c2204931BBg.LJIJ) && Intrinsics.areEqual(this.LJIJI, c2204931BBg.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c2204931BBg.LJIJJ) && this.LJIJJLI == c2204931BBg.LJIJJLI && Intrinsics.areEqual(this.LJIL, c2204931BBg.LJIL) && this.LJJ == c2204931BBg.LJJ && this.LJJI == c2204931BBg.LJJI;
    }

    public final int hashCode() {
        Function1<Aweme, Unit> function1 = this.LIZ;
        int iHashCode = (((((((((((((function1 == null ? 0 : function1.hashCode()) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        Function2<InterfaceC2205021BBp, Aweme, Unit> function2 = this.LJII;
        int iHashCode2 = (((((iHashCode + (function2 == null ? 0 : function2.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        Function1<C2204431B9i, Unit> function12 = this.LJIIJ;
        int iHashCode3 = (iHashCode2 + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function1<C2204431B9i, Unit> function13 = this.LJIIJJI;
        int iHashCode4 = (iHashCode3 + (function13 == null ? 0 : function13.hashCode())) * 31;
        Integer num = this.LJIIL;
        int iHashCode5 = (((((((((((iHashCode4 + (num == null ? 0 : num.hashCode())) * 31) + this.LJIILIIL.hashCode()) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31 * 31) + (this.LJIILL ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJIILLIIL)) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31;
        Function1<Aweme, Boolean> function14 = this.LJIJ;
        int iHashCode6 = (iHashCode5 + (function14 == null ? 0 : function14.hashCode())) * 31;
        Function2<Aweme, LightenImageRequestBuilder, Unit> function22 = this.LJIJI;
        int iHashCode7 = (iHashCode6 + (function22 == null ? 0 : function22.hashCode())) * 31;
        Function1<Boolean, Unit> function15 = this.LJIJJ;
        int iHashCode8 = (((iHashCode7 + (function15 == null ? 0 : function15.hashCode())) * 31) + this.LJIJJLI) * 31;
        Integer num2 = this.LJIL;
        return ((((iHashCode8 + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.LJJ ? 1231 : 1237)) * 31) + (this.LJJI ? 1231 : 1237);
    }

    public final String toString() {
        return "C2CardConfiguration(onDislikeAction=" + this.LIZ + ", maxTitleRowNum=" + this.LIZIZ + ", showVideoIcon=" + this.LIZJ + ", showVideoTime=" + this.LIZLLL + ", showPhotosIcon=" + this.LJ + ", dislikeToDeleteDataInner=" + this.LJFF + ", fillCoverBaseColor=" + this.LJI + ", onAttachToWindow=" + this.LJII + ", newDislikeText=" + this.LJIIIIZZ + ", supportOuterDigg=" + this.LJIIIZ + ", onFullCardClickAction=" + this.LJIIJ + ", onUserInfoClickAction=" + this.LJIIJJI + ", customDislikeToastContent=" + this.LJIIL + ", coverSizeRule=" + this.LJIILIIL + ", useNewCoverWHField=" + this.LJIILJJIL + ", imageLoadCallback=null, isEqualHeightMode=" + this.LJIILL + ", notEqualHeightMaxImageRate=" + this.LJIILLIIL + ", showRecReasonTag=" + this.LJIIZILJ + ", lpPanelInterceptor=" + this.LJIJ + ", coverCustomRequest=" + this.LJIJI + ", onLongPressPanelShow=" + this.LJIJJ + ", largeFontMode=" + this.LJIJJLI + ", srScaleType=" + this.LJIL + ", dynamicColumnCount=" + this.LJJ + ", isSlidesShowAsVideo=" + this.LJJI + ')';
    }

    public C2204931BBg(C1BA0 c1ba0, float f, boolean z, int i) {
        this.LIZ = null;
        this.LIZIZ = 1;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = true;
        this.LJFF = false;
        this.LJI = false;
        this.LJII = null;
        this.LJIIIIZZ = true;
        this.LJIIIZ = false;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = c1ba0;
        this.LJIILJJIL = false;
        this.LJIILL = false;
        this.LJIILLIIL = f;
        this.LJIIZILJ = z;
        this.LJIJ = null;
        this.LJIJI = null;
        this.LJIJJ = null;
        this.LJIJJLI = i;
        this.LJIL = null;
        this.LJJ = false;
        this.LJJI = false;
    }
}
