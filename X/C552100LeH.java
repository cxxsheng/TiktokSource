package X;

import Y.ATListenerS620S0100000_13;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.bottom.InnerRelatedRecommend;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0LeH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552100LeH extends FrameLayout {
    public ViewGroup a;
    public TextView b;
    public AnimationImageView c;
    public Function0<Unit> d;
    public Function0<Unit> e;
    public InnerRelatedRecommend f;
    public ObjectAnimator g;
    public ObjectAnimator h;
    public boolean i;

    public final boolean getInvalid() {
        return this.i;
    }

    public final Function0<Unit> getOnHide() {
        return this.d;
    }

    public final Function0<Unit> getOnShow() {
        return this.e;
    }

    public final InnerRelatedRecommend getShowGuideConfig() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.i = false;
    }

    public final void LIZ() {
        ObjectAnimator objectAnimator = this.g;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.g = null;
        ObjectAnimator objectAnimator2 = this.h;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        this.h = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i = true;
        LIZ();
        AnimationImageView animationImageView = this.c;
        if (animationImageView != null) {
            animationImageView.pauseAnimation();
        }
        AnimationImageView animationImageView2 = this.c;
        if (animationImageView2 != null) {
            animationImageView2.cancelAnimation();
        }
        this.c = null;
    }

    public final void LIZIZ() {
        this.i = true;
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            LIZ();
            AnimationImageView animationImageView = this.c;
            if (animationImageView != null) {
                animationImageView.pauseAnimation();
            }
            AnimationImageView animationImageView2 = this.c;
            if (animationImageView2 != null) {
                animationImageView2.cancelAnimation();
            }
            this.c = null;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "alpha", 1.0f, 0.0f);
            this.h = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(500L);
            }
            ObjectAnimator objectAnimator = this.h;
            if (objectAnimator != null) {
                TimonTransmit.android_animation_Animator_addListener(objectAnimator, new AnimatorListenerAdapter() { // from class: X.0LeK
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        Function0<Unit> onHide = this.a.getOnHide();
                        if (onHide != null) {
                            onHide.invoke();
                        }
                    }
                });
            }
            ObjectAnimator objectAnimator2 = this.h;
            if (objectAnimator2 != null) {
                objectAnimator2.start();
                return;
            }
            return;
        }
        Function0<Unit> function0 = this.d;
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    public final void setInvalid(boolean z) {
        this.i = z;
    }

    public final void setOnHide(Function0<Unit> function0) {
        this.d = function0;
    }

    public final void setOnShow(Function0<Unit> function0) {
        this.e = function0;
    }

    public final void setShowGuideConfig(InnerRelatedRecommend innerRelatedRecommend) {
        this.f = innerRelatedRecommend;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C552100LeH(Context context) {
        long showAfterSeconds;
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = true;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS620S0100000_13(this, 1));
        Runnable runnable = new Runnable() { // from class: X.0LeI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String text;
                Function0<Unit> function0;
                if (!this.a.getInvalid()) {
                    final C552100LeH c552100LeH = this.a;
                    c552100LeH.getClass();
                    FrameLayout frameLayout = new FrameLayout(c552100LeH.getContext());
                    c552100LeH.a = frameLayout;
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    layoutParams.gravity = 80;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
                    ViewGroup viewGroup = c552100LeH.a;
                    if (viewGroup != null) {
                        viewGroup.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                    }
                    ViewGroup viewGroup2 = c552100LeH.a;
                    if (viewGroup2 != null) {
                        viewGroup2.setAlpha(0.0f);
                    }
                    c552100LeH.addView(c552100LeH.a);
                    LinearLayout linearLayout = new LinearLayout(c552100LeH.getContext());
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 17;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
                    linearLayout.setOrientation(0);
                    ViewGroup viewGroup3 = c552100LeH.a;
                    if (viewGroup3 != null) {
                        viewGroup3.addView(linearLayout);
                    }
                    TextView textView = new TextView(c552100LeH.getContext());
                    float f = 20;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                    textView.setTextColor(-1);
                    textView.setGravity(17);
                    InnerRelatedRecommend innerRelatedRecommend = c552100LeH.f;
                    if (innerRelatedRecommend == null || (text = innerRelatedRecommend.getText()) == null) {
                        text = "上滑查看更多精彩内容";
                    }
                    textView.setText(text);
                    textView.setTextSize(13.0f);
                    c552100LeH.b = textView;
                    AnimationImageView animationImageView = new AnimationImageView(c552100LeH.getContext());
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(animationImageView, new LinearLayout.LayoutParams(iRoundToInt, iRoundToInt));
                    animationImageView.setPadding(iRoundToInt2, iRoundToInt2, iRoundToInt2, iRoundToInt2);
                    animationImageView.setAnimation("detail_feed_search_guide_swipe_bottom.json");
                    animationImageView.setRepeatCount(-1);
                    animationImageView.playAnimation();
                    c552100LeH.c = animationImageView;
                    linearLayout.addView(animationImageView);
                    linearLayout.addView(c552100LeH.b);
                    ViewGroup viewGroup4 = c552100LeH.a;
                    if (viewGroup4 != null) {
                        c552100LeH.LIZ();
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup4, "alpha", 0.0f, 1.0f);
                        c552100LeH.g = objectAnimatorOfFloat;
                        if (objectAnimatorOfFloat != null) {
                            objectAnimatorOfFloat.setDuration(500L);
                        }
                        ObjectAnimator objectAnimator = c552100LeH.g;
                        if (objectAnimator != null) {
                            TimonTransmit.android_animation_Animator_addListener(objectAnimator, new AnimatorListenerAdapter() { // from class: X.0LeJ
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    long dismissSeconds;
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    super.onAnimationEnd(animation);
                                    if (!c552100LeH.getInvalid()) {
                                        final C552100LeH c552100LeH2 = c552100LeH;
                                        Runnable runnable2 = new Runnable() { // from class: X.0LeL
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                if (!c552100LeH2.getInvalid()) {
                                                    c552100LeH2.LIZIZ();
                                                }
                                            }
                                        };
                                        InnerRelatedRecommend showGuideConfig = c552100LeH2.getShowGuideConfig();
                                        if (showGuideConfig != null) {
                                            dismissSeconds = showGuideConfig.getDismissSeconds();
                                        } else {
                                            dismissSeconds = 5;
                                        }
                                        TimonTransmit.android_view_View_postDelayed(c552100LeH2, runnable2, dismissSeconds * 1000);
                                    }
                                }
                            });
                        }
                        ObjectAnimator objectAnimator2 = c552100LeH.g;
                        if (objectAnimator2 != null) {
                            objectAnimator2.start();
                        }
                        if (!c552100LeH.i && (function0 = c552100LeH.e) != null) {
                            function0.invoke();
                        }
                    }
                }
            }
        };
        InnerRelatedRecommend innerRelatedRecommend = this.f;
        if (innerRelatedRecommend != null) {
            showAfterSeconds = innerRelatedRecommend.getShowAfterSeconds();
        } else {
            showAfterSeconds = 3;
        }
        TimonTransmit.android_view_View_postDelayed(this, runnable, showAfterSeconds * 1000);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.ui.bot.SearchBottomGuideView", "com_ss_android_ugc_aweme_feed_detail_page_panel_ui_bottom_SearchBottomGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
