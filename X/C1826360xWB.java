package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xWB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1826360xWB {
    public final Function1<? super ViewGroup, ? extends Pair<? extends View, ? extends View>> LIZ;
    public final Function1<? super ViewPager, Unit> LIZIZ;
    public final Function1<? super TabLayout, Unit> LIZJ;
    public final Function1<? super ViewGroup, Unit> LIZLLL;
    public final Function1<? super ViewGroup, Unit> LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final Interpolator LJIIIIZZ;
    public final int LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final Function2<Float, Float, Unit> LJIILIIL;
    public final boolean LJIILJJIL;
    public final boolean LJIILL;
    public final int LJIILLIIL;
    public final boolean LJIIZILJ;
    public final boolean LJIJ;
    public final boolean LJIJI;
    public final Function1<? super View, ? extends View.OnTouchListener> LJIJJ;
    public final float LJIJJLI;
    public final boolean LJIL;
    public final boolean LJJ;
    public final Function1<Boolean, Unit> LJJI;
    public final boolean LJJIFFI;
    public final float LJJII;
    public final float LJJIII;
    public final boolean LJJIIJ;
    public final boolean LJJIIJZLJL;
    public final C1826240xVz LJJIIZ;

    public C1826360xWB() {
        this(null, null, 0, 0, 0, null, null, 0.0f, 0.0f, false, false, UserPublishActiveness.INVALID_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1826360xWB)) {
            return false;
        }
        C1826360xWB c1826360xWB = (C1826360xWB) obj;
        return Intrinsics.areEqual(this.LIZ, c1826360xWB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1826360xWB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1826360xWB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1826360xWB.LIZLLL) && Intrinsics.areEqual(this.LJ, c1826360xWB.LJ) && this.LJFF == c1826360xWB.LJFF && this.LJI == c1826360xWB.LJI && this.LJII == c1826360xWB.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1826360xWB.LJIIIIZZ) && this.LJIIIZ == c1826360xWB.LJIIIZ && this.LJIIJ == c1826360xWB.LJIIJ && this.LJIIJJI == c1826360xWB.LJIIJJI && this.LJIIL == c1826360xWB.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c1826360xWB.LJIILIIL) && this.LJIILJJIL == c1826360xWB.LJIILJJIL && this.LJIILL == c1826360xWB.LJIILL && this.LJIILLIIL == c1826360xWB.LJIILLIIL && this.LJIIZILJ == c1826360xWB.LJIIZILJ && this.LJIJ == c1826360xWB.LJIJ && this.LJIJI == c1826360xWB.LJIJI && Intrinsics.areEqual(this.LJIJJ, c1826360xWB.LJIJJ) && Float.compare(this.LJIJJLI, c1826360xWB.LJIJJLI) == 0 && this.LJIL == c1826360xWB.LJIL && this.LJJ == c1826360xWB.LJJ && Intrinsics.areEqual(this.LJJI, c1826360xWB.LJJI) && this.LJJIFFI == c1826360xWB.LJJIFFI && Float.compare(this.LJJII, c1826360xWB.LJJII) == 0 && Float.compare(this.LJJIII, c1826360xWB.LJJIII) == 0 && this.LJJIIJ == c1826360xWB.LJJIIJ && this.LJJIIJZLJL == c1826360xWB.LJJIIJZLJL && Intrinsics.areEqual(this.LJJIIZ, c1826360xWB.LJJIIZ);
    }

    public final int hashCode() {
        Function1<? super ViewGroup, ? extends Pair<? extends View, ? extends View>> function1 = this.LIZ;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function1<? super ViewPager, Unit> function12 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function1<? super TabLayout, Unit> function13 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (function13 == null ? 0 : function13.hashCode())) * 31;
        Function1<? super ViewGroup, Unit> function14 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (function14 == null ? 0 : function14.hashCode())) * 31;
        Function1<? super ViewGroup, Unit> function15 = this.LJ;
        int iHashCode5 = (((((((((((((((((iHashCode4 + (function15 == null ? 0 : function15.hashCode())) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31;
        Function2<Float, Float, Unit> function2 = this.LJIILIIL;
        int iHashCode6 = (((((((((((((iHashCode5 + (function2 == null ? 0 : function2.hashCode())) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31) + (this.LJIILL ? 1231 : 1237)) * 31) + this.LJIILLIIL) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31) + (this.LJIJ ? 1231 : 1237)) * 31) + (this.LJIJI ? 1231 : 1237)) * 31;
        Function1<? super View, ? extends View.OnTouchListener> function16 = this.LJIJJ;
        int iHashCode7 = (((((((iHashCode6 + (function16 == null ? 0 : function16.hashCode())) * 31) + Float.floatToIntBits(this.LJIJJLI)) * 31) + (this.LJIL ? 1231 : 1237)) * 31) + (this.LJJ ? 1231 : 1237)) * 31;
        Function1<Boolean, Unit> function17 = this.LJJI;
        return ((((((((((((iHashCode7 + (function17 != null ? function17.hashCode() : 0)) * 31) + (this.LJJIFFI ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJJII)) * 31) + Float.floatToIntBits(this.LJJIII)) * 31) + (this.LJJIIJ ? 1231 : 1237)) * 31) + (this.LJJIIJZLJL ? 1231 : 1237)) * 31) + this.LJJIIZ.hashCode();
    }

    public final String toString() {
        return "StickerContentViewConfig(emptyRetryView=" + this.LIZ + ", viewPagerConfig=" + this.LIZIZ + ", tabLayoutConfig=" + this.LIZJ + ", bottomRecordBarConfig=" + this.LIZLLL + ", searchBottomRecordBarConfig=" + this.LJ + ", searchGuessTitleTextColor=" + this.LJFF + ", searchInputTitleTextColor=" + this.LJI + ", searchInputHintTitleTextColor=" + this.LJII + ", interpolator=" + this.LJIIIIZZ + ", searchTypeTT=" + this.LJIIIZ + ", isShowStickerComplianceTips=" + this.LJIIJ + ", showEffectDiscoverExploreMore=" + this.LJIIJJI + ", showEffectDiscoverSearchIcon=" + this.LJIIL + ", outsideClickCallback=" + this.LJIILIIL + ", searchNewStrategy=" + this.LJIILJJIL + ", searchStickerSug=" + this.LJIILL + ", offscreenPageLimit=" + this.LJIILLIIL + ", enableNewStickerPanel=" + this.LJIIZILJ + ", enableNewStickerPanelV2=" + this.LJIJ + ", enableDirectMETEdit=" + this.LJIJI + ", handleOnTouchListener=" + this.LJIJJ + ", stickerPanelSizeType=" + this.LJIJJLI + ", adjustRecordButtonPosition=" + this.LJIL + ", useEnhancedTrayFeature=" + this.LJJ + ", showOrHideListener=" + this.LJJI + ", loadStickersOnCategoryVisible=" + this.LJJIFFI + ", favoriteIconLeftPadding=" + this.LJJII + ", favoriteIconBottomPadding=" + this.LJJIII + ", toolsOptCollectService=" + this.LJJIIJ + ", clearView=" + this.LJJIIJZLJL + ", panelDragConfig=" + this.LJJIIZ + ')';
    }

    public C1826360xWB(Function1 function1, Function1 function12, int i, int i2, int i3, InterpolatorC1392700mEj interpolatorC1392700mEj, Function2 function2, float f, float f2, boolean z, boolean z2, int i4) {
        int i5;
        C1826240xVz panelDragConfig;
        Function1 function13 = function12;
        int i6 = i;
        int i7 = i2;
        int i8 = i3;
        InterpolatorC1392700mEj interpolator = interpolatorC1392700mEj;
        Function2 function22 = function2;
        float f3 = f;
        float f4 = f2;
        boolean z3 = z;
        boolean z4 = z2;
        Function1 function14 = (i4 & 8) != 0 ? null : function1;
        function13 = (i4 & 16) != 0 ? null : function13;
        i6 = (i4 & 32) != 0 ? R.color.__res_0x7f061bec : i6;
        i7 = (i4 & 64) != 0 ? R.color.__res_0x7f061bea : i7;
        i8 = (i4 & 128) != 0 ? R.color.__res_0x7f061bed : i8;
        interpolator = (i4 & 256) != 0 ? new InterpolatorC1392700mEj() : interpolator;
        function22 = (i4 & 8192) != 0 ? null : function22;
        if ((65536 & i4) != 0) {
            i5 = 3;
        } else {
            i5 = 0;
        }
        f3 = (67108864 & i4) != 0 ? 0.0f : f3;
        f4 = (134217728 & i4) != 0 ? 0.0f : f4;
        z3 = (268435456 & i4) != 0 ? false : z3;
        z4 = (536870912 & i4) != 0 ? true : z4;
        if ((i4 & 1073741824) != 0) {
            panelDragConfig = new C1826240xVz(null);
        } else {
            panelDragConfig = null;
        }
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        Intrinsics.checkNotNullParameter(panelDragConfig, "panelDragConfig");
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = function14;
        this.LJ = function13;
        this.LJFF = i6;
        this.LJI = i7;
        this.LJII = i8;
        this.LJIIIIZZ = interpolator;
        this.LJIIIZ = 0;
        this.LJIIJ = false;
        this.LJIIJJI = false;
        this.LJIIL = false;
        this.LJIILIIL = function22;
        this.LJIILJJIL = false;
        this.LJIILL = false;
        this.LJIILLIIL = i5;
        this.LJIIZILJ = false;
        this.LJIJ = false;
        this.LJIJI = false;
        this.LJIJJ = null;
        this.LJIJJLI = 0.0f;
        this.LJIL = false;
        this.LJJ = false;
        this.LJJI = null;
        this.LJJIFFI = false;
        this.LJJII = f3;
        this.LJJIII = f4;
        this.LJJIIJ = z3;
        this.LJJIIJZLJL = z4;
        this.LJJIIZ = panelDragConfig;
    }
}
