package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS61S0200000_50;
import Y.AUListenerS1S0200001_25;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.global.config.settings.pojo.CapsuleContent;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ProgressBar;
import com.ss.android.ugc.aweme.specact.pendant.manager.Reason;
import com.ss.android.ugc.aweme.specact.pendant.setting.PendantAnimationFixAb;
import com.ss.android.ugc.aweme.specact.pendant.view.AlphaVideoPendant;
import com.ss.android.ugc.aweme.specact.pendant.view.SimpleProgressBar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.1FPS, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1FPS implements C1FPM {
    public static final /* synthetic */ int A = 0;
    public final Context a;
    public final View b;
    public final View c;
    public final View d;
    public final View e;
    public final View f;
    public final C1FPX g;
    public final float h;
    public final float i;
    public final float j;
    public final boolean k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4874m;
    public final C1FPV n;
    public boolean o;
    public volatile boolean p;
    public boolean q;
    public boolean r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public long f4875t;
    public final long u;
    public CapsuleContent v;
    public final SimpleProgressBar w;
    public final SimpleProgressBar x;
    public final ViewGroup y;
    public boolean z;

    public abstract void LIZIZ();

    public void LJII(boolean z) {
    }

    public boolean LJI() {
        Reason reason = C1108560eqR.LIZ;
        C1108560eqR.LIZ(Reason.PENDANT_HIDE);
        C1149970fvE.LJI(new Runnable() { // from class: X.1FPW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.b.setVisibility(8);
                this.a.n.f.setValue(Boolean.FALSE);
            }
        });
        return true;
    }

    public boolean LJIIJ() {
        Reason reason;
        if (this.f4874m || !this.p || this.r) {
            return false;
        }
        this.b.setVisibility(0);
        if (this.o) {
            LJIIIIZZ(8);
            LJIIIZ(0);
        } else {
            LJIIIIZZ(0);
            LJIIIZ(8);
        }
        if (this.o) {
            this.y.setVisibility(0);
        } else {
            this.y.setVisibility(8);
        }
        this.n.f.setValue(Boolean.TRUE);
        Reason reason2 = C1108560eqR.LIZ;
        if (this instanceof AlphaVideoPendant) {
            reason = Reason.DO_ALPHA_SHOW;
        } else {
            reason = Reason.DO_SHOW;
        }
        C1108560eqR.LIZ(reason);
        return true;
    }

    public void LJIIIZ(int i) {
        this.d.setVisibility(i);
    }

    public void LJIIIIZZ(int i) {
        boolean z;
        this.c.setVisibility(i);
        MutableLiveData<Boolean> mutableLiveData = this.n.i;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        mutableLiveData.setValue(Boolean.valueOf(z));
    }

    public void LIZLLL(boolean z) {
        if (this.p && !this.o) {
            if (this.k) {
                this.e.setVisibility(0);
            } else {
                this.e.setVisibility(4);
            }
            this.o = true;
            this.n.g.setValue(Boolean.TRUE);
            if (!z) {
                LJIIIIZZ(8);
                this.f.setVisibility(8);
                LJIIIZ(0);
                this.y.setVisibility(0);
                View view = this.d;
                if (view instanceof LottieAnimationView) {
                    ((LottieAnimationView) view).playAnimation();
                    return;
                }
                return;
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(LJIILIIL(false), LJIIL(false), LJIIJJI(false));
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1FPL
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    this.a.q = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Function0<Unit> function0;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    C1FPS c1fps = this.a;
                    if (c1fps.q && (function0 = c1fps.g.LJII) != null) {
                        function0.invoke();
                    }
                    c1fps.q = false;
                    C1FPS c1fps2 = this.a;
                    c1fps2.LIZJ(c1fps2.z, c1fps2.o);
                }
            });
            animatorSet.start();
        }
    }

    public void LJFF(final Function0<Unit> function0) {
        if (!this.f4874m && this.p && this.o) {
            this.o = false;
            this.n.g.setValue(Boolean.FALSE);
            AnimatorSet animatorSet = new AnimatorSet();
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1FPP
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    this.a.getClass();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    this.a.getClass();
                    C1FPS c1fps = this.a;
                    c1fps.LIZJ(c1fps.z, c1fps.o);
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            });
            animatorSet.playSequentially(LJIIJJI(true), LJIIL(true), LJIILIIL(true));
            animatorSet.start();
        }
    }

    public final ValueAnimator LJIIL(final boolean z) {
        float translationX;
        ValueAnimator valueAnimatorOfFloat;
        if (z) {
            if (!this.z) {
                translationX = this.h;
            } else {
                translationX = -this.h;
            }
        } else {
            translationX = this.b.getTranslationX();
        }
        Ref.FloatRef floatRef = new Ref.FloatRef();
        float f = this.j;
        float f2 = this.h;
        floatRef.element = (-f) - f2;
        if (!this.z) {
            floatRef.element = f + f2;
        }
        if (z) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -1.0f);
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        }
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS1S0200001_25(this, translationX, floatRef, 1));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1FPR
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z) {
                    this.LJIIIIZZ(0);
                    View view = this.c;
                    if (view instanceof LottieAnimationView) {
                        ((LottieAnimationView) view).playAnimation();
                    }
                    this.LJIIIZ(8);
                    this.y.setVisibility(8);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation, boolean z2) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation, z2);
                if (!z && !this.z) {
                    if (PendantAnimationFixAb.LIZ()) {
                        View view = this.b;
                        view.setTranslationX(view.getTranslationX() + C1141140fgz.LIZ());
                    } else {
                        Object parent = this.b.getParent();
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                        View view2 = (View) parent;
                        view2.setTranslationX(view2.getTranslationX() + C1141140fgz.LIZ());
                    }
                }
            }
        });
        valueAnimatorOfFloat.setDuration(300L);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public final Animator LJIIJJI(final boolean z) {
        ValueAnimator valueAnimatorOfFloat;
        float f;
        ObjectAnimator objectAnimatorOfFloat;
        AnimatorSet animatorSet = new AnimatorSet();
        if (z) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -1.0f);
            f = 0.0f;
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            if (!this.z) {
                f = this.i;
            } else {
                f = -this.i;
            }
        }
        Ref.FloatRef floatRef = new Ref.FloatRef();
        float f2 = this.i;
        floatRef.element = f2;
        if (!this.z) {
            floatRef.element = -f2;
        }
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1FPQ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!z) {
                    this.LJIIIIZZ(8);
                    this.y.setVisibility(0);
                    this.LJIIIZ(0);
                    View view = this.d;
                    if (view instanceof LottieAnimationView) {
                        ((LottieAnimationView) view).playAnimation();
                    }
                    this.LIZIZ();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                if (z) {
                    this.LIZIZ();
                    if (!this.z) {
                        if (PendantAnimationFixAb.LIZ()) {
                            View view = this.b;
                            view.setTranslationX(view.getTranslationX() - C1141140fgz.LIZ());
                        } else {
                            Object parent = this.b.getParent();
                            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) parent;
                            view2.setTranslationX(view2.getTranslationX() - C1141140fgz.LIZ());
                        }
                    }
                }
            }
        });
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS1S0200001_25(this, f, floatRef, 0));
        valueAnimatorOfFloat.setDuration(200L);
        if (z) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.e, "alpha", 1.0f, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.e, "alpha", 0.0f, 1.0f);
        }
        objectAnimatorOfFloat.setDuration(150L);
        if (z) {
            animatorSet.playSequentially(objectAnimatorOfFloat, valueAnimatorOfFloat);
            return animatorSet;
        }
        animatorSet.playSequentially(valueAnimatorOfFloat, objectAnimatorOfFloat);
        return animatorSet;
    }

    public final Animator LJIILIIL(final boolean z) {
        float translationX;
        ValueAnimator valueAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat;
        if (z) {
            if (this.z) {
                translationX = this.j;
            } else {
                translationX = -this.j;
            }
        } else {
            translationX = this.b.getTranslationX();
        }
        if (z) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -1.0f);
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        }
        Ref.FloatRef floatRef = new Ref.FloatRef();
        float f = this.j;
        floatRef.element = f;
        if (z && !this.z) {
            floatRef.element = -f;
        }
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS1S0200001_25(this, translationX, floatRef, 2));
        valueAnimatorOfFloat.setDuration(150L);
        AnimatorSet animatorSet = new AnimatorSet();
        if (z) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.e, "alpha", 0.0f, 1.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.e, "alpha", 1.0f, 0.0f);
        }
        objectAnimatorOfFloat.setDuration(150L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1FPZ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!z) {
                    C1FPS c1fps = this;
                    if (!c1fps.k) {
                        c1fps.e.setVisibility(4);
                    }
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z) {
                    this.e.setVisibility(0);
                }
            }
        });
        animatorSet.playTogether(objectAnimatorOfFloat, valueAnimatorOfFloat);
        return animatorSet;
    }

    public final void LIZJ(boolean z, boolean z2) {
        FrameLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = this.e.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            if (!z && z2) {
                layoutParams.gravity = 8388659;
                this.e.setPadding(0, 0, UnitUtils.dp2px(8.0d), 0);
            } else {
                layoutParams.gravity = 8388661;
                this.e.setPadding(UnitUtils.dp2px(6.0d), 0, 0, UnitUtils.dp2px(6.0d));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams);
        }
    }

    public final void LIZ(final SimpleProgressBar view, final float f) {
        ProgressBar progressBar;
        Intrinsics.checkNotNullParameter(view, "view");
        CapsuleContent capsuleContent = this.v;
        if (capsuleContent != null && (progressBar = capsuleContent.getProgressBar()) != null && !Intrinsics.areEqual(view.c, progressBar)) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            if (view.b) {
                final float fApplyDimension = TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                view.setClipToOutline(true);
                view.setOutlineProvider(new ViewOutlineProvider() { // from class: X.08JD
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view2, Outline outline) {
                        if (view2 == null || outline == null) {
                            return;
                        }
                        outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), fApplyDimension);
                    }
                });
            } else {
                final float fApplyDimension2 = TypedValue.applyDimension(1, progressBar.getCornerRadius(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                view.setClipToOutline(true);
                view.setOutlineProvider(new ViewOutlineProvider() { // from class: X.08JE
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view2, Outline outline) {
                        if (view2 == null || outline == null) {
                            return;
                        }
                        outline.setRoundRect(-((int) fApplyDimension2), 0, view2.getWidth(), view2.getHeight(), fApplyDimension2);
                    }
                });
            }
            gradientDrawable.setColor(C454830Hlm.LIZ(progressBar.getBgColor(), -1));
            view.setBackground(gradientDrawable);
            if (!view.b) {
                view.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, Math.max(progressBar.getVerticalWidth(), 0), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                view.a.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, Math.max(progressBar.getVerticalWidth(), 0), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            View view2 = view.a;
            int iLIZ = C454830Hlm.LIZ(progressBar.getRateColor(), -7829368);
            int iLIZ2 = C454830Hlm.LIZ(progressBar.getRateStartColor(), -65536);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setGradientType(0);
            if (view.b) {
                gradientDrawable2.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            } else {
                gradientDrawable2.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
            }
            gradientDrawable2.setColors(new int[]{iLIZ, iLIZ2});
            view2.setBackground(gradientDrawable2);
            view.c = progressBar;
        }
        view.getClass();
        if (f >= 0.0f && f <= 1.0f) {
            view.setVisibility(0);
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.05FC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (view.getHorizontal()) {
                        view.a.getLayoutParams().width = (int) (UnitUtils.dp2px(68.0d) * f);
                    } else {
                        view.a.getLayoutParams().height = (int) (UnitUtils.dp2px(58.0d) * f);
                    }
                    view.a.requestLayout();
                }
            });
        }
    }

    public C1FPS(Context context, View content, View bigView, View smallView, View closeBtn, View capsule, C1FPX configure) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(bigView, "bigView");
        Intrinsics.checkNotNullParameter(smallView, "smallView");
        Intrinsics.checkNotNullParameter(closeBtn, "closeBtn");
        Intrinsics.checkNotNullParameter(capsule, "capsule");
        Intrinsics.checkNotNullParameter(configure, "configure");
        this.a = context;
        this.b = content;
        this.c = bigView;
        this.d = smallView;
        this.e = closeBtn;
        this.f = capsule;
        this.g = configure;
        this.h = UIUtils.dip2Px(context, C11J6.LIZ);
        this.i = UIUtils.dip2Px(context, C11J6.LIZIZ);
        this.j = UIUtils.dip2Px(context, 10.0f);
        this.k = configure.LIZ;
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(capsule, R.id.c23);
        this.l = dmtTextView;
        UIUtils.dip2Px(context, 22.0f);
        Activity activityLIZ = C1220130hkO.LIZ(context);
        Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.n = (C1FPV) ViewModelProviders.of((FragmentActivity) activityLIZ).get(C1FPV.class);
        this.u = 1000L;
        Function0<Unit> function0 = configure.LIZIZ;
        if (function0 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(bigView, new ACListenerS16S0200000_2(this, function0, 1090));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS16S0200000_2(this, function0, 1091));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smallView, new ACListenerS16S0200000_2(this, function0, 1092));
        }
        Function0<Unit> function02 = configure.LIZJ;
        if (function02 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(closeBtn, new ACListenerS61S0200000_50(this, function02, 2));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.yco);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.w = (SimpleProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.raf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.x = (SimpleProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.c2z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.y = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.z = true;
    }
}
