package X;

import Y.ACListenerS41S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.panel.guide.ExtraParams;
import com.ss.android.ugc.aweme.sticker.panel.guide.IStickerGuideMob;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1FXf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2312561FXf implements C0RVH {
    public final Effect a;
    public final ExtraParams b;
    public final IStickerGuideMob c;
    public FrameLayout d;
    public View e;
    public LottieTask<LottieComposition> f;
    public LottieAnimationView g;
    public FrameLayout h;
    public boolean i;
    public View j;
    public boolean k;
    public final C06VA l;

    /* renamed from: m, reason: collision with root package name */
    public final Animation f4880m;
    public final C2312571FXg n;
    public final C2312581FXh o;

    @Override // X.C0RVH
    public final boolean isShowing() {
        return this.k;
    }

    @Override // X.C0RVH
    public final void hide(boolean z) {
        FrameLayout frameLayout;
        LottieTask<LottieComposition> lottieTask = this.f;
        if (lottieTask != null) {
            lottieTask.removeListener(this.n);
            lottieTask.removeFailureListener(this.o);
        }
        LottieAnimationView lottieAnimationView = this.g;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
        FrameLayout frameLayout2 = this.d;
        if (frameLayout2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(frameLayout2, this.l);
        }
        View view = this.e;
        if (view != null && (frameLayout = this.d) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, view);
        }
        this.k = false;
    }

    @Override // X.C0RVH
    public final void LIZ(FrameLayout frameLayout) throws Throwable {
        ExtraParams extraParams;
        ConstraintLayout constraintLayout;
        String str;
        TextView textView;
        if (frameLayout != null && (extraParams = this.b) != null && extraParams.isLottieValid()) {
            this.d = frameLayout;
            boolean z = false;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(frameLayout.getContext()), R.layout.__res_0x7f0d210b, frameLayout, false);
            this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            frameLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 0);
            View view = this.e;
            Intrinsics.checkNotNull(view);
            this.g = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y3__res_0x7f0aa390);
            View view2 = this.e;
            Intrinsics.checkNotNull(view2);
            this.h = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.kef);
            View view3 = this.e;
            Intrinsics.checkNotNull(view3);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.y4a);
            this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS41S0100000_3(this, 415));
            }
            LottieAnimationView lottieAnimationView = this.g;
            if (lottieAnimationView != null) {
                lottieAnimationView.setRepeatCount(1);
            }
            LottieAnimationView lottieAnimationView2 = this.g;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.06SX
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.l.run();
                    }
                });
            }
            View view4 = this.e;
            if (view4 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.y41)) != null) {
                String hint = this.a.getHint();
                if (hint != null && hint.length() > 0) {
                    textView.startAnimation(C702340Ra1.LIZ(0.0f, 1.0f, 300L));
                    textView.setText(this.a.getHint());
                } else {
                    textView.setText("");
                }
            }
            View view5 = this.e;
            ViewGroup.LayoutParams layoutParams = null;
            if (view5 != null) {
                constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.content_container);
            } else {
                constraintLayout = null;
            }
            if (1 == this.b.lottieType) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                Context context = frameLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                constraintSet.LJFF(R.id.kef, (int) UIUtils.dip2Px(context, 240.0f));
                constraintSet.setDimensionRatio(R.id.kef, "4:3");
                constraintSet.applyTo(constraintLayout);
            }
            if (this.b.manualClose == 1) {
                z = true;
            }
            this.i = z;
            Context context2 = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            int iDip2Px = (int) UIUtils.dip2Px(context2, 264.0f);
            View view6 = this.e;
            if (view6 != null && (layoutParams = view6.getLayoutParams()) != null) {
                layoutParams.height = C706770RhA.LIZJ(frameLayout.getContext()) - iDip2Px;
            }
            View view7 = this.e;
            if (view7 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view7, layoutParams);
            }
            if (constraintLayout != null) {
                ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
                if (layoutParams2 != null) {
                    int iLIZJ = C706770RhA.LIZJ(frameLayout.getContext()) - iDip2Px;
                    Context context3 = frameLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    layoutParams2.height = iLIZJ - ((int) UIUtils.dip2Px(context3, 112.0f));
                }
                if (constraintLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams2);
                }
            }
            List<String> urlList = C0RV1.LIZ(this.a.getHintFile()).getUrlList();
            if (urlList != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                LottieTask<LottieComposition> lottieTaskFromUrl = LottieCompositionFactory.fromUrl(frameLayout.getContext(), str);
                lottieTaskFromUrl.addListener(this.n);
                lottieTaskFromUrl.addFailureListener(this.o);
                this.f = lottieTaskFromUrl;
            } else {
                FrameLayout frameLayout2 = this.d;
                if (frameLayout2 != null) {
                    TimonTransmit.android_view_View_postDelayed(frameLayout2, this.l, 5000L);
                }
            }
            this.k = true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1FXg] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1FXh] */
    public C2312561FXf(Effect faceStickerBean, ExtraParams extra, C702380Ra5 c702380Ra5) {
        Intrinsics.checkNotNullParameter(faceStickerBean, "faceStickerBean");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.a = faceStickerBean;
        this.b = extra;
        this.c = c702380Ra5;
        this.l = new C06VA(this);
        Animation animationLIZ = C702340Ra1.LIZ(0.0f, 1.0f, 300L);
        animationLIZ.setFillAfter(true);
        animationLIZ.setAnimationListener(new Animation.AnimationListener() { // from class: X.1FXj
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                FrameLayout frameLayout = this.a.h;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
            }
        });
        this.f4880m = animationLIZ;
        this.n = new LottieListener() { // from class: X.1FXg
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                LottieComposition lottieComposition = (LottieComposition) obj;
                LottieAnimationView lottieAnimationView = this.LIZ.g;
                if (lottieAnimationView != null) {
                    lottieAnimationView.setComposition(lottieComposition);
                }
                C2312561FXf c2312561FXf = this.LIZ;
                FrameLayout frameLayout = c2312561FXf.h;
                if (frameLayout != null) {
                    frameLayout.startAnimation(c2312561FXf.f4880m);
                }
                final C2312561FXf c2312561FXf2 = this.LIZ;
                FrameLayout frameLayout2 = c2312561FXf2.h;
                if (frameLayout2 != null) {
                    TimonTransmit.android_view_View_postDelayed(frameLayout2, new Runnable() { // from class: X.1FXi
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i;
                            C2312561FXf c2312561FXf3 = c2312561FXf2;
                            View view = c2312561FXf3.j;
                            if (view != null) {
                                if (c2312561FXf3.i) {
                                    i = 0;
                                } else {
                                    i = 4;
                                }
                                view.setVisibility(i);
                            }
                            LottieAnimationView lottieAnimationView2 = c2312561FXf2.g;
                            if (lottieAnimationView2 != null) {
                                lottieAnimationView2.playAnimation();
                            }
                        }
                    }, 300L);
                }
                C2312561FXf c2312561FXf3 = this.LIZ;
                IStickerGuideMob iStickerGuideMob = c2312561FXf3.c;
                if (iStickerGuideMob != null) {
                    iStickerGuideMob.LIZ(IStickerGuideMob.StickerGuideType.LOTTIE, c2312561FXf3.a, true);
                }
            }
        };
        this.o = new LottieListener() { // from class: X.1FXh
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
                C2312561FXf c2312561FXf = this.LIZ;
                FrameLayout frameLayout = c2312561FXf.d;
                if (frameLayout != null) {
                    TimonTransmit.android_view_View_postDelayed(frameLayout, c2312561FXf.l, 5000L);
                }
                C2312561FXf c2312561FXf2 = this.LIZ;
                IStickerGuideMob iStickerGuideMob = c2312561FXf2.c;
                if (iStickerGuideMob != null) {
                    iStickerGuideMob.LIZ(IStickerGuideMob.StickerGuideType.LOTTIE, c2312561FXf2.a, false);
                }
            }
        };
    }
}
