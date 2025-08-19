package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.reflect.Field;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0SBh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C721380SBh {
    public final ViewPager LIZ;
    public ValueAnimator LIZIZ;

    public final void LIZ() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, this.LIZ.getWidth() - this.LIZ.getPaddingLeft());
        this.LIZIZ = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0SBi
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (this.a.LIZ.isFakeDragging()) {
                        this.a.LIZ.endFakeDrag();
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (this.a.LIZ.isFakeDragging()) {
                        this.a.LIZ.endFakeDrag();
                    }
                }
            });
        }
        ValueAnimator valueAnimator = this.LIZIZ;
        if (valueAnimator != null) {
            valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        ValueAnimator valueAnimator2 = this.LIZIZ;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0WqA
                public int a;
                public final /* synthetic */ boolean c = true;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator animation) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    PagerAdapter adapter = this.b.LIZ.getAdapter();
                    if (adapter != null && adapter.getCount() > 0) {
                        Object animatedValue = animation.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue = ((Integer) animatedValue).intValue();
                        int i = iIntValue - this.a;
                        this.a = iIntValue;
                        if (this.b.LIZ.isFakeDragging()) {
                            Field declaredField = this.b.LIZ.getClass().getDeclaredField("mItems");
                            int i2 = 1;
                            declaredField.setAccessible(true);
                            Intrinsics.checkNotNull(declaredField.get(this.b.LIZ), "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                            C721380SBh c721380SBh = this.b;
                            boolean z = this.c;
                            if (!((List) r3).isEmpty()) {
                                ViewPager viewPager = c721380SBh.LIZ;
                                if (z) {
                                    i2 = -1;
                                }
                                viewPager.fakeDragBy(i * i2);
                            }
                        }
                    }
                }
            });
        }
        ValueAnimator valueAnimator3 = this.LIZIZ;
        if (valueAnimator3 != null) {
            valueAnimator3.setDuration(700L);
        }
        this.LIZ.beginFakeDrag();
        ValueAnimator valueAnimator4 = this.LIZIZ;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    public C721380SBh(ViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.LIZ = viewPager;
    }
}
