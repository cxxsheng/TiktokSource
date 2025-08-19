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
import com.bytedance.locallife.tempo2.view.TempoFrameLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0ykf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1873780ykf extends TempoFrameLayout {
    public final RunnableC1399240mPH a;
    public Function1<? super Map<String, ? extends Object>, Unit> b;
    public Function1<? super Map<String, ? extends Object>, Unit> c;
    public Function1<? super Map<String, ? extends Object>, Unit> d;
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

    public final Function1<Map<String, ? extends Object>, Unit> getOnScroll() {
        return this.d;
    }

    public final Function1<Map<String, ? extends Object>, Unit> getOnScrollEnd() {
        return this.c;
    }

    public final Function1<Map<String, ? extends Object>, Unit> getOnScrollStart() {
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

    public final void setOnScroll(Function1<? super Map<String, ? extends Object>, Unit> function1) {
        this.d = function1;
    }

    public final void setOnScrollEnd(Function1<? super Map<String, ? extends Object>, Unit> function1) {
        this.c = function1;
    }

    public final void setOnScrollStart(Function1<? super Map<String, ? extends Object>, Unit> function1) {
        this.b = function1;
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
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0mPH] */
    public C1873780ykf(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Runnable() { // from class: X.0mPH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int width;
                if (this.a.isShown()) {
                    C1873780ykf c1873780ykf = this.a;
                    final ViewPager2 viewPager2 = c1873780ykf.getViewPager2();
                    int currentItem = this.a.getViewPager2().getCurrentItem() + 1;
                    long duration = this.a.getDuration();
                    AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
                    if (viewPager2.getOrientation() == 1) {
                        width = viewPager2.getHeight();
                    } else {
                        width = viewPager2.getWidth();
                    }
                    c1873780ykf.getClass();
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, width * (currentItem - viewPager2.getCurrentItem()));
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS218S0200000_20(viewPager2, new Ref.IntRef(), 9));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0mOT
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
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            viewPager2.endFakeDrag();
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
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
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.0ykg
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i) {
                Function1<Map<String, ? extends Object>, Unit> onScrollStart;
                super.onPageScrollStateChanged(i);
                if (i != 0) {
                    if (i == 1 && (onScrollStart = this.a.getOnScrollStart()) != null) {
                        onScrollStart.invoke(null);
                        return;
                    }
                    return;
                }
                Function1<Map<String, ? extends Object>, Unit> onScrollEnd = this.a.getOnScrollEnd();
                if (onScrollEnd == null) {
                    return;
                }
                onScrollEnd.invoke(null);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrolled(int i, float f, int i2) {
                super.onPageScrolled(i, f, i2);
                if (f > 0.5d) {
                    i++;
                }
                this.a.g = Integer.valueOf(i);
                Function1<Map<String, ? extends Object>, Unit> onScroll = this.a.getOnScroll();
                if (onScroll != null) {
                    onScroll.invoke(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("currentIndex", Integer.valueOf(i))));
                }
            }
        });
        addView(viewPager2);
        this.i = viewPager2;
    }

    @Override // com.bytedance.locallife.tempo2.view.TempoFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.v.hol.SwiperContainerView", "com_bytedance_locallife_tempo2_view_holder_SwiperContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
