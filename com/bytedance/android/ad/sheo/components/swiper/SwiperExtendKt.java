package com.bytedance.android.ad.sheo.components.swiper;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.android.ad.sheo.SHEngine;
import com.bytedance.android.ad.sheo.components.swiper.SwiperExtendKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class SwiperExtendKt {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SHSwiperDirection.values().length];
            try {
                iArr[SHSwiperDirection.Horizontal.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.sheo.com7.swiper.SwiperExtendKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[SHSwiperDirection.HorizontalReverse.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.ad.sheo.com7.swiper.SwiperExtendKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[SHSwiperDirection.Vertical.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.ad.sheo.com7.swiper.SwiperExtendKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[SHSwiperDirection.VerticalReverse.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.a.ad.sheo.com7.swiper.SwiperExtendKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void setCurrentItem$lambda$0(SHEngine engine, Ref.IntRef previousValue, ViewPager2 this_setCurrentItem, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(engine, "$engine");
        Intrinsics.checkNotNullParameter(previousValue, "$previousValue");
        Intrinsics.checkNotNullParameter(this_setCurrentItem, "$this_setCurrentItem");
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        if (engine.isDestroyed()) {
            return;
        }
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        this_setCurrentItem.fakeDragBy(iIntValue - previousValue.element);
        previousValue.element = iIntValue;
    }

    public static final void setCurrentItem(final ViewPager2 viewPager2, int i, long j, SHSwiperDirection direction, final SHEngine engine, TimeInterpolator interpolator) {
        int itemCount;
        ValueAnimator valueAnimatorOfInt;
        Intrinsics.checkNotNullParameter(viewPager2, "<this>");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        if (!engine.isDestroyed() && i >= 0) {
            int i2 = i + 1;
            RecyclerView.Adapter adapter = viewPager2.getAdapter();
            if (adapter != null) {
                itemCount = adapter.getItemCount();
            } else {
                itemCount = UserPublishActiveness.INVALID_VALUE;
            }
            if (i2 <= itemCount) {
                int i3 = WhenMappings.$EnumSwitchMapping$0[direction.ordinal()];
                if (i3 != 1 && i3 != 2) {
                    if (i3 != 3 && i3 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    valueAnimatorOfInt = ValueAnimator.ofInt(0, viewPager2.getHeight() * (viewPager2.getCurrentItem() - i));
                } else {
                    valueAnimatorOfInt = ValueAnimator.ofInt(0, viewPager2.getWidth() * (viewPager2.getCurrentItem() - i));
                }
                final Ref.IntRef intRef = new Ref.IntRef();
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.18mY
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        SwiperExtendKt.setCurrentItem$lambda$0(engine, intRef, viewPager2, valueAnimator);
                    }
                });
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: com.bytedance.android.ad.sheo.components.swiper.SwiperExtendKt.setCurrentItem.2
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (engine.isDestroyed()) {
                            return;
                        }
                        viewPager2.endFakeDrag();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (engine.isDestroyed()) {
                            return;
                        }
                        viewPager2.beginFakeDrag();
                    }
                });
                valueAnimatorOfInt.setInterpolator(interpolator);
                valueAnimatorOfInt.setDuration(j);
                valueAnimatorOfInt.start();
            }
        }
    }
}
