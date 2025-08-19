package X;

import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.sticker.panel.StickerIconOptiConfig;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301131EvU {
    public final Pair<String, String> LIZ;
    public final Function0<Boolean> LIZIZ;
    public final Function0<Boolean> LIZJ;
    public final Function0<Boolean> LIZLLL;
    public final Function0<Boolean> LJ;
    public final Function0<Boolean> LJFF;
    public final Function0<Float> LJI;
    public final Function0<Integer> LJII;
    public final Function0<Boolean> LJIIIIZZ;
    public final Function0<Boolean> LJIIIZ;
    public final int LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;
    public final float LJIILLIIL;
    public final int LJIIZILJ;
    public final Function0<StickerIconOptiConfig> LJIJ;
    public final Function0<Boolean> LJIJI;
    public final boolean LJIJJ;
    public final Function0<AbstractC1390720mBX> LJIJJLI;
    public final Integer LJIL;
    public final int LJJ;
    public final Integer LJJI;

    public C2301131EvU() {
        this(null, null, null, null, null, null, null, null, null, null, false, false, false, 0, 0, 0, null, null, null, null, 0, null, 33554431);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2301131EvU)) {
            return false;
        }
        C2301131EvU c2301131EvU = (C2301131EvU) obj;
        return Intrinsics.areEqual(this.LIZ, c2301131EvU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2301131EvU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2301131EvU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2301131EvU.LIZLLL) && Intrinsics.areEqual(this.LJ, c2301131EvU.LJ) && Intrinsics.areEqual(this.LJFF, c2301131EvU.LJFF) && Intrinsics.areEqual(this.LJI, c2301131EvU.LJI) && Intrinsics.areEqual(this.LJII, c2301131EvU.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2301131EvU.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2301131EvU.LJIIIZ) && this.LJIIJ == c2301131EvU.LJIIJ && this.LJIIJJI == c2301131EvU.LJIIJJI && this.LJIIL == c2301131EvU.LJIIL && this.LJIILIIL == c2301131EvU.LJIILIIL && this.LJIILJJIL == c2301131EvU.LJIILJJIL && this.LJIILL == c2301131EvU.LJIILL && Float.compare(this.LJIILLIIL, c2301131EvU.LJIILLIIL) == 0 && this.LJIIZILJ == c2301131EvU.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c2301131EvU.LJIJ) && Intrinsics.areEqual(this.LJIJI, c2301131EvU.LJIJI) && this.LJIJJ == c2301131EvU.LJIJJ && Intrinsics.areEqual(this.LJIJJLI, c2301131EvU.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c2301131EvU.LJIL) && this.LJJ == c2301131EvU.LJJ && Intrinsics.areEqual(this.LJJI, c2301131EvU.LJJI);
    }

    public final int hashCode() {
        Pair<String, String> pair = this.LIZ;
        int iHashCode = (((((((((((((((((((((((((((((((((((((((((pair == null ? 0 : pair.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + this.LJIILJJIL) * 31) + this.LJIILL) * 31) + Float.floatToIntBits(this.LJIILLIIL)) * 31) + this.LJIIZILJ) * 31) + this.LJIJ.hashCode()) * 31) + this.LJIJI.hashCode()) * 31) + (this.LJIJJ ? 1231 : 1237)) * 31;
        Function0<AbstractC1390720mBX> function0 = this.LJIJJLI;
        int iHashCode2 = (iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31;
        Integer num = this.LJIL;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.LJJ) * 31;
        Integer num2 = this.LJJI;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "UIConfig(accessibilityEventDesc=" + this.LIZ + ", hideFavoriteAndMoreBtn=" + this.LIZIZ + ", supportCancel=" + this.LIZJ + ", autoUseLastScrollEffectAfterCancel=" + this.LIZLLL + ", supportFirstItemDivider=" + this.LJ + ", supportScrollApply=" + this.LJFF + ", scrollThreshold=" + this.LJI + ", scrollContinuousCount=" + this.LJII + ", scrollFPSMonitor=" + this.LJIIIIZZ + ", enableVibrate=" + this.LJIIIZ + ", slideSlipStickerTapTimeout=" + this.LJIIJ + ", enableOptiDoTrace=" + this.LJIIJJI + ", enableOptiDoTraceGap=" + this.LJIIL + ", enableOptiFavoriteIcon=" + this.LJIILIIL + ", stickerScrollApplyTimeGap=" + this.LJIILJJIL + ", applyAnimalConfig=" + this.LJIILL + ", slideSlipBottomFlingScale=" + this.LJIILLIIL + ", slideSlipBottomFirstScrollDelay=" + this.LJIIZILJ + ", iconOptiConfig=" + this.LJIJ + ", scrollApplyEffectTriggerOpt=" + this.LJIJI + ", isPreDownloadEffectCover=" + this.LJIJJ + ", imageCallerContextBuilder=" + this.LJIJJLI + ", directScrollToNextMaxVelocity=" + this.LJIL + ", snapOptiType=" + this.LJJ + ", directScrollToNextMinVelocity=" + this.LJJI + ')';
    }

    public C2301131EvU(Pair pair, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, Function0 function08, Function0 function09, boolean z, boolean z2, boolean z3, int i, int i2, int i3, Function0 function010, Function0 function011, Function0 function012, Integer num, int i4, Integer num2, int i5) {
        int i6;
        float f;
        AFLambdaS348S0000000_50 enableVibrate = function09;
        boolean z4 = z2;
        AFLambdaS348S0000000_50 scrollFPSMonitor = function08;
        AFLambdaS323S0000000_25 scrollContinuousCount = function07;
        AFLambdaS317S0000000_19 scrollThreshold = function06;
        boolean z5 = z;
        AFLambdaS348S0000000_50 supportScrollApply = function05;
        AFLambdaS348S0000000_50 supportFirstItemDivider = function04;
        AFLambdaS348S0000000_50 autoUseLastScrollEffectAfterCancel = function03;
        AFLambdaS348S0000000_50 supportCancel = function02;
        AFLambdaS348S0000000_50 hideFavoriteAndMoreBtn = function0;
        Integer num3 = num2;
        int i7 = i4;
        Function0 function013 = function012;
        Integer num4 = num;
        AFLambdaS346S0000000_48 iconOptiConfig = function010;
        int i8 = i3;
        int i9 = i2;
        AFLambdaS348S0000000_50 scrollApplyEffectTriggerOpt = function011;
        int i10 = i;
        boolean z6 = z3;
        Pair pair2 = (i5 & 1) != 0 ? null : pair;
        hideFavoriteAndMoreBtn = (i5 & 2) != 0 ? AFLambdaS348S0000000_50.get$arr$(546) : hideFavoriteAndMoreBtn;
        supportCancel = (i5 & 4) != 0 ? AFLambdaS348S0000000_50.get$arr$(547) : supportCancel;
        autoUseLastScrollEffectAfterCancel = (i5 & 8) != 0 ? AFLambdaS348S0000000_50.get$arr$(548) : autoUseLastScrollEffectAfterCancel;
        supportFirstItemDivider = (i5 & 16) != 0 ? AFLambdaS348S0000000_50.get$arr$(549) : supportFirstItemDivider;
        supportScrollApply = (i5 & 32) != 0 ? AFLambdaS348S0000000_50.get$arr$(550) : supportScrollApply;
        scrollThreshold = (i5 & 64) != 0 ? AFLambdaS317S0000000_19.get$arr$(956) : scrollThreshold;
        scrollContinuousCount = (i5 & 128) != 0 ? AFLambdaS323S0000000_25.get$arr$(498) : scrollContinuousCount;
        scrollFPSMonitor = (i5 & 256) != 0 ? AFLambdaS348S0000000_50.get$arr$(551) : scrollFPSMonitor;
        enableVibrate = (i5 & 512) != 0 ? AFLambdaS348S0000000_50.get$arr$(552) : enableVibrate;
        if ((i5 & 1024) != 0) {
            i6 = 300;
        } else {
            i6 = 0;
        }
        z5 = (i5 & 2048) != 0 ? false : z5;
        z4 = (i5 & 4096) != 0 ? false : z4;
        z6 = (i5 & 8192) != 0 ? false : z6;
        i10 = (i5 & 16384) != 0 ? 0 : i10;
        i9 = (32768 & i5) != 0 ? 0 : i9;
        if ((65536 & i5) != 0) {
            f = 0.5f;
        } else {
            f = 0.0f;
        }
        i8 = (131072 & i5) != 0 ? LivePhotoEditExperiments.DEFAULT : i8;
        iconOptiConfig = (262144 & i5) != 0 ? AFLambdaS346S0000000_48.get$arr$(656) : iconOptiConfig;
        scrollApplyEffectTriggerOpt = (524288 & i5) != 0 ? AFLambdaS348S0000000_50.get$arr$(545) : scrollApplyEffectTriggerOpt;
        function013 = (2097152 & i5) != 0 ? null : function013;
        num4 = (4194304 & i5) != 0 ? null : num4;
        i7 = (8388608 & i5) != 0 ? 0 : i7;
        num3 = (i5 & ViewCompat.MEASURED_STATE_TOO_SMALL) != 0 ? null : num3;
        Intrinsics.checkNotNullParameter(hideFavoriteAndMoreBtn, "hideFavoriteAndMoreBtn");
        Intrinsics.checkNotNullParameter(supportCancel, "supportCancel");
        Intrinsics.checkNotNullParameter(autoUseLastScrollEffectAfterCancel, "autoUseLastScrollEffectAfterCancel");
        Intrinsics.checkNotNullParameter(supportFirstItemDivider, "supportFirstItemDivider");
        Intrinsics.checkNotNullParameter(supportScrollApply, "supportScrollApply");
        Intrinsics.checkNotNullParameter(scrollThreshold, "scrollThreshold");
        Intrinsics.checkNotNullParameter(scrollContinuousCount, "scrollContinuousCount");
        Intrinsics.checkNotNullParameter(scrollFPSMonitor, "scrollFPSMonitor");
        Intrinsics.checkNotNullParameter(enableVibrate, "enableVibrate");
        Intrinsics.checkNotNullParameter(iconOptiConfig, "iconOptiConfig");
        Intrinsics.checkNotNullParameter(scrollApplyEffectTriggerOpt, "scrollApplyEffectTriggerOpt");
        this.LIZ = pair2;
        this.LIZIZ = hideFavoriteAndMoreBtn;
        this.LIZJ = supportCancel;
        this.LIZLLL = autoUseLastScrollEffectAfterCancel;
        this.LJ = supportFirstItemDivider;
        this.LJFF = supportScrollApply;
        this.LJI = scrollThreshold;
        this.LJII = scrollContinuousCount;
        this.LJIIIIZZ = scrollFPSMonitor;
        this.LJIIIZ = enableVibrate;
        this.LJIIJ = i6;
        this.LJIIJJI = z5;
        this.LJIIL = z4;
        this.LJIILIIL = z6;
        this.LJIILJJIL = i10;
        this.LJIILL = i9;
        this.LJIILLIIL = f;
        this.LJIIZILJ = i8;
        this.LJIJ = iconOptiConfig;
        this.LJIJI = scrollApplyEffectTriggerOpt;
        this.LJIJJ = false;
        this.LJIJJLI = function013;
        this.LJIL = num4;
        this.LJJ = i7;
        this.LJJI = num3;
    }
}
