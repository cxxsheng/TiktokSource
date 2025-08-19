package X;

import Y.AObjectS164S0100000_26;
import android.os.Build;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.voice.module.ResBottomUiModule;
import com.ss.android.ugc.aweme.search.voice.panel.PopupHalfPanel$interactionTouchListener$1;
import com.ss.android.ugc.aweme.search.voice.view.VosStateBgView;
import com.ss.android.ugc.aweme.search.voice.view.VosStateLottieView;
import com.ss.android.ugc.aweme.search.voice.view.VosTextView;
import com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0gWs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1173310gWs implements InterfaceC1172940gWH {
    public final AbstractC1172890gWC LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final VosTextView LJFF;
    public final View LJI;
    public final VosStateLottieView LJII;
    public final VosStateBgView LJIIIIZZ;
    public final ConstraintLayout LJIIIZ;
    public final Lazy LJIIJ;
    public final PopupHalfPanel$interactionTouchListener$1 LJIIJJI;
    public final C1173330gWu LJIIL;

    public final VosViewModel LIZLLL() {
        return this.LIZ.LJIIJJI();
    }

    @Override // X.InterfaceC1172940gWH
    public final void LIZ() {
        this.LJIIIIZZ.getActionFadeOutUpAnim().start();
    }

    @Override // X.InterfaceC1172940gWH
    public final View LIZIZ() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @Override // X.InterfaceC1172940gWH
    public final void LIZJ() {
        PopupHalfPanel$interactionTouchListener$1 popupHalfPanel$interactionTouchListener$1 = this.LJIIJJI;
        boolean z = this.LIZ.LJIIJJI;
        popupHalfPanel$interactionTouchListener$1.d = z;
        popupHalfPanel$interactionTouchListener$1.e = z;
        LIZIZ().setVisibility(0);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.LJIIJ.getValue();
        if (lottieAnimationView != null) {
            lottieAnimationView.playAnimation();
        }
    }

    @Override // X.InterfaceC1172940gWH
    public final void closePanel() {
        LIZIZ().setVisibility(4);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.LJIIJ.getValue();
        if (lottieAnimationView != null) {
            lottieAnimationView.pauseAnimation();
        }
    }

    public C1173310gWs(ResBottomUiModule uiModule) {
        Intrinsics.checkNotNullParameter(uiModule, "uiModule");
        this.LIZ = uiModule;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1108));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1107));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.s2g);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.l4x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.xe8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        VosTextView vosTextView = (VosTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJFF = vosTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.yzv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.p9m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        VosStateLottieView vosStateLottieView = (VosStateLottieView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.LJII = vosStateLottieView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.p9n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJIIIIZZ = (VosStateBgView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.l30);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.LJIIIZ = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1106));
        this.LJIIJJI = new PopupHalfPanel$interactionTouchListener$1(this);
        this.LJIIL = new C1173330gWu(this);
        InterfaceC1173660gXR interfaceC1173660gXR = new InterfaceC1173660gXR() { // from class: X.0gX0
            @Override // X.InterfaceC1173660gXR
            public final void LIZIZ(String asset) {
                Intrinsics.checkNotNullParameter(asset, "asset");
            }

            @Override // X.InterfaceC1173660gXR
            public final void LIZJ(String asset) {
                Intrinsics.checkNotNullParameter(asset, "asset");
            }

            @Override // X.InterfaceC1173660gXR
            public final void LIZLLL(String asset) {
                Intrinsics.checkNotNullParameter(asset, "asset");
            }

            @Override // X.InterfaceC1173660gXR
            public final void LIZ(String asset) {
                Intrinsics.checkNotNullParameter(asset, "asset");
                if (!Intrinsics.areEqual(asset, this.LIZ.LJII.getPauseLottie().getFirst()) && !Intrinsics.areEqual(asset, this.LIZ.LJII.getFailLottie().getFirst())) {
                    if (this.LIZ.LJIIIIZZ.getActionFadeInAnim().isStarted()) {
                        this.LIZ.LJIIIIZZ.getActionFadeInAnim().end();
                    }
                    this.LIZ.LJIIIIZZ.setVisibility(4);
                } else {
                    if (this.LIZ.LJIIIIZZ.getActionFadeOutUpAnim().isStarted()) {
                        this.LIZ.LJIIIIZZ.getActionFadeOutUpAnim().end();
                    }
                    this.LIZ.LJIIIIZZ.setVisibility(0);
                    this.LIZ.LJIIIIZZ.getActionFadeInAnim().start();
                }
            }
        };
        C1172920gWF.LIZIZ(LIZLLL().v, uiModule.LIZ.a.LIZIZ, new AObjectS164S0100000_26(this, 209));
        C1172920gWF.LIZIZ(LIZLLL().w, uiModule.LIZ.a.LIZIZ, new AObjectS164S0100000_26(this, 208));
        LIZLLL().y.observe(uiModule.LIZ.a.LIZIZ, new C511120JuN(new ALambdaS910S0100000_26(this, 667)));
        uiModule.LJIIIZ().getViewTreeObserver().addOnWindowFocusChangeListener(uiModule.LJIILLIIL);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setOutlineProvider(new C869560Xx9(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClipToOutline(true);
        if (Build.VERSION.SDK_INT >= 28) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setOutlineSpotShadowColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000"));
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setElevation(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ViewOnClickListenerC1231504l4(500L, new ALambdaS857S0100000_26(this, 1104)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ViewOnClickListenerC1231504l4(500L, new ALambdaS857S0100000_26(this, 1105)));
        float f = 48;
        float f2 = 44;
        ViewExtensionFunctionsKt.setMargin(vosTextView.b, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        ViewExtensionFunctionsKt.setMargin(vosTextView.d, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        vosTextView.setResultVerticalGravity(17);
        vosStateLottieView.getClass();
        vosStateLottieView.e.add(interfaceC1173660gXR);
    }

    @Override // X.InterfaceC1172940gWH
    public final boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            this.LJIIL.f = event.getX();
            this.LJIIL.g = event.getY();
        }
        if (this.LJIIJJI.onTouch(v, event) || this.LJIIL.onTouch(v, event)) {
            return true;
        }
        return false;
    }
}
