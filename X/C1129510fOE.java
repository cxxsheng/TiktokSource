package X;

import Y.ACListenerS54S0100000_17;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import com.ss.android.ugc.pendant_base.view.base.SimpleRoundProgress;
import defpackage.v2;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fOE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1129510fOE extends C1126500fJN implements InterfaceC1133570fUm, InterfaceC1132550fT8 {
    public final C1126410fJE a;
    public final FrameLayout b;
    public ViewGroup c;
    public ViewGroup d;
    public ViewGroup e;
    public View f;
    public View g;
    public RemoteImageView h;
    public LottieAnimationView i;
    public LottieAnimationView j;
    public DuxTextView k;
    public SimpleRoundProgress l;

    /* renamed from: m, reason: collision with root package name */
    public C1130160fPH f2941m;
    public C1133890fVI n;
    public C1129560fOJ o;
    public int p;

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d2797;
    }

    @Override // X.C1126500fJN, X.InterfaceC1126510fJO
    public ViewGroup getView() {
        return this;
    }

    @Override // X.InterfaceC1133400fUV
    public final void hide() {
    }

    @Override // X.InterfaceC1132550fT8
    public void setProgressColor(String str) {
    }

    public void setStayOnRightFlag(boolean z) {
    }

    @Override // X.InterfaceC1133400fUV
    public final void show() {
    }

    @Override // X.C1126500fJN, X.InterfaceC1126510fJO
    public /* bridge */ /* synthetic */ View getView() {
        getView();
        return this;
    }

    private final View getBackgroundView() {
        if (this.f == null) {
            this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.apg);
        }
        return this.f;
    }

    private final View getRedPacketContainerView() {
        if (this.g == null) {
            this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vr9);
        }
        return this.g;
    }

    @Override // X.InterfaceC1133570fUm
    public final void LJJIJIIJIL() {
        View redPacketContainerView = getRedPacketContainerView();
        if (redPacketContainerView != null) {
            redPacketContainerView.setVisibility(0);
        }
    }

    @Override // X.InterfaceC1133570fUm
    public final void LJJLIIIJILLIZJL() {
        SimpleRoundProgress progressView = getProgressView();
        if (progressView != null) {
            progressView.setVisibility(0);
        }
    }

    @Override // X.InterfaceC1133570fUm
    public final void LJJLL() {
        SimpleRoundProgress progressView = getProgressView();
        if (progressView != null) {
            progressView.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1133570fUm
    public final void LJLJJLL() {
        View redPacketContainerView = getRedPacketContainerView();
        if (redPacketContainerView != null) {
            redPacketContainerView.setVisibility(8);
        }
    }

    private final DuxTextView getAwardTextView() {
        if (this.k == null) {
            this.k = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bg6);
        }
        return this.k;
    }

    private final ViewGroup getCapsuleContainerView() {
        if (this.e == null) {
            this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k2e);
        }
        return this.e;
    }

    private final ViewGroup getCenterContainerView() {
        if (this.d == null) {
            this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s90);
        }
        return this.d;
    }

    private final C1130160fPH getDefaultOpenRewardAnimation() {
        if (this.f2941m == null) {
            this.f2941m = new C1130160fPH(getOpenRedPacketLottieView(), "home_feed_packet_open_new_UI_new_lottie.json", "new_open_red_packet_images");
        }
        return this.f2941m;
    }

    private final ViewGroup getExtendContainerView() {
        if (this.c == null) {
            this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k1__res_0x7f0a4adc);
        }
        return this.c;
    }

    private final LottieAnimationView getOpenRedPacketLottieView() {
        if (this.i == null) {
            this.i = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sk__res_0x7f0a7ac3);
        }
        return this.i;
    }

    private final LottieAnimationView getOpenRedPacketTemplateLottieView() {
        if (this.j == null) {
            this.j = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sk_);
        }
        return this.j;
    }

    private final C1129560fOJ getProgressAnimation() {
        if (this.o == null) {
            this.o = new C1129560fOJ(getProgressView());
        }
        return this.o;
    }

    private final RemoteImageView getRedPacketView() {
        if (this.h == null) {
            this.h = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_n);
        }
        return this.h;
    }

    private final C1133890fVI getTextAwardAnimation() {
        if (this.n == null) {
            this.n = new C1133890fVI(this, getAwardTextView());
        }
        return this.n;
    }

    public final SimpleRoundProgress getProgressView() {
        if (this.l == null) {
            this.l = (SimpleRoundProgress) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.progress);
        }
        return this.l;
    }

    @Override // X.InterfaceC1132550fT8
    public boolean getRealStayOnRight() {
        InterfaceC1128180fM5 interfaceC1128180fM5;
        C1133420fUX c1133420fUXLIZ = C711520Rop.LIZ(UIExtKt.LIZJ(this));
        if (c1133420fUXLIZ == null || (interfaceC1128180fM5 = (InterfaceC1128180fM5) c1133420fUXLIZ.b.query(InterfaceC1128180fM5.class)) == null || !interfaceC1128180fM5.getRealStayOnRight()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1133570fUm
    public final boolean LJJIZ() {
        LottieAnimationView lottieAnimationView;
        C1130160fPH defaultOpenRewardAnimation = getDefaultOpenRewardAnimation();
        if (defaultOpenRewardAnimation != null && (lottieAnimationView = defaultOpenRewardAnimation.LIZ) != null && lottieAnimationView.isAnimating()) {
            return true;
        }
        getTextAwardAnimation();
        C1129560fOJ progressAnimation = getProgressAnimation();
        if (progressAnimation != null && progressAnimation.LIZIZ != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1133570fUm
    public final void LLZLLIL(C1132990fTq data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.C1126500fJN, X.InterfaceC1126510fJO
    public final <T extends InterfaceC1133400fUV> T LJIILIIL(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return (T) this.a.LIZ(tag);
    }

    @Override // X.C1126500fJN, X.InterfaceC1126510fJO
    public final <T extends InterfaceC1133400fUV> T LJJ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.a.query(clazz);
    }

    @Override // X.InterfaceC1133570fUm
    public final void updateProgress(float f) {
        SimpleRoundProgress progressView = getProgressView();
        if (progressView != null) {
            progressView.setProgress(f);
        }
    }

    @Override // X.InterfaceC1132550fT8
    public final void LLLILZLLLI(boolean z) {
        InterfaceC1128180fM5 interfaceC1128180fM5;
        C1133420fUX c1133420fUXLIZ = C711520Rop.LIZ(UIExtKt.LIZJ(this));
        if (c1133420fUXLIZ != null && (interfaceC1128180fM5 = (InterfaceC1128180fM5) c1133420fUXLIZ.b.query(InterfaceC1128180fM5.class)) != null) {
            interfaceC1128180fM5.LLLJL();
        }
    }

    @Override // X.C1126500fJN, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla13.pen1.PlayletVideoPlayPendant", "com_ss_android_ugc_pendant_base_playlet_video_pendant_PlayletVideoPlayPendant_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1129510fOE(Context context) throws Throwable {
        FrameLayout frameLayout;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        C1126410fJE c1126410fJE = new C1126410fJE(context);
        this.a = c1126410fJE;
        this.p = 8388611;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getLayoutId(), this, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof FrameLayout) {
            frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } else {
            frameLayout = null;
        }
        this.b = frameLayout;
        addView(frameLayout);
        c1126410fJE.LIZIZ(InterfaceC1133570fUm.class, this);
        c1126410fJE.LIZIZ(InterfaceC1132550fT8.class, this);
        ViewGroup centerContainerView = getCenterContainerView();
        if (centerContainerView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(centerContainerView, new ACListenerS54S0100000_17(this, 80));
        }
    }

    @Override // X.InterfaceC1133570fUm
    public final void LIZIZ(int i) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        FrameLayout.LayoutParams layoutParams5;
        FrameLayout.LayoutParams layoutParams6;
        FrameLayout.LayoutParams layoutParams7;
        FrameLayout.LayoutParams layoutParams8;
        FrameLayout.LayoutParams layoutParams9;
        if (i != this.p) {
            this.p = i;
            View backgroundView = getBackgroundView();
            ViewGroup.LayoutParams layoutParams10 = null;
            if (backgroundView != null) {
                layoutParams = backgroundView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams9 = (FrameLayout.LayoutParams) layoutParams) != null) {
                layoutParams9.gravity = i;
                View backgroundView2 = getBackgroundView();
                if (backgroundView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(backgroundView2, layoutParams9);
                }
            }
            View redPacketContainerView = getRedPacketContainerView();
            if (redPacketContainerView != null) {
                layoutParams2 = redPacketContainerView.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams8 = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams8.gravity = i;
                View redPacketContainerView2 = getRedPacketContainerView();
                if (redPacketContainerView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(redPacketContainerView2, layoutParams8);
                }
            }
            ViewGroup centerContainerView = getCenterContainerView();
            if (centerContainerView != null) {
                layoutParams3 = centerContainerView.getLayoutParams();
            } else {
                layoutParams3 = null;
            }
            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams7 = (FrameLayout.LayoutParams) layoutParams3) != null) {
                layoutParams7.gravity = i;
                ViewGroup centerContainerView2 = getCenterContainerView();
                if (centerContainerView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(centerContainerView2, layoutParams7);
                }
            }
            SimpleRoundProgress progressView = getProgressView();
            if (progressView != null) {
                layoutParams4 = progressView.getLayoutParams();
            } else {
                layoutParams4 = null;
            }
            if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams6 = (FrameLayout.LayoutParams) layoutParams4) != null) {
                layoutParams6.gravity = i;
                SimpleRoundProgress progressView2 = getProgressView();
                if (progressView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(progressView2, layoutParams6);
                }
            }
            ViewGroup capsuleContainerView = getCapsuleContainerView();
            if (capsuleContainerView != null) {
                layoutParams10 = capsuleContainerView.getLayoutParams();
            }
            if ((layoutParams10 instanceof FrameLayout.LayoutParams) && (layoutParams5 = (FrameLayout.LayoutParams) layoutParams10) != null) {
                layoutParams5.gravity = i;
                ViewGroup capsuleContainerView2 = getCapsuleContainerView();
                if (capsuleContainerView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(capsuleContainerView2, layoutParams5);
                }
            }
        }
    }

    @Override // X.InterfaceC1133570fUm
    public final void LLLLJI(C1129790fOg c1129790fOg, Animator.AnimatorListener animatorListener) {
        C1130160fPH defaultOpenRewardAnimation = getDefaultOpenRewardAnimation();
        if (defaultOpenRewardAnimation != null) {
            defaultOpenRewardAnimation.LIZ(c1129790fOg, animatorListener);
        }
        C1133890fVI textAwardAnimation = getTextAwardAnimation();
        if (textAwardAnimation != null) {
            textAwardAnimation.LIZ(c1129790fOg);
        }
        C1129560fOJ progressAnimation = getProgressAnimation();
        if (progressAnimation != null) {
            progressAnimation.LIZ(c1129790fOg, new AnimatorListenerAdapter() { // from class: X.0fOF
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    SimpleRoundProgress progressView = this.a.getProgressView();
                    if (progressView != null) {
                        progressView.setProgress(0.0f);
                    }
                    this.a.LJJLIIIJILLIZJL();
                }
            });
        }
    }

    @Override // X.C1126500fJN, X.InterfaceC1126510fJO
    public final <T extends AbstractC1130440fPj> T LJJLIIJ(String tag, BlockType blockType, Function2<? super ViewGroup, ? super InterfaceC1136760fZv, ? extends T> function2, boolean z) {
        ViewGroup centerContainerView;
        T tInvoke;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(blockType, "blockType");
        int i = C1129530fOG.LIZ[blockType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    centerContainerView = getCenterContainerView();
                } else {
                    centerContainerView = getCapsuleContainerView();
                }
            } else {
                centerContainerView = getExtendContainerView();
            }
        } else {
            centerContainerView = getCenterContainerView();
        }
        if (centerContainerView != null && (tInvoke = function2.invoke(this, this.a)) != null) {
            View viewLIZLLL = tInvoke.LIZLLL(centerContainerView);
            if (viewLIZLLL != null) {
                centerContainerView.addView(viewLIZLLL);
            }
            if (tInvoke != null) {
                this.a.LIZJ(tag, tInvoke);
            }
        }
        return (T) this.a.LIZ(tag);
    }
}
