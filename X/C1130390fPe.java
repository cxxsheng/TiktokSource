package X;

import Y.ACListenerS54S0100000_17;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.lottie.AnimationDelegate;
import com.ss.android.ugc.aweme.model.pendant_template.DylitePendantIcon;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import com.ss.android.ugc.pendant_base.view.base.SimpleRoundProgress;
import defpackage.v2;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0fPe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1130390fPe extends C1126500fJN implements InterfaceC1133570fUm, InterfaceC1132550fT8 {
    public final C1126410fJE a;
    public final FrameLayout b;
    public ViewGroup c;
    public ViewGroup d;
    public ViewGroup e;
    public View f;
    public View g;
    public RemoteImageView h;
    public LottieAnimationView i;
    public DuxTextView j;
    public SimpleRoundProgress k;
    public C1130420fPh l;

    /* renamed from: m, reason: collision with root package name */
    public int f2945m;

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d2798;
    }

    @Override // X.C1126500fJN, X.InterfaceC1126510fJO
    public ViewGroup getView() {
        return this;
    }

    @Override // X.InterfaceC1132550fT8
    public void setProgressColor(String str) {
    }

    public void setStayOnRightFlag(boolean z) {
    }

    @Override // X.InterfaceC1133570fUm
    public final boolean LJJIZ() {
        getTextAwardAnimation();
        return false;
    }

    @Override // X.C1126500fJN, X.InterfaceC1126510fJO
    public /* bridge */ /* synthetic */ View getView() {
        getView();
        return this;
    }

    @Override // X.InterfaceC1133400fUV
    public final void hide() {
        setVisibility(8);
    }

    @Override // X.InterfaceC1133400fUV
    public final void show() {
        setVisibility(0);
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
        RemoteImageView redPacketView = getRedPacketView();
        if (redPacketView != null) {
            redPacketView.setVisibility(0);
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
        RemoteImageView redPacketView = getRedPacketView();
        if (redPacketView != null) {
            redPacketView.setVisibility(8);
        }
    }

    private final DuxTextView getAwardTextView() {
        if (this.j == null) {
            this.j = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bg6);
        }
        return this.j;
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

    private final SimpleRoundProgress getProgressView() {
        if (this.k == null) {
            this.k = (SimpleRoundProgress) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.progress);
        }
        return this.k;
    }

    private final C1130420fPh getTextAwardAnimation() {
        if (this.l == null) {
            this.l = new C1130420fPh(this, getAwardTextView());
        }
        return this.l;
    }

    @Override // X.InterfaceC1132550fT8
    public boolean getRealStayOnRight() {
        InterfaceC1128180fM5 interfaceC1128180fM5;
        C1133410fUW c1133410fUWLIZ = C711510Roo.LIZ(UIExtKt.LIZJ(this));
        if (c1133410fUWLIZ == null || (interfaceC1128180fM5 = (InterfaceC1128180fM5) c1133410fUWLIZ.a.query(InterfaceC1128180fM5.class)) == null || !interfaceC1128180fM5.getRealStayOnRight()) {
            return false;
        }
        return true;
    }

    public final RemoteImageView getRedPacketView() {
        if (this.h == null) {
            this.h = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_n);
        }
        return this.h;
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
        C1133410fUW c1133410fUWLIZ = C711510Roo.LIZ(UIExtKt.LIZJ(this));
        if (c1133410fUWLIZ != null && (interfaceC1128180fM5 = (InterfaceC1128180fM5) c1133410fUWLIZ.a.query(InterfaceC1128180fM5.class)) != null) {
            interfaceC1128180fM5.LLLJL();
        }
    }

    @Override // X.InterfaceC1133570fUm
    public final void LLZLLIL(C1132990fTq data) {
        C1133100fU1 c1133100fU1LIZ;
        DylitePendantIcon dylitePendantIconLIZJ;
        String strLJFF;
        Intrinsics.checkNotNullParameter(data, "data");
        C1133000fTr c1133000fTrLJ = data.LJ();
        if (c1133000fTrLJ != null && (c1133100fU1LIZ = c1133000fTrLJ.LIZ()) != null && (dylitePendantIconLIZJ = c1133100fU1LIZ.LIZJ()) != null && (strLJFF = dylitePendantIconLIZJ.LJFF()) != null) {
            C1141290fhE.LIZ("pendant_template", getRedPacketView(), strLJFF, null);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla28.vm.PlayletTabPendant", "com_ss_android_ugc_pendant_base_playlet_tab_vm_PlayletTabPendant_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1130390fPe(Context context) throws Throwable {
        FrameLayout frameLayout;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        C1126410fJE c1126410fJE = new C1126410fJE(context);
        this.a = c1126410fJE;
        this.f2945m = 8388611;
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(centerContainerView, new ACListenerS54S0100000_17(this, 0));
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
        if (i != this.f2945m) {
            this.f2945m = i;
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

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0fPf] */
    @Override // X.InterfaceC1133570fUm
    public final void LLLLJI(C1129790fOg c1129790fOg, Animator.AnimatorListener animatorListener) {
        boolean z;
        C1133030fTu c1133030fTuLJFF;
        C1133000fTr c1133000fTrLJ;
        C1133020fTt c1133020fTtLJFF;
        if (DitoExtUtilsKt.isNotNullOrEmpty(c1129790fOg.LJFF)) {
            C1130420fPh textAwardAnimation = getTextAwardAnimation();
            if (textAwardAnimation != null) {
                TextView textView = textAwardAnimation.LIZIZ;
                if (textView != null) {
                    String str = c1129790fOg.LJFF;
                    String strLIZ = c1129790fOg.LIZ();
                    if (strLIZ.length() == 0) {
                        strLIZ = "#FFF289";
                    }
                    textView.setText(UIExtKt.LIZ(1.0f, CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl(str, strLIZ, false, null, 10.0f, null))));
                }
                TextView textView2 = textAwardAnimation.LIZIZ;
                if (textView2 != null) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, animatorListener);
                    Animator[] animatorArr = new Animator[2];
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView2, "translationY", 0.0f, -3.48f);
                    objectAnimatorOfFloat.setDuration(100L);
                    objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.39f, 0.0f, 0.72f, 10.24f));
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView2, "translationY", -3.48f, 48.5f);
                    objectAnimatorOfFloat2.setDuration(220L);
                    objectAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.6f, 0.23f, 0.72f, 1.0f));
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.setStartDelay(1717L);
                    animatorSet2.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                    animatorArr[0] = animatorSet2;
                    TextView textView3 = textAwardAnimation.LIZIZ;
                    if (textView3 != null) {
                        textView3.setScaleX(0.0f);
                    }
                    TextView textView4 = textAwardAnimation.LIZIZ;
                    if (textView4 != null) {
                        textView4.setScaleY(0.0f);
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView2, "scaleX", 0.0f, 1.1f);
                    objectAnimatorOfFloat3.setDuration(120L);
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(textView2, "scaleY", 0.0f, 1.1f);
                    objectAnimatorOfFloat4.setDuration(120L);
                    AnimatorSet.Builder builderPlay = animatorSet3.play(objectAnimatorOfFloat3);
                    if (builderPlay != null) {
                        builderPlay.with(objectAnimatorOfFloat4);
                    }
                    animatorSet3.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(textView2, "scaleX", 1.1f, 1.0f);
                    objectAnimatorOfFloat5.setDuration(170L);
                    ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(textView2, "scaleY", 1.1f, 1.0f);
                    objectAnimatorOfFloat6.setDuration(170L);
                    animatorSet4.play(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6);
                    animatorSet4.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(textView2, "scaleX", 1.0f, 1.0f);
                    objectAnimatorOfFloat7.setDuration(750L);
                    ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(textView2, "scaleY", 1.0f, 1.0f);
                    objectAnimatorOfFloat8.setDuration(750L);
                    animatorSet5.play(objectAnimatorOfFloat7).with(objectAnimatorOfFloat8);
                    animatorSet5.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.83f, 1.0f));
                    AnimatorSet animatorSet6 = new AnimatorSet();
                    ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(textView2, "scaleX", 1.0f, 1.2f);
                    objectAnimatorOfFloat9.setDuration(180L);
                    ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(textView2, "scaleY", 1.0f, 1.2f);
                    objectAnimatorOfFloat10.setDuration(180L);
                    animatorSet6.play(objectAnimatorOfFloat9).with(objectAnimatorOfFloat10);
                    animatorSet6.setInterpolator(PathInterpolatorCompat.create(0.17f, 0.0f, 0.83f, 1.0f));
                    AnimatorSet animatorSet7 = new AnimatorSet();
                    ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(textView2, "scaleX", 1.2f, 0.0f);
                    objectAnimatorOfFloat9.setDuration(130L);
                    ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(textView2, "scaleY", 1.2f, 0.0f);
                    objectAnimatorOfFloat10.setDuration(130L);
                    animatorSet7.play(objectAnimatorOfFloat11).with(objectAnimatorOfFloat12);
                    animatorSet7.setInterpolator(PathInterpolatorCompat.create(0.17f, 0.0f, 0.83f, 1.0f));
                    AnimatorSet animatorSet8 = new AnimatorSet();
                    animatorSet8.setStartDelay(683L);
                    animatorSet8.playSequentially(animatorSet3, animatorSet4, animatorSet5, animatorSet6, animatorSet7);
                    animatorArr[1] = animatorSet8;
                    animatorSet.playTogether(animatorArr);
                    animatorSet.start();
                }
            }
            z = true;
        } else {
            z = false;
        }
        LottieAnimationView openRedPacketLottieView = getOpenRedPacketLottieView();
        if (openRedPacketLottieView != null) {
            openRedPacketLottieView.removeAllAnimatorListeners();
            final AnimationDelegate animationDelegate = new AnimationDelegate();
            animationDelegate.LIZIZ = openRedPacketLottieView;
            if (!z) {
                animationDelegate.LIZ(animatorListener);
            }
            C1132990fTq c1132990fTq = c1129790fOg.LJIIIZ;
            if (c1132990fTq != null && (c1133000fTrLJ = c1132990fTq.LJ()) != null && (c1133020fTtLJFF = c1133000fTrLJ.LJFF()) != null) {
                c1133030fTuLJFF = c1133020fTtLJFF.LJFF();
            } else {
                c1133030fTuLJFF = null;
            }
            final ?? r4 = new InterfaceC1130430fPi() { // from class: X.0fPf
                @Override // X.InterfaceC1130430fPi
                public final void invoke(boolean z2) {
                    if (z2) {
                        RemoteImageView redPacketView = this.LIZ.getRedPacketView();
                        if (redPacketView != null) {
                            redPacketView.setVisibility(4);
                            return;
                        }
                        return;
                    }
                    RemoteImageView redPacketView2 = this.LIZ.getRedPacketView();
                    if (redPacketView2 == null) {
                        return;
                    }
                    redPacketView2.setVisibility(0);
                }
            };
            if (c1133030fTuLJFF != null && c1133030fTuLJFF.LJ()) {
                Context contextLIZLLL = animationDelegate.LIZLLL();
                if (contextLIZLLL == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("playLottieFromServer failed: context=");
                    sb.append(contextLIZLLL);
                    sb.append(", lottieView=");
                    sb.append(animationDelegate);
                    C779860Ubl.LIZIZ("PlayletVideoPlayPendant", StringBuilderCache.release(sb));
                    r4.invoke(false);
                    return;
                }
                c1133030fTuLJFF.LIZ(contextLIZLLL, animationDelegate, new InterfaceC1130430fPi() { // from class: X.0fPg
                    @Override // X.InterfaceC1130430fPi
                    public final void invoke(boolean z2) {
                        if (z2) {
                            ALog.i("PlayletVideoPlayPendant", "loadLottieFromServer play");
                            animationDelegate.LJIIJJI(0);
                            animationDelegate.LJI();
                        }
                        InterfaceC1130430fPi interfaceC1130430fPi = r4;
                        if (interfaceC1130430fPi != null) {
                            interfaceC1130430fPi.invoke(z2);
                        }
                    }
                });
                return;
            }
            r4.invoke(false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("playLottieFromServer failed: lottieResource=");
            sb2.append(c1133030fTuLJFF);
            C779860Ubl.LIZIZ("PlayletVideoPlayPendant", StringBuilderCache.release(sb2));
        }
    }

    @Override // X.C1126500fJN, X.InterfaceC1126510fJO
    public final <T extends AbstractC1130440fPj> T LJJLIIJ(String tag, BlockType blockType, Function2<? super ViewGroup, ? super InterfaceC1136760fZv, ? extends T> function2, boolean z) {
        ViewGroup centerContainerView;
        T tInvoke;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(blockType, "blockType");
        int i = C1129540fOH.LIZ[blockType.ordinal()];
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
