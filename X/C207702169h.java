package X;

import Y.ACListenerS57S0100000_20;
import Y.AUListenerS192S0100000_4;
import Y.AUListenerS3S0102000_4;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.poi.anchor.poi.PoiViewModel;
import com.ss.android.ugc.aweme.poi.anchor.poi.flavor.PoiFeedAnchor;
import com.ss.android.ugc.aweme.poi.anchor.poi.flavor.PoiFeedViewController;
import com.ss.android.ugc.aweme.poi.anchor.utils.PoiAnchorLargeFontUtil;
import com.ss.android.ugc.aweme.poi.model.AnchorAlienationButton;
import com.ss.android.ugc.aweme.poi.model.PoiDetailModalView;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.169h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207702169h implements AnonymousClass1689<C207715169u> {

    /* renamed from: t, reason: collision with root package name */
    public static final int f4250t = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int u = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int v = (int) (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 33, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + C085A.LIZJ(14));
    public final View a;
    public final PoiFeedAnchor b;
    public final PoiViewModel c;
    public final PoiFeedViewController d;
    public C207715169u e;
    public ValueAnimator f;
    public final RemoteImageView g;
    public final ViewGroup h;
    public final ViewGroup i;
    public final DuxTextView j;
    public final LinearLayout k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final View f4251m;
    public final LinearLayout n;
    public final RemoteImageView o;
    public final AnimatorSet p;
    public C16AR q;
    public boolean r;
    public boolean s;

    @Override // X.AnonymousClass1689
    public final void reset() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        this.p.cancel();
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.g.setVisibility(0);
        this.o.setVisibility(8);
        this.i.setVisibility(8);
        this.i.setAlpha(1.0f);
        this.j.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams2.topMargin = 0;
        }
        this.f4251m.setVisibility(8);
        ViewGroup.LayoutParams layoutParams2 = this.f4251m.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        ViewGroup.LayoutParams layoutParams3 = this.f4251m.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        ViewGroup.LayoutParams layoutParams4 = this.n.getLayoutParams();
        if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
            marginLayoutParams.setMarginStart(0);
        }
        this.l.setAlpha(1.0f);
        this.r = false;
    }

    public final void LIZJ() {
        String text;
        PoiDetailModalView modalView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        AnchorAlienationButton anchorAlienationButton;
        AnchorAlienationButton anchorAlienationButton2;
        if (this.e == null) {
            this.q = new C16AR(this);
            return;
        }
        if (!this.c.jl1() || this.r) {
            return;
        }
        C207715169u c207715169u = this.e;
        if (c207715169u == null || (anchorAlienationButton2 = c207715169u.LJIILJJIL) == null || (text = anchorAlienationButton2.getText()) == null) {
            text = "";
        }
        C207715169u c207715169u2 = this.e;
        if (c207715169u2 != null && (anchorAlienationButton = c207715169u2.LJIILJJIL) != null) {
            modalView = anchorAlienationButton.getModalView();
        } else {
            modalView = null;
        }
        this.j.setText(text);
        this.j.setAlpha(0.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, new ACListenerS57S0100000_20(this, modalView, 207));
        this.f4251m.setVisibility(0);
        this.i.setVisibility(0);
        int measuredWidth = this.k.getMeasuredWidth();
        int measuredHeight = this.k.getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = this.f4251m.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = measuredWidth;
        }
        ViewGroup.LayoutParams layoutParams2 = this.f4251m.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = measuredHeight;
        }
        Drawable background = this.k.getBackground();
        if (background != null) {
            this.f4251m.setBackground(background);
            this.k.setBackground(null);
            this.k.setPadding(0, 0, 0, 0);
            ViewGroup.LayoutParams layoutParams3 = this.n.getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams.setMarginStart(f4250t);
            }
        }
        this.p.cancel();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 223));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.07wT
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
                this.a.j.setVisibility(0);
                this.a.l.setVisibility(8);
                final C207702169h c207702169h = this.a;
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.07wU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final C207702169h c207702169h2 = c207702169h;
                        int measuredWidth2 = c207702169h2.f4251m.getMeasuredWidth();
                        int measuredWidth3 = (c207702169h2.n.getMeasuredWidth() + C207702169h.f4250t) - measuredWidth2;
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        c207702169h2.f = valueAnimatorOfFloat2;
                        if (valueAnimatorOfFloat2 != null) {
                            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS3S0102000_4(c207702169h2, measuredWidth2, measuredWidth3, 2));
                        }
                        ValueAnimator valueAnimator = c207702169h2.f;
                        if (valueAnimator != null) {
                            TimonTransmit.android_animation_Animator_addListener(valueAnimator, new Animator.AnimatorListener() { // from class: X.07wV
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                    final C207702169h c207702169h3 = c207702169h2;
                                    ThreadUtils.LIZJ(50L, new Runnable() { // from class: X.07wW
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ViewGroup.LayoutParams layoutParams4;
                                            int width = c207702169h3.n.getWidth();
                                            if (width > 0 && (layoutParams4 = c207702169h3.f4251m.getLayoutParams()) != null) {
                                                int i = C207702169h.f4250t;
                                                layoutParams4.width = width + C207702169h.f4250t;
                                            }
                                            ViewGroup.LayoutParams layoutParams5 = c207702169h3.f4251m.getLayoutParams();
                                            if (layoutParams5 != null) {
                                                int i2 = C207702169h.f4250t;
                                                layoutParams5.height = C207702169h.v;
                                            }
                                            c207702169h3.f4251m.requestLayout();
                                        }
                                    });
                                }
                            });
                        }
                        ValueAnimator valueAnimator2 = c207702169h2.f;
                        if (valueAnimator2 != null) {
                            valueAnimator2.setDuration(150L);
                        }
                        ValueAnimator valueAnimator3 = c207702169h2.f;
                        if (valueAnimator3 != null) {
                            valueAnimator3.start();
                        }
                    }
                });
            }
        });
        valueAnimatorOfFloat.setDuration(200L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (valueAnimatorOfFloat2 != null) {
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS192S0100000_4(this, 224));
            valueAnimatorOfFloat2.setDuration(200L);
            valueAnimatorOfFloat2.setStartDelay(150L);
        }
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        int measuredHeight2 = this.k.getMeasuredHeight();
        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS3S0102000_4(this, measuredHeight2, v - measuredHeight2, 1));
        valueAnimatorOfFloat3.setDuration(350L);
        this.p.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.p.start();
        this.r = true;
    }

    @Override // X.AnonymousClass1689
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void LIZIZ(C207715169u state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.e = state;
        if (!this.c.jl1()) {
            if (!this.d.l.e) {
                reset();
                return;
            }
            return;
        }
        C207715169u c207715169u = this.e;
        if (c207715169u != null && c207715169u.LJIILJJIL != null) {
            this.g.setVisibility(8);
            this.o.setVisibility(0);
            UrlModel urlModel = c207715169u.LJIIIIZZ;
            if (urlModel != null) {
                FrescoHelper.LJIIJJI(urlModel, this.o);
            } else {
                PoiStruct poiStruct = new PoiStruct();
                poiStruct.iconOnEntry = c207715169u.LJIIIZ;
                C1903760zX1.LIZJ(this.o, poiStruct);
            }
        }
        ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.i, marginLayoutParams);
        if (PoiAnchorLargeFontUtil.LIZ()) {
            this.j.setTextSize(0, DuxUnitExtensionKt.dp2px(15));
            ViewGroup.LayoutParams layoutParams2 = this.o.getLayoutParams();
            float f = 23;
            layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams2);
        }
        C16AR c16ar = this.q;
        if (c16ar != null) {
            c16ar.run();
        }
        this.q = null;
    }

    public C207702169h(View parent, PoiFeedAnchor anchor, PoiViewModel vm, PoiFeedViewController poiFeedViewControl) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(poiFeedViewControl, "poiFeedViewControl");
        this.a = parent;
        this.b = anchor;
        this.c = vm;
        this.d = poiFeedViewControl;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.m9u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t59);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t3t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.i = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t0l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.j = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t5__res_0x7f0a8427);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.k = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._3p9_res_0x7f0ac0eb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.l = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t_4_res_0x7f0a84e7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.f4251m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t_1_res_0x7f0a84e4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.n = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t0m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.o = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.p = new AnimatorSet();
    }
}
