package X;

import Y.AUListenerS218S0200000_20;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.evil.view.EvilFrameLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0ykZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1873720ykZ extends EvilFrameLayout {
    public final RunnableC1399230mPG a;
    public Function0<Unit> b;
    public Function0<Unit> c;
    public Function0<Unit> d;
    public long e;
    public long f;
    public Integer g;
    public boolean h;
    public final ViewPager2 i;

    public final boolean getAutoplay() {
        return this.h;
    }

    public final long getDuration() {
        return this.e;
    }

    public final long getInterval() {
        return this.f;
    }

    public final Function0<Unit> getOnScroll() {
        return this.d;
    }

    public final Function0<Unit> getOnScrollEnd() {
        return this.c;
    }

    public final Function0<Unit> getOnScrollStart() {
        return this.b;
    }

    public final ViewPager2 getViewPager2() {
        return this.i;
    }

    public final int getViewPageCurrentIndex() {
        Integer num = this.g;
        if (num != null) {
            return num.intValue();
        }
        return this.i.getCurrentItem();
    }

    public final void setDuration(long j) {
        this.e = j;
    }

    public final void setInterval(long j) {
        this.f = j;
    }

    public final void setOnScroll(Function0<Unit> function0) {
        this.d = function0;
    }

    public final void setOnScrollEnd(Function0<Unit> function0) {
        this.c = function0;
    }

    public final void setOnScrollStart(Function0<Unit> function0) {
        this.b = function0;
    }

    public final void setAutoplay(boolean z) {
        if (z) {
            TimonTransmit.android_view_View_removeCallbacks(this.i, this.a);
            TimonTransmit.android_view_View_postDelayed(this.i, this.a, this.f);
        } else {
            TimonTransmit.android_view_View_removeCallbacks(this.i, this.a);
        }
        this.h = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0mPG] */
    public C1873720ykZ(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Runnable() { // from class: X.0mPG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int width;
                if (this.a.isShown()) {
                    C1873720ykZ c1873720ykZ = this.a;
                    final ViewPager2 viewPager2 = c1873720ykZ.getViewPager2();
                    int currentItem = this.a.getViewPager2().getCurrentItem() + 1;
                    long duration = this.a.getDuration();
                    AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
                    if (viewPager2.getOrientation() == 1) {
                        width = viewPager2.getHeight();
                    } else {
                        width = viewPager2.getWidth();
                    }
                    c1873720ykZ.getClass();
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, width * (currentItem - viewPager2.getCurrentItem()));
                    Ref.IntRef intRef = new Ref.IntRef();
                    intRef.element = 0;
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS218S0200000_20(viewPager2, intRef, 8));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0mOU
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            viewPager2.endFakeDrag();
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            viewPager2.beginFakeDrag();
                        }
                    });
                    valueAnimatorOfInt.setInterpolator(accelerateDecelerateInterpolator);
                    valueAnimatorOfInt.setDuration(duration);
                    valueAnimatorOfInt.start();
                }
                TimonTransmit.android_view_View_postDelayed(this.a.getViewPager2(), this, this.a.getInterval());
            }
        };
        this.e = 250L;
        this.f = 5000L;
        ViewPager2 viewPager2 = new ViewPager2(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewPager2, new FrameLayout.LayoutParams(-1, -1));
        viewPager2.setUserInputEnabled(false);
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.0yka
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i) {
                Function0<Unit> onScrollEnd;
                super.onPageScrollStateChanged(i);
                if (i == 1) {
                    Function0<Unit> onScrollStart = this.a.getOnScrollStart();
                    if (onScrollStart != null) {
                        onScrollStart.invoke();
                        return;
                    }
                    return;
                }
                if (i != 0 || (onScrollEnd = this.a.getOnScrollEnd()) == null) {
                    return;
                }
                onScrollEnd.invoke();
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrolled(int i, float f, int i2) {
                Integer numValueOf;
                super.onPageScrolled(i, f, i2);
                C1873720ykZ c1873720ykZ = this.a;
                if (f <= 0.5d) {
                    numValueOf = Integer.valueOf(i);
                } else {
                    numValueOf = Integer.valueOf(i + 1);
                }
                c1873720ykZ.g = numValueOf;
                Function0<Unit> onScroll = this.a.getOnScroll();
                if (onScroll != null) {
                    onScroll.invoke();
                }
            }
        });
        addView(viewPager2);
        this.i = viewPager2;
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.view.EvilFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.v.hol.SwiperContainerView", "com_bytedance_ies_ugc_aweme_evil_view_holder_SwiperContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
