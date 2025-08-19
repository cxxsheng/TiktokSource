package X;

import com.ss.android.ugc.aweme.effect.AIEffectCaptionModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Si9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732860Si9 {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public Function1<? super C732650Sho, Unit> LJIIJ;
    public int LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public List<AIEffectCaptionModel> LJJ;
    public boolean LJJI;
    public boolean LJJIFFI;
    public boolean LJJII;
    public boolean LJJIII;

    public C732860Si9() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C732860Si9)) {
            return false;
        }
        C732860Si9 c732860Si9 = (C732860Si9) obj;
        return this.LIZ == c732860Si9.LIZ && this.LIZIZ == c732860Si9.LIZIZ && this.LIZJ == c732860Si9.LIZJ && this.LIZLLL == c732860Si9.LIZLLL && this.LJ == c732860Si9.LJ && this.LJFF == c732860Si9.LJFF && this.LJI == c732860Si9.LJI && this.LJII == c732860Si9.LJII && this.LJIIIIZZ == c732860Si9.LJIIIIZZ && this.LJIIIZ == c732860Si9.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c732860Si9.LJIIJ) && this.LJIIJJI == c732860Si9.LJIIJJI && this.LJIIL == c732860Si9.LJIIL && this.LJIILIIL == c732860Si9.LJIILIIL && this.LJIILJJIL == c732860Si9.LJIILJJIL && this.LJIILL == c732860Si9.LJIILL && this.LJIILLIIL == c732860Si9.LJIILLIIL && this.LJIIZILJ == c732860Si9.LJIIZILJ && this.LJIJ == c732860Si9.LJIJ && this.LJIJI == c732860Si9.LJIJI && this.LJIJJ == c732860Si9.LJIJJ && this.LJIJJLI == c732860Si9.LJIJJLI && this.LJIL == c732860Si9.LJIL && Intrinsics.areEqual(this.LJJ, c732860Si9.LJJ) && this.LJJI == c732860Si9.LJJI && this.LJJIFFI == c732860Si9.LJJIFFI && this.LJJII == c732860Si9.LJJII && this.LJJIII == c732860Si9.LJJIII;
    }

    public final int hashCode() {
        int iHashCode = (((((((((((((((((((((((((((((((((((((((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31) + (this.LJIILL ? 1231 : 1237)) * 31) + (this.LJIILLIIL ? 1231 : 1237)) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31) + (this.LJIJ ? 1231 : 1237)) * 31) + (this.LJIJI ? 1231 : 1237)) * 31) + (this.LJIJJ ? 1231 : 1237)) * 31) + (this.LJIJJLI ? 1231 : 1237)) * 31) + (this.LJIL ? 1231 : 1237)) * 31;
        List<AIEffectCaptionModel> list = this.LJJ;
        return ((((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + (this.LJJI ? 1231 : 1237)) * 31) + (this.LJJIFFI ? 1231 : 1237)) * 31) + (this.LJJII ? 1231 : 1237)) * 31) + (this.LJJIII ? 1231 : 1237);
    }

    public final String toString() {
        return "EditStickerComponentRegistryConfig(enableScanSticker=" + this.LIZ + ", enableVideoQASticker=" + this.LIZIZ + ", enableInfoSticker=" + this.LIZJ + ", enableLyricSticker=" + this.LIZLLL + ", enableTextSticker=" + this.LJ + ", enableEditText=" + this.LJFF + ", enableTagSticker=" + this.LJI + ", enableLiveTagSticker=" + this.LJII + ", enableLiveTagStickerV2=" + this.LJIIIIZZ + ", enableReplySticker=" + this.LJIIIZ + ", serviceConfig=" + this.LJIIJ + ", maxStickerCount=" + this.LJIIJJI + ", enableSetTime=" + this.LJIIL + ", enableDelete=" + this.LJIILIIL + ", enablePin=" + this.LJIILJJIL + ", enableMovePauseVide=" + this.LJIILL + ", isEnableOptimizedRatioMask=" + this.LJIILLIIL + ", enableFakeFeed=" + this.LJIIZILJ + ", enableDeleteInterceptorView=" + this.LJIJ + ", enableAdsorption=" + this.LJIJI + ", enableAuxiliaryLineView=" + this.LJIJJ + ", enableTagBoarderLine=" + this.LJIJJLI + ", enableReadText=" + this.LJIL + ", aiEffectCaptionModelList=" + this.LJJ + ", useNewBorderStyle=" + this.LJJI + ", isShowEditWhenUseNewBorder=" + this.LJJIFFI + ", isInfiniEditPage=" + this.LJJII + ", enableTextStickerMaskStyle=" + this.LJJIII + ')';
    }

    public /* synthetic */ C732860Si9(int i) {
        this(true, true, true, true, true, true, true, true, false, true, AFLambdaS373S0000000_17.get$arr$(314), 30, true, false, true, false, false, true, true, true, true, true, true, null, false, false, false, false);
    }

    public C732860Si9(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, Function1<? super C732650Sho, Unit> serviceConfig, int i, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, List<AIEffectCaptionModel> list, boolean z22, boolean z23, boolean z24, boolean z25) {
        Intrinsics.checkNotNullParameter(serviceConfig, "serviceConfig");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
        this.LJII = z8;
        this.LJIIIIZZ = z9;
        this.LJIIIZ = z10;
        this.LJIIJ = serviceConfig;
        this.LJIIJJI = i;
        this.LJIIL = z11;
        this.LJIILIIL = z12;
        this.LJIILJJIL = z13;
        this.LJIILL = z14;
        this.LJIILLIIL = z15;
        this.LJIIZILJ = z16;
        this.LJIJ = z17;
        this.LJIJI = z18;
        this.LJIJJ = z19;
        this.LJIJJLI = z20;
        this.LJIL = z21;
        this.LJJ = list;
        this.LJJI = z22;
        this.LJJIFFI = z23;
        this.LJJII = z24;
        this.LJJIII = z25;
    }
}
