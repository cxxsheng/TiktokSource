package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.anchor.framework.base.AnchorDescTextView;
import com.ss.android.ugc.aweme.feed.anchor.framework.util.animation.ModuleTypeEnum;
import com.ss.android.ugc.aweme.feed.anchor.framework.util.animation.StrategyTypeEnum;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.19fr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21640419fr extends AbstractC21640019fn {
    public final ModuleTypeEnum LJ = ModuleTypeEnum.Suffix;
    public final long LJFF = 240;
    public final long LJI = 160;
    public boolean LJII;

    @Override // X.AbstractC21640019fn
    public final long LIZIZ() {
        return this.LJFF;
    }

    @Override // X.AbstractC21640019fn
    public final ModuleTypeEnum LIZJ() {
        return this.LJ;
    }

    @Override // X.AbstractC21640019fn
    public final void LJI() {
        super.LJI();
        this.LJII = false;
    }

    @Override // X.AbstractC21640019fn
    public final void LIZLLL(View view, View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        C21641119fy c21641119fy = this.LIZ;
        if (c21641119fy != null && c21641119fy.LIZIZ && c21641119fy.LIZJ != StrategyTypeEnum.NUll && view != null) {
            C21640219fp.LIZJ(8, view);
            C21641219fz.LIZ("SuffixModule suffixView gone");
        }
    }

    @Override // X.AbstractC21640019fn
    public final void LJ(final View view, final View view2, long j, final View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        if (views.length < 2) {
            return;
        }
        final View view3 = views[0];
        final View view4 = views[1];
        if (view != null && view2 != null && view3 != null && view4 != null) {
            this.LIZIZ = new Runnable() { // from class: X.19fs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TextView textView;
                    TextView textView2;
                    CharSequence text;
                    View view5;
                    int iMeasureText;
                    TextPaint paint;
                    AnchorDescTextView anchorDescTextView;
                    View view6 = view3;
                    CharSequence text2 = null;
                    TextView textView3 = null;
                    text2 = null;
                    if ((view6 instanceof TextView) && (textView2 = (TextView) view6) != null && (text = textView2.getText()) != null && !StringsKt__StringsKt.isBlank(text)) {
                        if (view2.getVisibility() == 0) {
                            C21641219fz.LJ("SuffixModule suffixView.isVisible return");
                            return;
                        }
                        View view7 = view4;
                        if ((view7 instanceof AnchorDescTextView) && (anchorDescTextView = (AnchorDescTextView) view7) != null && anchorDescTextView.getHasEllipsisListener() && this.LJII) {
                            C21641219fz.LJ("SuffixModule descSuffixStrategySuffixGone return");
                            return;
                        }
                        final C21640419fr c21640419fr = this;
                        final View rootView = view;
                        final View childModuleView = view2;
                        View[] viewArr = views;
                        View[] views2 = (View[]) Arrays.copyOf(viewArr, viewArr.length);
                        c21640419fr.getClass();
                        Intrinsics.checkNotNullParameter(rootView, "rootView");
                        Intrinsics.checkNotNullParameter(childModuleView, "childModuleView");
                        Intrinsics.checkNotNullParameter(views2, "views");
                        if (views2.length > 1) {
                            view5 = views2[0];
                        } else {
                            view5 = null;
                        }
                        if (view5 instanceof TextView) {
                            textView3 = (TextView) view5;
                        }
                        final int measuredWidth = rootView.getMeasuredWidth();
                        if (textView3 != null && (paint = textView3.getPaint()) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append((char) 183);
                            sb.append((Object) textView3.getText());
                            iMeasureText = (int) paint.measureText(StringBuilderCache.release(sb));
                        } else {
                            iMeasureText = 0;
                        }
                        final int iRoundToInt = iMeasureText + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("suffix startWidth = ");
                        sb2.append(measuredWidth);
                        sb2.append(",widthDis = ");
                        sb2.append(iRoundToInt);
                        C21641219fz.LIZLLL("FeedAnchorSuffixModule", StringBuilderCache.release(sb2));
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setDuration(c21640419fr.LJFF);
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.19g2
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator animation) {
                                int i;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                float animatedFraction = animation.getAnimatedFraction();
                                View view8 = rootView;
                                View view9 = childModuleView;
                                int i2 = measuredWidth;
                                int i3 = iRoundToInt;
                                if (animatedFraction == 1.0f) {
                                    C21640219fp.LIZJ(0, view9);
                                    i = -2;
                                } else {
                                    i = (int) (i2 + (i3 * animatedFraction));
                                }
                                view8.getLayoutParams().width = i;
                                view8.requestLayout();
                            }
                        });
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(childModuleView, "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat.setDuration(c21640419fr.LJI);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playSequentially(valueAnimatorOfFloat, objectAnimatorOfFloat);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.19g3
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
                                c21640419fr.LJII(animation);
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                childModuleView.setAlpha(0.0f);
                                c21640419fr.LJIIIIZZ(animation);
                            }
                        });
                        c21640419fr.LIZJ = animatorSet;
                        Animator animator = this.LIZJ;
                        if (animator != null) {
                            animator.start();
                            return;
                        }
                        return;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("SuffixModule ");
                    View view8 = view3;
                    if ((view8 instanceof TextView) && (textView = (TextView) view8) != null) {
                        text2 = textView.getText();
                    }
                    sb3.append((Object) text2);
                    sb3.append(" return");
                    C21641219fz.LJ(StringBuilderCache.release(sb3));
                }
            };
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SuffixModule start delay ");
            sb.append(j);
            sb.append(" @");
            sb.append(this.LIZIZ);
            C21641219fz.LIZ(StringBuilderCache.release(sb));
            TimonTransmit.android_view_View_postDelayed(view, this.LIZIZ, j);
        }
    }
}
