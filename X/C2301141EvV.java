package X;

import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.EffectPreloadConfigModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EvV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301141EvV {
    public final Function0<Integer> LIZ;
    public final Function0<Boolean> LIZIZ;
    public final Function0<Boolean> LIZJ;
    public final Function0<Integer> LIZLLL;
    public final Function0<Integer> LJ;
    public final Function0<Integer> LJFF;
    public final Function0<String> LJI;
    public final Function0<Pair<String, String>> LJII;
    public final Function0<Pair<String, String>> LJIIIIZZ;
    public final Function0<Boolean> LJIIIZ;
    public final Function0<Boolean> LJIIJ;
    public final boolean LJIIJJI;
    public final Function1<Effect, Unit> LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public final boolean LJIILL;
    public final EffectPreloadConfigModel LJIILLIIL;

    public C2301141EvV() {
        this(null, null, null, null, null, null, null, null, null, null, null, false, null, 0, 0, false, null, 131071);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2301141EvV)) {
            return false;
        }
        C2301141EvV c2301141EvV = (C2301141EvV) obj;
        return Intrinsics.areEqual(this.LIZ, c2301141EvV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2301141EvV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2301141EvV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2301141EvV.LIZLLL) && Intrinsics.areEqual(this.LJ, c2301141EvV.LJ) && Intrinsics.areEqual(this.LJFF, c2301141EvV.LJFF) && Intrinsics.areEqual(this.LJI, c2301141EvV.LJI) && Intrinsics.areEqual(this.LJII, c2301141EvV.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2301141EvV.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2301141EvV.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2301141EvV.LJIIJ) && this.LJIIJJI == c2301141EvV.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c2301141EvV.LJIIL) && this.LJIILIIL == c2301141EvV.LJIILIIL && this.LJIILJJIL == c2301141EvV.LJIILJJIL && this.LJIILL == c2301141EvV.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, c2301141EvV.LJIILLIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + this.LJIIL.hashCode()) * 31) + this.LJIILIIL) * 31) + this.LJIILJJIL) * 31) + (this.LJIILL ? 1231 : 1237)) * 31;
        EffectPreloadConfigModel effectPreloadConfigModel = this.LJIILLIIL;
        return iHashCode + (effectPreloadConfigModel == null ? 0 : effectPreloadConfigModel.hashCode());
    }

    public final String toString() {
        return "DataConfig(categoryCount=" + this.LIZ + ", hideRecentUsedEffects=" + this.LIZIZ + ", hotSupportPage=" + this.LIZJ + ", hotFirstFetchCount=" + this.LIZLLL + ", hotNextFetchCount=" + this.LJ + ", hotFetchNextPageCount=" + this.LJFF + ", downgradeTabConfig=" + this.LJI + ", singleLeftDataTabConfig=" + this.LJII + ", singleRightDataTabConfig=" + this.LJIIIIZZ + ", hideRecommendForPhotoEffects=" + this.LJIIIZ + ", hiddenFavoriteEffect=" + this.LJIIJ + ", enableEffectExistCache=" + this.LJIIJJI + ", preCheckARTextStickerCanHandle=" + this.LJIIL + ", slideSlipBottomPreloadSizeLeft=" + this.LJIILIIL + ", slideSlipBottomPreloadSizeRight=" + this.LJIILJJIL + ", enableCoverUseCustomCache=" + this.LJIILL + ", effectPreloadConfigModel=" + this.LJIILLIIL + ')';
    }

    public C2301141EvV(Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, Function0 function08, Function0 function09, Function0 function010, Function0 function011, boolean z, Function1 function1, int i, int i2, boolean z2, EffectPreloadConfigModel effectPreloadConfigModel, int i3) {
        AFLambdaS348S0000000_50 hideRecentUsedEffects = function02;
        AFLambdaS323S0000000_25 categoryCount = function0;
        AFLambdaS323S0000000_25 hotFetchNextPageCount = function06;
        AFLambdaS323S0000000_25 hotNextFetchCount = function05;
        AFLambdaS323S0000000_25 hotFirstFetchCount = function04;
        AFLambdaS348S0000000_50 hotSupportPage = function03;
        AFLambdaS348S0000000_50 hideRecommendForPhotoEffects = function010;
        AFLambdaS321S0000000_23 singleRightDataTabConfig = function09;
        AFLambdaS348S0000000_50 singleLeftDataTabConfig = function08;
        AFLambdaS348S0000000_50 downgradeTabConfig = function07;
        int i4 = i;
        AFLambdaS410S0000000_50 preCheckARTextStickerCanHandle = function1;
        boolean z3 = z;
        AFLambdaS348S0000000_50 hiddenFavoriteEffect = function011;
        EffectPreloadConfigModel effectPreloadConfigModel2 = effectPreloadConfigModel;
        boolean z4 = z2;
        int i5 = i2;
        categoryCount = (i3 & 1) != 0 ? AFLambdaS323S0000000_25.get$arr$(489) : categoryCount;
        hideRecentUsedEffects = (i3 & 2) != 0 ? AFLambdaS348S0000000_50.get$arr$(522) : hideRecentUsedEffects;
        hotSupportPage = (i3 & 4) != 0 ? AFLambdaS348S0000000_50.get$arr$(523) : hotSupportPage;
        hotFirstFetchCount = (i3 & 8) != 0 ? AFLambdaS323S0000000_25.get$arr$(490) : hotFirstFetchCount;
        hotNextFetchCount = (i3 & 16) != 0 ? AFLambdaS323S0000000_25.get$arr$(491) : hotNextFetchCount;
        hotFetchNextPageCount = (i3 & 32) != 0 ? AFLambdaS323S0000000_25.get$arr$(492) : hotFetchNextPageCount;
        downgradeTabConfig = (i3 & 64) != 0 ? AFLambdaS348S0000000_50.get$arr$(524) : downgradeTabConfig;
        singleLeftDataTabConfig = (i3 & 128) != 0 ? AFLambdaS348S0000000_50.get$arr$(525) : singleLeftDataTabConfig;
        singleRightDataTabConfig = (i3 & 256) != 0 ? AFLambdaS321S0000000_23.get$arr$(856) : singleRightDataTabConfig;
        hideRecommendForPhotoEffects = (i3 & 512) != 0 ? AFLambdaS348S0000000_50.get$arr$(520) : hideRecommendForPhotoEffects;
        hiddenFavoriteEffect = (i3 & 1024) != 0 ? AFLambdaS348S0000000_50.get$arr$(521) : hiddenFavoriteEffect;
        z3 = (i3 & 2048) != 0 ? false : z3;
        preCheckARTextStickerCanHandle = (i3 & 4096) != 0 ? AFLambdaS410S0000000_50.get$arr$(87) : preCheckARTextStickerCanHandle;
        i4 = (i3 & 8192) != 0 ? 2 : i4;
        i5 = (i3 & 16384) != 0 ? 2 : i5;
        z4 = (32768 & i3) != 0 ? false : z4;
        effectPreloadConfigModel2 = (i3 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0 ? null : effectPreloadConfigModel2;
        Intrinsics.checkNotNullParameter(categoryCount, "categoryCount");
        Intrinsics.checkNotNullParameter(hideRecentUsedEffects, "hideRecentUsedEffects");
        Intrinsics.checkNotNullParameter(hotSupportPage, "hotSupportPage");
        Intrinsics.checkNotNullParameter(hotFirstFetchCount, "hotFirstFetchCount");
        Intrinsics.checkNotNullParameter(hotNextFetchCount, "hotNextFetchCount");
        Intrinsics.checkNotNullParameter(hotFetchNextPageCount, "hotFetchNextPageCount");
        Intrinsics.checkNotNullParameter(downgradeTabConfig, "downgradeTabConfig");
        Intrinsics.checkNotNullParameter(singleLeftDataTabConfig, "singleLeftDataTabConfig");
        Intrinsics.checkNotNullParameter(singleRightDataTabConfig, "singleRightDataTabConfig");
        Intrinsics.checkNotNullParameter(hideRecommendForPhotoEffects, "hideRecommendForPhotoEffects");
        Intrinsics.checkNotNullParameter(hiddenFavoriteEffect, "hiddenFavoriteEffect");
        Intrinsics.checkNotNullParameter(preCheckARTextStickerCanHandle, "preCheckARTextStickerCanHandle");
        this.LIZ = categoryCount;
        this.LIZIZ = hideRecentUsedEffects;
        this.LIZJ = hotSupportPage;
        this.LIZLLL = hotFirstFetchCount;
        this.LJ = hotNextFetchCount;
        this.LJFF = hotFetchNextPageCount;
        this.LJI = downgradeTabConfig;
        this.LJII = singleLeftDataTabConfig;
        this.LJIIIIZZ = singleRightDataTabConfig;
        this.LJIIIZ = hideRecommendForPhotoEffects;
        this.LJIIJ = hiddenFavoriteEffect;
        this.LJIIJJI = z3;
        this.LJIIL = preCheckARTextStickerCanHandle;
        this.LJIILIIL = i4;
        this.LJIILJJIL = i5;
        this.LJIILL = z4;
        this.LJIILLIIL = effectPreloadConfigModel2;
    }
}
