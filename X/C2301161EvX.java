package X;

import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EvX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301161EvX {
    public final Function0<Boolean> LIZ;
    public final Function0<Boolean> LIZIZ;
    public final Function0<Boolean> LIZJ;
    public final Function0<Integer> LIZLLL;
    public final Function0<Boolean> LJ;
    public final Function0<SlipEffect> LJFF;
    public final Function1<Integer, Unit> LJI;
    public final Function1<Effect, String> LJII;
    public final C2301151EvW LJIIIIZZ;
    public final C2301171EvY LJIIIZ;
    public final Function0<Integer> LJIIJ;
    public final Function0<Integer> LJIIJJI;
    public final Function0<String> LJIIL;
    public final C2301031EvK LJIILIIL;
    public final Function0<Boolean> LJIILJJIL;
    public final AnonymousClass1012 LJIILL;

    public C2301161EvX() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2301161EvX)) {
            return false;
        }
        C2301161EvX c2301161EvX = (C2301161EvX) obj;
        return Intrinsics.areEqual(this.LIZ, c2301161EvX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2301161EvX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2301161EvX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2301161EvX.LIZLLL) && Intrinsics.areEqual(this.LJ, c2301161EvX.LJ) && Intrinsics.areEqual(this.LJFF, c2301161EvX.LJFF) && Intrinsics.areEqual(this.LJI, c2301161EvX.LJI) && Intrinsics.areEqual(this.LJII, c2301161EvX.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2301161EvX.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2301161EvX.LJIIIZ) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.LJIIJ, c2301161EvX.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2301161EvX.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c2301161EvX.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c2301161EvX.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c2301161EvX.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c2301161EvX.LJIILL);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        Function1<Integer, Unit> function1 = this.LJI;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1<Effect, String> function12 = this.LJII;
        int iHashCode3 = (iHashCode2 + (function12 == null ? 0 : function12.hashCode())) * 31;
        C2301151EvW c2301151EvW = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (c2301151EvW == null ? 0 : c2301151EvW.hashCode())) * 31;
        C2301171EvY c2301171EvY = this.LJIIIZ;
        int iHashCode5 = (((((((iHashCode4 + (c2301171EvY == null ? 0 : c2301171EvY.hashCode())) * 31 * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31;
        C2301031EvK c2301031EvK = this.LJIILIIL;
        int iHashCode6 = (((iHashCode5 + (c2301031EvK == null ? 0 : c2301031EvK.hashCode())) * 31) + this.LJIILJJIL.hashCode()) * 31;
        AnonymousClass1012 anonymousClass1012 = this.LJIILL;
        return iHashCode6 + (anonymousClass1012 != null ? anonymousClass1012.hashCode() : 0);
    }

    public final String toString() {
        return "EditConfig(backgroundTransparent=" + this.LIZ + ", hideFakeShadow=" + this.LIZIZ + ", showCenterCancelView=" + this.LIZJ + ", expandMoreIndex=" + this.LIZLLL + ", enableGenericEffectPanel=" + this.LJ + ", insertPanelEffect=" + this.LJFF + ", dataReadyCallBack=" + this.LJI + ", debugName=" + this.LJII + ", genericTemplateConfig=" + this.LJIIIIZZ + ", aigcConfig=" + this.LJIIIZ + ", noteConfig=null, showMoreBtn=" + this.LJIIJ + ", slideSlipShowMoreIndex=" + this.LJIIJJI + ", currentChooseEffectId=" + this.LJIIL + ", oneClickFilmConfig=" + this.LJIILIIL + ", centerTitleViewSupportAnimation=" + this.LJIILJJIL + ", nativeTextConfig=" + this.LJIILL + ')';
    }

    public C2301161EvX(Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function1 function1, C2301151EvW c2301151EvW, C2301171EvY c2301171EvY, Function0 function07, Function0 function08, Function0 function09, C2301031EvK c2301031EvK, Function0 function010, AnonymousClass1012 anonymousClass1012, int i) {
        AFLambdaS348S0000000_50 hideFakeShadow = function02;
        AFLambdaS348S0000000_50 backgroundTransparent = function0;
        AFLambdaS323S0000000_25 expandMoreIndex = function04;
        AFLambdaS348S0000000_50 showCenterCancelView = function03;
        AFLambdaS348S0000000_50 insertPanelEffect = function06;
        AFLambdaS348S0000000_50 enableGenericEffectPanel = function05;
        C2301151EvW c2301151EvW2 = c2301151EvW;
        Function1 function12 = function1;
        AFLambdaS323S0000000_25 showMoreBtn = function07;
        C2301171EvY c2301171EvY2 = c2301171EvY;
        AFLambdaS348S0000000_50 currentChooseEffectId = function09;
        AFLambdaS323S0000000_25 slideSlipShowMoreIndex = function08;
        AFLambdaS348S0000000_50 centerTitleViewSupportAnimation = function010;
        C2301031EvK c2301031EvK2 = c2301031EvK;
        AnonymousClass1012 anonymousClass10122 = anonymousClass1012;
        backgroundTransparent = (i & 1) != 0 ? AFLambdaS348S0000000_50.get$arr$(527) : backgroundTransparent;
        hideFakeShadow = (i & 2) != 0 ? AFLambdaS348S0000000_50.get$arr$(528) : hideFakeShadow;
        showCenterCancelView = (i & 4) != 0 ? AFLambdaS348S0000000_50.get$arr$(529) : showCenterCancelView;
        expandMoreIndex = (i & 8) != 0 ? AFLambdaS323S0000000_25.get$arr$(493) : expandMoreIndex;
        enableGenericEffectPanel = (i & 16) != 0 ? AFLambdaS348S0000000_50.get$arr$(530) : enableGenericEffectPanel;
        insertPanelEffect = (i & 32) != 0 ? AFLambdaS348S0000000_50.get$arr$(531) : insertPanelEffect;
        function12 = (i & 64) != 0 ? null : function12;
        c2301151EvW2 = (i & 256) != 0 ? null : c2301151EvW2;
        c2301171EvY2 = (i & 512) != 0 ? null : c2301171EvY2;
        showMoreBtn = (i & 2048) != 0 ? AFLambdaS323S0000000_25.get$arr$(494) : showMoreBtn;
        slideSlipShowMoreIndex = (i & 4096) != 0 ? AFLambdaS323S0000000_25.get$arr$(495) : slideSlipShowMoreIndex;
        currentChooseEffectId = (i & 8192) != 0 ? AFLambdaS348S0000000_50.get$arr$(532) : currentChooseEffectId;
        c2301031EvK2 = (i & 16384) != 0 ? null : c2301031EvK2;
        centerTitleViewSupportAnimation = (32768 & i) != 0 ? AFLambdaS348S0000000_50.get$arr$(526) : centerTitleViewSupportAnimation;
        anonymousClass10122 = (i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0 ? null : anonymousClass10122;
        Intrinsics.checkNotNullParameter(backgroundTransparent, "backgroundTransparent");
        Intrinsics.checkNotNullParameter(hideFakeShadow, "hideFakeShadow");
        Intrinsics.checkNotNullParameter(showCenterCancelView, "showCenterCancelView");
        Intrinsics.checkNotNullParameter(expandMoreIndex, "expandMoreIndex");
        Intrinsics.checkNotNullParameter(enableGenericEffectPanel, "enableGenericEffectPanel");
        Intrinsics.checkNotNullParameter(insertPanelEffect, "insertPanelEffect");
        Intrinsics.checkNotNullParameter(showMoreBtn, "showMoreBtn");
        Intrinsics.checkNotNullParameter(slideSlipShowMoreIndex, "slideSlipShowMoreIndex");
        Intrinsics.checkNotNullParameter(currentChooseEffectId, "currentChooseEffectId");
        Intrinsics.checkNotNullParameter(centerTitleViewSupportAnimation, "centerTitleViewSupportAnimation");
        this.LIZ = backgroundTransparent;
        this.LIZIZ = hideFakeShadow;
        this.LIZJ = showCenterCancelView;
        this.LIZLLL = expandMoreIndex;
        this.LJ = enableGenericEffectPanel;
        this.LJFF = insertPanelEffect;
        this.LJI = function12;
        this.LJII = null;
        this.LJIIIIZZ = c2301151EvW2;
        this.LJIIIZ = c2301171EvY2;
        this.LJIIJ = showMoreBtn;
        this.LJIIJJI = slideSlipShowMoreIndex;
        this.LJIIL = currentChooseEffectId;
        this.LJIILIIL = c2301031EvK2;
        this.LJIILJJIL = centerTitleViewSupportAnimation;
        this.LJIILL = anonymousClass10122;
    }
}
