package X;

import X.C323880Cg3;
import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.widget.ECLottieAnimationView;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO;
import com.bytedance.android.shopping.anchorv4.bottom.CartNumberComponent;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.TagsScrollBoxComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0CiO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C325330CiO extends FrameLayout implements IECLiveHybridCallback {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public BottomButtonVO f;
    public final Lazy g;
    public final Lazy h;
    public IECLiveHybridComponent i;
    public AnchorV4VM j;
    public C323860Cg1 k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1465m;
    public ECLottieAnimationView n;
    public View o;

    public final View getCartIcon() {
        return this.o;
    }

    public final C323860Cg1 getFirstButtonElementView() {
        return this.k;
    }

    private final C323880Cg3 getBottomTipComponent() {
        return (C323880Cg3) this.h.getValue();
    }

    private final CartNumberComponent getCartNumberComponent() {
        return (CartNumberComponent) this.g.getValue();
    }

    private final TagsScrollBoxComponentView getLeftGroupItems() {
        return (TagsScrollBoxComponentView) this.a.getValue();
    }

    private final LinearLayout getNormalButtons() {
        return (LinearLayout) this.d.getValue();
    }

    private final LinearLayout getRightGroupButtons() {
        return (LinearLayout) this.b.getValue();
    }

    private final LinearLayout getScaleContent() {
        return (LinearLayout) this.c.getValue();
    }

    private final FrameLayout getSuperMarketButtons() {
        return (FrameLayout) this.e.getValue();
    }

    public final void LIZJ() {
        getCartNumberComponent().getClass();
        IECLiveHybridComponent iECLiveHybridComponent = this.i;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.release();
        }
    }

    public final int getLynxLocationY() {
        IECLiveHybridComponent iECLiveHybridComponent;
        View implView;
        IECLiveHybridComponent iECLiveHybridComponent2 = this.i;
        if ((iECLiveHybridComponent2 != null && (implView = iECLiveHybridComponent2.getHybridView()) != null) || ((iECLiveHybridComponent = this.i) != null && (implView = iECLiveHybridComponent.getImplView()) != null)) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(implView, iArr);
            return iArr[1];
        }
        return 0;
    }

    public final View getSuperMarketLynxView() {
        View hybridView;
        IECLiveHybridComponent iECLiveHybridComponent = this.i;
        if (iECLiveHybridComponent == null || (hybridView = iECLiveHybridComponent.getHybridView()) == null) {
            IECLiveHybridComponent iECLiveHybridComponent2 = this.i;
            if (iECLiveHybridComponent2 != null) {
                return iECLiveHybridComponent2.getImplView();
            }
            return null;
        }
        return hybridView;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onFirstScreen(View view) {
        IECLiveHybridCallback.DefaultImpls.onFirstScreen(this, view);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onLoadSuccess(View view) {
        IECLiveHybridCallback.DefaultImpls.onLoadSuccess(this, view);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onRuntimeReady(View view) {
        IECLiveHybridCallback.DefaultImpls.onRuntimeReady(this, view);
    }

    public final void setFirstButtonElementView(C323860Cg1 c323860Cg1) {
        this.k = c323860Cg1;
    }

    public final void LJI(int i) {
        getCartNumberComponent().LIZIZ(i);
    }

    private final void setEnlargedConfig(LinearLayout linearLayout) {
        float screenWidth = ScreenUtils.getScreenWidth(linearLayout.getContext()) / DimensUtilKt.getDpFloat(375);
        linearLayout.setPivotX(0.0f);
        linearLayout.setPivotY(0.0f);
        linearLayout.setScaleX(screenWidth);
        linearLayout.setScaleY(screenWidth);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.bot.bot6", "com_bytedance_android_shopping_anchorv4_bottom_BottomButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTipsVisible(Boolean bool) {
        C323880Cg3 bottomTipComponent = getBottomTipComponent();
        bottomTipComponent.getClass();
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            bottomTipComponent.a.setVisibility(0);
        } else {
            if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                return;
            }
            bottomTipComponent.a.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C325330CiO(final Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new Function0<TagsScrollBoxComponentView>() { // from class: com.bytedance.android.shopping.anchorv4.bottom.BottomButtonView$leftGroupItems$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TagsScrollBoxComponentView invoke() {
                return (TagsScrollBoxComponentView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.arq);
            }
        });
        this.b = LazyKt__LazyJVMKt.lazy(new Function0<LinearLayout>() { // from class: com.bytedance.android.shopping.anchorv4.bottom.BottomButtonView$rightGroupButtons$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LinearLayout invoke() {
                return (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.arw);
            }
        });
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 218));
        this.d = LazyKt__LazyJVMKt.lazy(new Function0<LinearLayout>() { // from class: com.bytedance.android.shopping.anchorv4.bottom.BottomButtonView$normalButtons$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LinearLayout invoke() {
                return (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.auc);
            }
        });
        this.e = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.bytedance.android.shopping.anchorv4.bottom.BottomButtonView$superMarketButtons$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FrameLayout invoke() {
                return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.zi__res_0x7f0aa68d);
            }
        });
        this.g = LazyKt__LazyJVMKt.lazy(new Function0<CartNumberComponent>() { // from class: com.bytedance.android.shopping.anchorv4.bottom.BottomButtonView$cartNumberComponent$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ CartNumberComponent invoke() {
                return new CartNumberComponent(context);
            }
        });
        this.h = LazyKt__LazyJVMKt.lazy(new Function0<C323880Cg3>() { // from class: com.bytedance.android.shopping.anchorv4.bottom.BottomButtonView$bottomTipComponent$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C323880Cg3 invoke() {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.atz);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                return new C323880Cg3((LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        });
        this.l = ScreenUtils.getScreenWidth(context);
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0cc0, this, true);
        setBackgroundColor(-1);
    }

    public final void LJFF(boolean z) {
        if (!ECSettingKeys.getENABLE_SEND_VISIBILITY_TO_BOTTOM_LYNX()) {
            return;
        }
        IECLiveHybridComponent iECLiveHybridComponent = this.i;
        if (iECLiveHybridComponent != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                Result.m1866constructorimpl(jSONObject.put("visible", z));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.bot.bot6", "senvis1e", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            iECLiveHybridComponent.sendJsEvent("pageVisibilityChange", jSONObject);
        }
        if (!z && ECSettingKeys.getENABLE_SEND_VISIBILITY_TO_ALL_BOTTOM_LYNX()) {
            try {
                ECLiveHybridUtil.enqueueEvent("androidInstantProductDetailHide", new JSONObject());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.bot.bot6", "senvis1e", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onInnerFallback(int i, String str) {
        IECLiveHybridCallback.DefaultImpls.onInnerFallback(this, i, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onLoadFailed(View view, String str) {
        IECLiveHybridCallback.DefaultImpls.onLoadFailed(this, view, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onPageFinished(View view, String str) {
        IECLiveHybridCallback.DefaultImpls.onPageFinished(this, view, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onPageStart(View view, String str) {
        IECLiveHybridCallback.DefaultImpls.onPageStart(this, view, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final boolean onFallback(int i, String str) {
        return IECLiveHybridCallback.DefaultImpls.onFallback(this, i, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onTemplateLoaded(View view, boolean z) {
        IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z);
    }

    public final void LJ(int i, final Function0<Unit> showToast) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(showToast, "showToast");
        ECLottieAnimationView eCLottieAnimationView = this.n;
        if (eCLottieAnimationView != null) {
            eCLottieAnimationView.setVisibility(0);
        }
        ECLottieAnimationView eCLottieAnimationView2 = this.n;
        if (eCLottieAnimationView2 != null) {
            eCLottieAnimationView2.playAnimation();
        }
        CartNumberComponent cartNumberComponent = getCartNumberComponent();
        cartNumberComponent.getClass();
        if (i > 0) {
            cartNumberComponent.LIZIZ(i);
            cartNumberComponent.LIZ().setVisibility(0);
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(cartNumberComponent.LIZ, R.anim.__res_0x7f010027);
            animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0CiS
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    showToast.invoke();
                }
            });
            cartNumberComponent.LIZ().startAnimation(animationLoadAnimation);
            return;
        }
        cartNumberComponent.LIZ().setVisibility(4);
    }

    public final void LIZLLL(TextWithOneIconElement textWithOneIconElement, TextWithOneIconElementView textWithOneIconElementView) {
        int iValueOf;
        int iValueOf2;
        ImageModel icon;
        ECUrlModel remote;
        ImageModel icon2;
        ECUrlModel remote2;
        ECLottieAnimationView eCLottieAnimationView = new ECLottieAnimationView(textWithOneIconElementView.getContext());
        this.n = eCLottieAnimationView;
        eCLottieAnimationView.setVisibility(4);
        if (C335350CyY.LIZJ == 1) {
            eCLottieAnimationView.setAnimation("ec_commerce_cart_lottie_opt.json");
        } else {
            eCLottieAnimationView.setAnimation("ec_commerce_cart_lottie.json");
        }
        eCLottieAnimationView.setImageAssetsFolder("images");
        eCLottieAnimationView.setBackgroundColor(-1);
        eCLottieAnimationView.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0CiQ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ECLottieAnimationView eCLottieAnimationView2 = this.a.n;
                if (eCLottieAnimationView2 != null) {
                    eCLottieAnimationView2.setVisibility(4);
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (textWithOneIconElement != null && (icon2 = textWithOneIconElement.getIcon()) != null && (remote2 = icon2.getRemote()) != null) {
            iValueOf = Integer.valueOf(remote2.getWidth());
        } else {
            iValueOf = 22;
        }
        layoutParams.width = C357840Dtj.LIZIZ(iValueOf);
        if (textWithOneIconElement != null && (icon = textWithOneIconElement.getIcon()) != null && (remote = icon.getRemote()) != null) {
            iValueOf2 = Integer.valueOf(remote.getHeight());
        } else {
            iValueOf2 = 22;
        }
        layoutParams.height = C357840Dtj.LIZIZ(iValueOf2);
        layoutParams.gravity = 1;
        C0DU9.LIZ(eCLottieAnimationView);
        textWithOneIconElementView.addView(eCLottieAnimationView, layoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x029c  */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v59, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [com.bytedance.android.shopping.anchorv4.dto.base.Radius] */
    /* JADX WARN: Type inference failed for: r14v2, types: [com.bytedance.android.shopping.anchorv4.dto.base.Radius] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO r18, com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r19) {
        /*
            Method dump skipped, instructions count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C325330CiO.LIZ(com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO, com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02d8  */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r19v0, types: [X.0CiO, android.view.View, com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback] */
    /* JADX WARN: Type inference failed for: r1v71, types: [android.view.View, com.bytedance.android.shopping.anchorv4.voavhs.base.elements.LynxCardView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r21v0, types: [com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r6v9, types: [android.view.View, com.bytedance.android.shopping.anchorv4.bottom.widget.CenteredTextWithOneIconElementView, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO r20, com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r21) {
        /*
            Method dump skipped, instructions count: 1039
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C325330CiO.LIZIZ(com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO, com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM):void");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onReceivedError(View view, String str, String str2) {
        IECLiveHybridCallback.DefaultImpls.onReceivedError(this, view, str, str2);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onTemplateLoaded(View view, boolean z, String str) {
        IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final boolean enableInvoke(String str, JSONObject jSONObject, String str2) {
        return IECLiveHybridCallback.DefaultImpls.enableInvoke(this, str, jSONObject, str2);
    }
}
