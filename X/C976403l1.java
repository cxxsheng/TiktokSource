package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.ui.shareim.holder.HeaderViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.03l1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C976403l1 {
    public static final InterpolatorC836940Wld LIZ = new InterpolatorC836940Wld(0.46f, 0.0f, 0.18f, 1.0f);
    public static AnimatorSet LIZIZ = new AnimatorSet();

    public static void LIZ(List list) {
        AnimatorSet animatorSet = new AnimatorSet();
        LIZIZ = animatorSet;
        animatorSet.setInterpolator(LIZ);
        LIZIZ.setDuration(200L);
        LIZIZ.playTogether(list);
        LIZIZ.start();
    }

    public static Animator LIZIZ(final HeaderViewHolder headerViewHolder) {
        View view;
        Object parent = headerViewHolder.itemView.getParent();
        if ((parent instanceof View) && (view = (View) parent) != null) {
            int measuredHeight = headerViewHolder.itemView.getMeasuredHeight();
            headerViewHolder.itemView.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight2 = headerViewHolder.itemView.getMeasuredHeight();
            final View itemView = headerViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(measuredHeight, measuredHeight2);
            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(itemView) { // from class: X.03Xz
                public final View a;

                {
                    Intrinsics.checkNotNullParameter(itemView, "view");
                    this.a = itemView;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                    Object animatedValue = animation.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                    layoutParams.height = ((Integer) animatedValue).intValue();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams);
                }
            });
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter(headerViewHolder) { // from class: X.03l3
                public DelegateAnimatorListener _d_p;
                public final C1065603zP a;

                {
                    Intrinsics.checkNotNullParameter(headerViewHolder, "viewHolder");
                    this.a = headerViewHolder;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    this.a.setIsRecyclable(true);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    this.a.setIsRecyclable(true);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    this.a.setIsRecyclable(false);
                }
            });
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter(headerViewHolder) { // from class: X.03l2
                public DelegateAnimatorListener _d_p;
                public final C1065603zP a;
                public final int b;
                public final int c;

                {
                    Intrinsics.checkNotNullParameter(headerViewHolder, "viewHolder");
                    this.a = headerViewHolder;
                    this.b = -1;
                    this.c = -2;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    View view2 = this.a.itemView;
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = this.c;
                        layoutParams.width = this.b;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                    }
                }
            });
            return valueAnimatorOfInt;
        }
        throw new IllegalStateException("Cannot animate the layout of a view that has no parent");
    }
}
