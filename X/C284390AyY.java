package X;

import Y.AUListenerS193S0100000_6;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0AyY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284390AyY {
    public static final /* synthetic */ int LIZ = 0;

    public static Animator LIZ(final View borderView) {
        Intrinsics.checkNotNullParameter(borderView, "borderView");
        Context contextApplicationContext = C280950At0.LIZ().applicationContext();
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextApplicationContext, R.color.__res_0x7f0623af);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextApplicationContext, R.color.__res_0x7f0623b8);
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
        valueAnimator.setEvaluator(new TypeEvaluator() { // from class: X.06sU
            @Override // android.animation.TypeEvaluator
            public final Object evaluate(float f, Object obj, Object obj2) {
                int iIntValue = ((Integer) obj).intValue();
                float f2 = ((iIntValue >> 24) & 255) / 255.0f;
                float f3 = ((iIntValue >> 16) & 255) / 255.0f;
                float f4 = ((iIntValue >> 8) & 255) / 255.0f;
                float f5 = (iIntValue & 255) / 255.0f;
                int iIntValue2 = ((Integer) obj2).intValue();
                float fPow = (float) Math.pow(f3, 2.2d);
                float fPow2 = (float) Math.pow(f4, 2.2d);
                float fPow3 = (float) Math.pow(f5, 2.2d);
                float fPow4 = (float) Math.pow(((iIntValue2 >> 16) & 255) / 255.0f, 2.2d);
                float f6 = f2 + (((((iIntValue2 >> 24) & 255) / 255.0f) - f2) * f);
                float fPow5 = fPow2 + ((((float) Math.pow(((iIntValue2 >> 8) & 255) / 255.0f, 2.2d)) - fPow2) * f);
                float fPow6 = fPow3 + (f * (((float) Math.pow((iIntValue2 & 255) / 255.0f, 2.2d)) - fPow3));
                return Integer.valueOf((Math.round(((float) Math.pow(fPow + ((fPow4 - fPow) * f), 0.45454545454545453d)) * 255.0f) << 16) | (Math.round(f6 * 255.0f) << 24) | (Math.round(((float) Math.pow(fPow5, 0.45454545454545453d)) * 255.0f) << 8) | Math.round(((float) Math.pow(fPow6, 0.45454545454545453d)) * 255.0f));
            }
        });
        valueAnimator.setInterpolator(new LinearInterpolator());
        valueAnimator.setDuration(1000L);
        valueAnimator.setRepeatCount(-1);
        valueAnimator.setRepeatMode(2);
        valueAnimator.addUpdateListener(new AUListenerS193S0100000_6(borderView, 25));
        TimonTransmit.android_animation_Animator_addListener(valueAnimator, new AnimatorListenerAdapter() { // from class: X.0At8
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C284390AyY.LIZIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, borderView);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C284390AyY.LIZIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, borderView);
            }
        });
        return valueAnimator;
    }

    public static void LIZIZ(int i, View view) {
        Context contextApplicationContext = C280950At0.LIZ().applicationContext();
        Drawable drawable = contextApplicationContext.getResources().getDrawable(R.drawable.__res_0x7f086e7b);
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNull(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) drawableMutate;
        gradientDrawable.setStroke((int) ((contextApplicationContext.getApplicationContext().getResources().getDisplayMetrics().density * 1) + 0.5f), i);
        view.setBackgroundDrawable(gradientDrawable);
    }
}
