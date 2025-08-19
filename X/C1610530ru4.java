package X;

import Y.AUListenerS216S0100000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.ui.LikeEggProgressBar;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.interfaces.DraweeController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ru4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1610530ru4 extends FrameLayout {
    public final LikeEggProgressBar a;
    public final HSImageView b;
    public final HSImageView c;
    public final TextView d;
    public ValueAnimator e;
    public ValueAnimator f;
    public boolean g;
    public int h;
    public final Lazy i;
    public final Lazy j;
    public Function1<? super C268590AXu, Unit> k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f3493m;
    public final Lazy n;

    private final Animation getInAnimation() {
        return (Animation) this.i.getValue();
    }

    private final Animation getOutAnimation() {
        return (Animation) this.j.getValue();
    }

    private final DraweeController getPrepareToActiveController() {
        Object value = this.f3493m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DraweeController) value;
    }

    private final DraweeController getPrepareWebpController() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DraweeController) value;
    }

    public final DraweeController getActiveWebpController() {
        Object value = this.n.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DraweeController) value;
    }

    public final void LIZIZ() {
        if (this.h != 0) {
            this.h = 0;
            HSImageView hSImageView = this.b;
            if (hSImageView != null) {
                UtilityKotlinExtentionsKt.LJJIFFI(hSImageView, true);
            }
            HSImageView hSImageView2 = this.b;
            if (hSImageView2 != null) {
                hSImageView2.setController(null);
            }
            HSImageView hSImageView3 = this.c;
            if (hSImageView3 != null) {
                UtilityKotlinExtentionsKt.LJJII(hSImageView3, false);
            }
            HSImageView hSImageView4 = this.c;
            if (hSImageView4 != null) {
                hSImageView4.setController(null);
            }
        }
    }

    public final void LIZLLL() {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        Animation inAnimation = getInAnimation();
        if (inAnimation != null) {
            inAnimation.cancel();
        }
        Animation outAnimation = getOutAnimation();
        if (outAnimation != null) {
            outAnimation.cancel();
        }
        clearAnimation();
        this.g = false;
        setVisibility(8);
    }

    public final void setFinishAction(Function1<? super C268590AXu, Unit> function1) {
        this.k = function1;
    }

    public final void setRunning(boolean z) {
        this.g = z;
    }

    public final void LIZJ(C268590AXu msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.g = true;
        final ALambdaS557S0200000_32 aLambdaS557S0200000_32 = new ALambdaS557S0200000_32(this, msg, 67);
        final AFLambdaS330S0000000_32 aFLambdaS330S0000000_32 = AFLambdaS330S0000000_32.get$arr$(347);
        final Animation inAnimation = getInAnimation();
        if (inAnimation != null) {
            inAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0ruA
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                    Function0<Unit> function0 = aLambdaS557S0200000_32;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    Function0<Unit> function0 = aFLambdaS330S0000000_32;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    inAnimation.setAnimationListener(null);
                }
            });
            clearAnimation();
            startAnimation(inAnimation);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.lik2.ui.lik4", "com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_ui_LikeEggView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final Animation LIZ(int i) throws Resources.NotFoundException {
        Animation animationLoadAnimation;
        try {
            animationLoadAnimation = AnimationUtils.loadAnimation(getRootView().getContext(), i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.lik2.ui.lik4", "gani", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load anim error-");
            sb.append(e);
            ALogger.e("LikeEggView", StringBuilderCache.release(sb));
            animationLoadAnimation = null;
        }
        if (animationLoadAnimation != null) {
            animationLoadAnimation.setInterpolator(PathInterpolatorCompat.create(0.32f, 0.94f, 0.6f, 1.0f));
        }
        return animationLoadAnimation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1610530ru4(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4227, this, true);
        this.a = (LikeEggProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.progress_bar);
        this.b = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f60);
        this.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f61);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f6y);
        setVisibility(8);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 339));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 340));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(15));
        this.f3493m = LazyKt__LazyJVMKt.lazy(new ALambdaS557S0200000_32(context, this, 69));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 338));
    }

    public final void LJ(final C268590AXu c268590AXu) {
        String str;
        String str2;
        int i = this.h;
        final Function0 function0 = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        final ALambdaS557S0200000_32 aLambdaS557S0200000_32 = new ALambdaS557S0200000_32(this, c268590AXu, 68);
                        final Animation outAnimation = getOutAnimation();
                        if (outAnimation != null) {
                            outAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0ruB
                                @Override // android.view.animation.Animation.AnimationListener
                                public final void onAnimationRepeat(Animation animation) {
                                }

                                @Override // android.view.animation.Animation.AnimationListener
                                public final void onAnimationStart(Animation animation) {
                                    Function0<Unit> function02 = function0;
                                    if (function02 != null) {
                                        function02.invoke();
                                    }
                                }

                                @Override // android.view.animation.Animation.AnimationListener
                                public final void onAnimationEnd(Animation animation) {
                                    Function0<Unit> function02 = aLambdaS557S0200000_32;
                                    if (function02 != null) {
                                        function02.invoke();
                                    }
                                    outAnimation.setAnimationListener(null);
                                }
                            });
                            clearAnimation();
                            startAnimation(outAnimation);
                            return;
                        }
                        return;
                    }
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("change state to end, duration: ");
                sb.append(c268590AXu.k);
                ALogger.d("LikeEggView", StringBuilderCache.release(sb));
                this.h = 3;
                LikeEggProgressBar likeEggProgressBar = this.a;
                if (likeEggProgressBar != null) {
                    likeEggProgressBar.setProgress(10000);
                }
                LikeEggProgressBar likeEggProgressBar2 = this.a;
                if (likeEggProgressBar2 != null) {
                    likeEggProgressBar2.setProgressBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66FF3055"));
                }
                TextView textView = this.d;
                if (textView != null) {
                    TimonTransmit.android_view_View_postDelayed(textView, new Runnable() { // from class: X.0ru6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str3;
                            TextView textView2 = this.a.d;
                            if (textView2 != null) {
                                String str4 = c268590AXu.j;
                                if (str4 != null && str4.length() != 0) {
                                    str3 = c268590AXu.j;
                                } else {
                                    str3 = "点赞完成 彩蛋即将揭晓";
                                }
                                textView2.setText(str3);
                            }
                        }
                    }, 250L);
                }
                ValueAnimator valueAnimator = this.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(UtilityKotlinExtentionsKt.LJIIJ(62), UtilityKotlinExtentionsKt.LJIIJ(12));
                valueAnimatorOfInt.setDuration(500L);
                valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.84f, 0.0f, 0.16f, 1.0f));
                valueAnimatorOfInt.addUpdateListener(new AUListenerS216S0100000_32(this, 19));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0rqE
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        HSImageView hSImageView = this.a.b;
                        if (hSImageView != null) {
                            UtilityKotlinExtentionsKt.LJJIFFI(hSImageView, false);
                        }
                        HSImageView hSImageView2 = this.a.b;
                        if (hSImageView2 != null) {
                            hSImageView2.setController(null);
                        }
                        HSImageView hSImageView3 = this.a.c;
                        if (hSImageView3 != null) {
                            UtilityKotlinExtentionsKt.LJJII(hSImageView3, false);
                        }
                        HSImageView hSImageView4 = this.a.c;
                        if (hSImageView4 != null) {
                            hSImageView4.setController(null);
                        }
                        super.onAnimationStart(animation);
                    }
                });
                valueAnimatorOfInt.start();
                this.f = valueAnimatorOfInt;
                TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0ru9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJ(c268590AXu);
                    }
                }, c268590AXu.k);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("change state to active, duration: ");
            sb2.append(c268590AXu.f);
            ALogger.d("LikeEggView", StringBuilderCache.release(sb2));
            this.h = 2;
            HSImageView hSImageView = this.b;
            if (hSImageView != null) {
                UtilityKotlinExtentionsKt.LJJII(hSImageView, true);
            }
            HSImageView hSImageView2 = this.c;
            if (hSImageView2 != null) {
                UtilityKotlinExtentionsKt.LJJII(hSImageView2, false);
            }
            HSImageView hSImageView3 = this.b;
            if (hSImageView3 != null) {
                hSImageView3.setController(getPrepareToActiveController());
            }
            HSImageView hSImageView4 = this.c;
            if (hSImageView4 != null) {
                hSImageView4.setController(null);
            }
            TextView textView2 = this.d;
            if (textView2 != null) {
                String str3 = c268590AXu.b;
                if (str3 != null && str3.length() != 0) {
                    str2 = c268590AXu.b;
                } else {
                    str2 = "合力点赞解锁惊喜彩蛋";
                }
                textView2.setText(str2);
            }
            TextView textView3 = this.d;
            if (textView3 != null) {
                LayoutParamExtensionsKt.LJIIL(textView3, UtilityKotlinExtentionsKt.LJIIJ(2));
            }
            LikeEggProgressBar likeEggProgressBar3 = this.a;
            if (likeEggProgressBar3 != null) {
                likeEggProgressBar3.setProgress(0);
            }
            LikeEggProgressBar likeEggProgressBar4 = this.a;
            if (likeEggProgressBar4 != null) {
                likeEggProgressBar4.setProgressBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33BA0021"));
            }
            ValueAnimator valueAnimator2 = this.e;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                return;
            }
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, 10100);
            valueAnimatorOfInt2.setDuration(c268590AXu.f);
            valueAnimatorOfInt2.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfInt2.addUpdateListener(new AUListenerS216S0100000_32(this, 18));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt2, new AnimatorListenerAdapter() { // from class: X.0ru5
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1610530ru4 c1610530ru4 = this.a;
                    if (c1610530ru4.h == 2) {
                        c1610530ru4.LJ(c268590AXu);
                    }
                    super.onAnimationCancel(animation);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1610530ru4 c1610530ru4 = this.a;
                    if (c1610530ru4.h == 2) {
                        c1610530ru4.LJ(c268590AXu);
                    }
                    super.onAnimationEnd(animation, z);
                }
            });
            valueAnimatorOfInt2.start();
            this.e = valueAnimatorOfInt2;
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0ru7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1610530ru4 c1610530ru4 = this.a;
                    if (c1610530ru4.h == 2) {
                        c1610530ru4.LJ(c268590AXu);
                    }
                }
            }, c268590AXu.f);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("change state to prepare, duration: ");
        sb3.append(c268590AXu.i);
        ALogger.d("LikeEggView", StringBuilderCache.release(sb3));
        this.h = 1;
        HSImageView hSImageView5 = this.b;
        if (hSImageView5 != null) {
            UtilityKotlinExtentionsKt.LJJII(hSImageView5, true);
        }
        HSImageView hSImageView6 = this.c;
        if (hSImageView6 != null) {
            UtilityKotlinExtentionsKt.LJJII(hSImageView6, false);
        }
        HSImageView hSImageView7 = this.b;
        if (hSImageView7 != null) {
            hSImageView7.setController(getPrepareWebpController());
        }
        HSImageView hSImageView8 = this.c;
        if (hSImageView8 != null) {
            hSImageView8.setController(null);
        }
        TextView textView4 = this.d;
        if (textView4 != null) {
            String str4 = c268590AXu.h;
            if (str4 != null && str4.length() != 0) {
                str = c268590AXu.h;
            } else {
                str = "即将进入点赞彩蛋时刻";
            }
            textView4.setText(str);
        }
        TextView textView5 = this.d;
        if (textView5 != null) {
            LayoutParamExtensionsKt.LJIIL(textView5, UtilityKotlinExtentionsKt.LJIIJ(2));
        }
        LikeEggProgressBar likeEggProgressBar5 = this.a;
        if (likeEggProgressBar5 != null) {
            likeEggProgressBar5.setProgress(0);
        }
        LikeEggProgressBar likeEggProgressBar6 = this.a;
        if (likeEggProgressBar6 != null) {
            likeEggProgressBar6.setProgressBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33BA0021"));
        }
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0ru8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJ(c268590AXu);
            }
        }, c268590AXu.i);
    }
}
