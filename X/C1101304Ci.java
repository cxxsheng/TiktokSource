package X;

import Y.AUListenerS161S0300000_1;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.UgLargeFontServiceDefaultImpl;
import com.ss.android.ugc.aweme.ug_common.flip.FlipNumberView;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.04Ci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1101304Ci extends AbstractC1130440fPj {
    public View c;
    public View d;
    public DuxTextView e;
    public FlipNumberView f;
    public FlipNumberView g;

    public static boolean LJJJZ() {
        IUgLargeFontService.LIZ.getClass();
        IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
        if (iUgLargeFontServiceLIZ != null && iUgLargeFontServiceLIZ.pendantScale() > 1.0f) {
            return true;
        }
        return false;
    }

    public final void LJJLIIJ(Pair<Integer, Integer> pair) {
        ViewGroup.LayoutParams layoutParams;
        int i;
        View view = this.d;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.width = pair.getFirst().intValue();
            if (LJJJZ()) {
                i = 20;
            } else {
                i = 18;
            }
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            View view2 = this.d;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
        }
    }

    public static Pair LJJIJL(View view) {
        int measuredWidth;
        if (view != null) {
            UIExtKt.LJ(view);
        }
        int measuredHeight = 0;
        if (view != null) {
            measuredWidth = view.getMeasuredWidth();
            measuredHeight = view.getMeasuredHeight();
        } else {
            measuredWidth = 0;
        }
        float f = 8;
        return new Pair(Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(measuredWidth + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), Integer.valueOf(measuredHeight + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
    }

    @Override // X.AbstractC1130440fPj
    public final View LIZLLL(ViewGroup parentView) throws Throwable {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DuxTextView duxTextView;
        FlipNumberView flipNumberView;
        int i2;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        if (LJJJZ()) {
            i = R.layout.__res_0x7f0d01b1;
        } else {
            i = R.layout.__res_0x7f0d01b0;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parentView.getContext()), i, parentView, false);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        FlipNumberView flipNumberView2 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.c2y);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.c;
        if (view != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jx8);
        } else {
            duxTextView = null;
        }
        this.e = duxTextView;
        View view2 = this.c;
        if (view2 != null) {
            flipNumberView = (FlipNumberView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.bg6);
        } else {
            flipNumberView = null;
        }
        this.f = flipNumberView;
        View view3 = this.c;
        if (view3 != null) {
            flipNumberView2 = (FlipNumberView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.bg7);
        }
        this.g = flipNumberView2;
        Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#701400"));
        if (LJJJZ()) {
            i2 = 13;
        } else {
            i2 = 11;
        }
        C10882047h c10882047h = new C10882047h(numValueOf, Float.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Typeface.DEFAULT_BOLD);
        FlipNumberView flipNumberView3 = this.f;
        if (flipNumberView3 != null) {
            flipNumberView3.setTextAttr(c10882047h);
        }
        FlipNumberView flipNumberView4 = this.g;
        if (flipNumberView4 != null) {
            flipNumberView4.setTextAttr(c10882047h);
        }
        View view4 = this.c;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        return this.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1101304Ci(ViewGroup container, InterfaceC1136760fZv bCtx) {
        super(container, bCtx);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(bCtx, "bCtx");
    }

    public final void LJJLJ(final View view, final View view2, final Function0<Unit> function0) {
        Pair pairLJJIJL = LJJIJL(view);
        Pair pairLJJIJL2 = LJJIJL(view2);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(167L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 338));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03Yh
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view3 = view;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                View view4 = view;
                if (view4 != null) {
                    view4.setAlpha(1.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view3 = view;
                if (view3 != null) {
                    view3.setAlpha(1.0f);
                }
                View view4 = view;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setStartDelay(167L);
        valueAnimatorOfFloat2.setDuration(167L);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1(view2, 337));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.03Yg
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view3 = view2;
                if (view3 != null) {
                    view3.setAlpha(1.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view3 = view2;
                if (view3 != null) {
                    view3.setAlpha(0.0f);
                }
                View view4 = view2;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.setDuration(334L);
        valueAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS161S0300000_1(pairLJJIJL, pairLJJIJL2, this, 5));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03Zr
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        animatorSet.start();
    }
}
