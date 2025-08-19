package Y;

import X.C1606290rnE;
import X.C1606310rnG;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextSwitcher;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.incentiveinfo.viewholder.DouPlusHolder;
import com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public class AUListenerS170S0300000_32 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS170S0300000_32 aUListenerS170S0300000_32, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<unused var>");
        Object animatedValue = ((ValueAnimator) aUListenerS170S0300000_32.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = ((DouPlusHolder) aUListenerS170S0300000_32.l1).LJIIJJI;
        if (viewGroup != null) {
            Ref.IntRef intRef = (Ref.IntRef) aUListenerS170S0300000_32.l2;
            float f = 52;
            if (intRef.element > UtilityKotlinExtentionsKt.LJIIIZ(f)) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                layoutParams.width = ((int) ((intRef.element - UtilityKotlinExtentionsKt.LJIIIZ(f)) * fFloatValue)) + ((int) UtilityKotlinExtentionsKt.LJIIIZ(f));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
            }
        }
        RelativeLayout relativeLayout = ((DouPlusHolder) aUListenerS170S0300000_32.l1).LJIJI;
        if (relativeLayout != null) {
            Ref.IntRef intRef2 = (Ref.IntRef) aUListenerS170S0300000_32.l2;
            float f2 = 52;
            if (intRef2.element > UtilityKotlinExtentionsKt.LJIIIZ(f2)) {
                ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
                layoutParams2.width = (int) ((intRef2.element - UtilityKotlinExtentionsKt.LJIIIZ(f2)) * (1 - fFloatValue));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, layoutParams2);
            }
        }
        DouPlusHolder douPlusHolder = (DouPlusHolder) aUListenerS170S0300000_32.l1;
        douPlusHolder.LJIILJJIL(1 - fFloatValue, douPlusHolder.LJIJI);
        DouPlusHolder douPlusHolder2 = (DouPlusHolder) aUListenerS170S0300000_32.l1;
        float f3 = 3 * fFloatValue;
        douPlusHolder2.LJIILJJIL(f3, douPlusHolder2.LJIILLIIL);
        TextSwitcher textSwitcher = ((DouPlusHolder) aUListenerS170S0300000_32.l1).LJIILL;
        if (textSwitcher != null) {
            textSwitcher.setAlpha(f3);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS170S0300000_32 aUListenerS170S0300000_32, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<unused var>");
        Object animatedValue = ((ValueAnimator) aUListenerS170S0300000_32.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = ((RoomIndicatorHolder) aUListenerS170S0300000_32.l1).LJIIL;
        if (viewGroup != null) {
            Ref.IntRef intRef = (Ref.IntRef) aUListenerS170S0300000_32.l2;
            float f = 52;
            if (intRef.element > UtilityKotlinExtentionsKt.LJIIIZ(f)) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                layoutParams.width = ((int) ((intRef.element - UtilityKotlinExtentionsKt.LJIIIZ(f)) * fFloatValue)) + ((int) UtilityKotlinExtentionsKt.LJIIIZ(f));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
            }
        }
        RelativeLayout relativeLayout = ((RoomIndicatorHolder) aUListenerS170S0300000_32.l1).LJJIIJZLJL;
        if (relativeLayout != null) {
            Ref.IntRef intRef2 = (Ref.IntRef) aUListenerS170S0300000_32.l2;
            float f2 = 52;
            if (intRef2.element > UtilityKotlinExtentionsKt.LJIIIZ(f2)) {
                ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
                layoutParams2.width = (int) ((intRef2.element - UtilityKotlinExtentionsKt.LJIIIZ(f2)) * (1 - fFloatValue));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, layoutParams2);
            }
        }
        RoomIndicatorHolder.LJIIZILJ(1 - fFloatValue, ((RoomIndicatorHolder) aUListenerS170S0300000_32.l1).LJJIIJZLJL);
        TextSwitcher textSwitcher = ((RoomIndicatorHolder) aUListenerS170S0300000_32.l1).LJIIZILJ;
        if (textSwitcher != null) {
            textSwitcher.setAlpha(3 * fFloatValue);
        }
        int i = C1606290rnE.LIZ[((RoomIndicatorHolder) aUListenerS170S0300000_32.l1).LJJIIJ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                RoomIndicatorHolder.LJIIZILJ(3 * fFloatValue, ((RoomIndicatorHolder) aUListenerS170S0300000_32.l1).LJIJJ);
                return;
            } else {
                RoomIndicatorHolder.LJIIZILJ(3 * fFloatValue, ((RoomIndicatorHolder) aUListenerS170S0300000_32.l1).LJIJI);
                return;
            }
        }
        RoomIndicatorHolder.LJIIZILJ(3 * fFloatValue, ((RoomIndicatorHolder) aUListenerS170S0300000_32.l1).LJIJJ);
    }

    public static final void onAnimationUpdate$2(AUListenerS170S0300000_32 aUListenerS170S0300000_32, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<unused var>");
        Object animatedValue = ((ValueAnimator) aUListenerS170S0300000_32.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = ((RoomIndicatorHolder) aUListenerS170S0300000_32.l1).LJIIL;
        if (viewGroup != null) {
            Ref.IntRef intRef = (Ref.IntRef) aUListenerS170S0300000_32.l2;
            float f = 52;
            if (intRef.element > UtilityKotlinExtentionsKt.LJIIIZ(f)) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                layoutParams.width = ((int) ((intRef.element - UtilityKotlinExtentionsKt.LJIIIZ(f)) * fFloatValue)) + ((int) UtilityKotlinExtentionsKt.LJIIIZ(f));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
            }
        }
        RelativeLayout relativeLayout = ((RoomIndicatorHolder) aUListenerS170S0300000_32.l1).LJJIIJZLJL;
        if (relativeLayout != null) {
            Ref.IntRef intRef2 = (Ref.IntRef) aUListenerS170S0300000_32.l2;
            float f2 = 52;
            if (intRef2.element > UtilityKotlinExtentionsKt.LJIIIZ(f2)) {
                ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
                layoutParams2.width = ((int) ((intRef2.element - UtilityKotlinExtentionsKt.LJIIIZ(f2)) * (1 - fFloatValue))) + 1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, layoutParams2);
            }
        }
        TextSwitcher textSwitcher = ((RoomIndicatorHolder) aUListenerS170S0300000_32.l1).LJIIZILJ;
        if (textSwitcher != null) {
            textSwitcher.setAlpha(3 * fFloatValue);
        }
        int i = C1606310rnG.LIZ[((RoomIndicatorHolder) aUListenerS170S0300000_32.l1).LJJIIJ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                RoomIndicatorHolder.LJIIZILJ(3 * fFloatValue, ((RoomIndicatorHolder) aUListenerS170S0300000_32.l1).LJIJJ);
                return;
            } else {
                RoomIndicatorHolder.LJIIZILJ(3 * fFloatValue, ((RoomIndicatorHolder) aUListenerS170S0300000_32.l1).LJIJI);
                return;
            }
        }
        RoomIndicatorHolder.LJIIZILJ(3 * fFloatValue, ((RoomIndicatorHolder) aUListenerS170S0300000_32.l1).LJIJJ);
    }

    public static final void onAnimationUpdate$3(AUListenerS170S0300000_32 aUListenerS170S0300000_32, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<unused var>");
        Object animatedValue = ((ValueAnimator) aUListenerS170S0300000_32.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = ((DouPlusHolder) aUListenerS170S0300000_32.l1).LJIIJJI;
        if (viewGroup != null) {
            Ref.IntRef intRef = (Ref.IntRef) aUListenerS170S0300000_32.l2;
            float f = 52;
            if (intRef.element > UtilityKotlinExtentionsKt.LJIIIZ(f)) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                layoutParams.width = ((int) ((intRef.element - UtilityKotlinExtentionsKt.LJIIIZ(f)) * fFloatValue)) + ((int) UtilityKotlinExtentionsKt.LJIIIZ(f));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
            }
        }
        RelativeLayout relativeLayout = ((DouPlusHolder) aUListenerS170S0300000_32.l1).LJIJI;
        if (relativeLayout != null) {
            Ref.IntRef intRef2 = (Ref.IntRef) aUListenerS170S0300000_32.l2;
            float f2 = 52;
            if (intRef2.element > UtilityKotlinExtentionsKt.LJIIIZ(f2)) {
                ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
                layoutParams2.width = ((int) ((intRef2.element - UtilityKotlinExtentionsKt.LJIIIZ(f2)) * (1 - fFloatValue))) + 1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, layoutParams2);
            }
        }
        DouPlusHolder douPlusHolder = (DouPlusHolder) aUListenerS170S0300000_32.l1;
        float f3 = 3 * fFloatValue;
        douPlusHolder.LJIILJJIL(f3, douPlusHolder.LJIILLIIL);
        TextSwitcher textSwitcher = ((DouPlusHolder) aUListenerS170S0300000_32.l1).LJIILL;
        if (textSwitcher != null) {
            textSwitcher.setAlpha(f3);
        }
    }

    public AUListenerS170S0300000_32(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
