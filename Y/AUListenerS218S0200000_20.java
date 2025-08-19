package Y;

import X.C0XO3;
import X.C0XO4;
import X.C10930049d;
import X.C1606020rmn;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import androidx.core.view.MotionEventCompat;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.incentiveinfo.viewholder.DouPlusHolder;
import com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder;
import com.bytedance.android.livesdk.chatroom.brightness.LiveBrightnessService;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.live.photoviewer.ZoomableControllerImp;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.rate.ui.PoiRateDialog;
import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.liveanim.LiveAnimatorManager;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes14.dex */
public class AUListenerS218S0200000_20 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;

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
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
            case 5:
                onAnimationUpdate$5(this, valueAnimator);
                break;
            case 6:
                onAnimationUpdate$6(this, valueAnimator);
                break;
            case 7:
                onAnimationUpdate$7(this, valueAnimator);
                break;
            case 8:
                onAnimationUpdate$8(this, valueAnimator);
                break;
            case 9:
                onAnimationUpdate$9(this, valueAnimator);
                break;
            case 10:
                onAnimationUpdate$10(this, valueAnimator);
                break;
            case 11:
                onAnimationUpdate$11(this, valueAnimator);
                break;
            case 12:
                onAnimationUpdate$12(this, valueAnimator);
                break;
            case 13:
                onAnimationUpdate$13(this, valueAnimator);
                break;
            case 14:
                onAnimationUpdate$14(this, valueAnimator);
                break;
            case 15:
                onAnimationUpdate$15(this, valueAnimator);
                break;
            case 16:
                onAnimationUpdate$16(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onAnimationUpdate$17(this, valueAnimator);
                break;
            case 18:
                onAnimationUpdate$18(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS218S0200000_20 aUListenerS218S0200000_20, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<unused var>");
        Object animatedValue = ((ValueAnimator) aUListenerS218S0200000_20.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = ((C1606020rmn) aUListenerS218S0200000_20.l1).LJIILLIIL;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.width = (int) (UtilityKotlinExtentionsKt.LJIIIZ(52) * fFloatValue);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS218S0200000_20 aUListenerS218S0200000_20, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<unused var>");
        Object animatedValue = ((ValueAnimator) aUListenerS218S0200000_20.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = ((RoomIndicatorHolder) aUListenerS218S0200000_20.l1).LJIIL;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.width = (int) (UtilityKotlinExtentionsKt.LJIIIZ(52) * fFloatValue);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
        }
    }

    public static final void onAnimationUpdate$10(AUListenerS218S0200000_20 aUListenerS218S0200000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Drawable drawable = (Drawable) aUListenerS218S0200000_20.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        drawable.setAlpha(((Integer) animatedValue).intValue());
        ((View) aUListenerS218S0200000_20.l1).invalidate();
    }

    public static final void onAnimationUpdate$11(AUListenerS218S0200000_20 aUListenerS218S0200000_20, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ((ViewPager2) aUListenerS218S0200000_20.l1).fakeDragBy(-(iIntValue - ((Ref.IntRef) aUListenerS218S0200000_20.l0).element));
        ((Ref.IntRef) aUListenerS218S0200000_20.l0).element = iIntValue;
    }

    public static final void onAnimationUpdate$12(AUListenerS218S0200000_20 aUListenerS218S0200000_20, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ((ViewPager2) aUListenerS218S0200000_20.l1).fakeDragBy(-(iIntValue - ((Ref.IntRef) aUListenerS218S0200000_20.l0).element));
        ((Ref.IntRef) aUListenerS218S0200000_20.l0).element = iIntValue;
    }

    public static final void onAnimationUpdate$13(AUListenerS218S0200000_20 aUListenerS218S0200000_20, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((RelativeLayout.LayoutParams) aUListenerS218S0200000_20.l0).height = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((PoiRateDialog) aUListenerS218S0200000_20.l1).findViewById(R.id.kh4), (RelativeLayout.LayoutParams) aUListenerS218S0200000_20.l0);
    }

    public static final void onAnimationUpdate$14(AUListenerS218S0200000_20 aUListenerS218S0200000_20, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((RelativeLayout.LayoutParams) aUListenerS218S0200000_20.l0).height = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((PoiRateDialog) aUListenerS218S0200000_20.l1).findViewById(R.id.b3v), (RelativeLayout.LayoutParams) aUListenerS218S0200000_20.l0);
    }

    public static final void onAnimationUpdate$17(AUListenerS218S0200000_20 aUListenerS218S0200000_20, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ((ViewPager2) aUListenerS218S0200000_20.l1).fakeDragBy(-(iIntValue - ((Ref.IntRef) aUListenerS218S0200000_20.l0).element));
        ((Ref.IntRef) aUListenerS218S0200000_20.l0).element = iIntValue;
    }

    public static final void onAnimationUpdate$2(AUListenerS218S0200000_20 aUListenerS218S0200000_20, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<unused var>");
        Object animatedValue = ((ValueAnimator) aUListenerS218S0200000_20.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = ((C1606020rmn) aUListenerS218S0200000_20.l1).LJIILLIIL;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.width = (int) (UtilityKotlinExtentionsKt.LJIIIZ(50) * fFloatValue);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS218S0200000_20 aUListenerS218S0200000_20, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<unused var>");
        Object animatedValue = ((ValueAnimator) aUListenerS218S0200000_20.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = ((RoomIndicatorHolder) aUListenerS218S0200000_20.l1).LJIIL;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.width = (int) (UtilityKotlinExtentionsKt.LJIIIZ(50) * fFloatValue);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS218S0200000_20 aUListenerS218S0200000_20, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<unused var>");
        Object animatedValue = ((ValueAnimator) aUListenerS218S0200000_20.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = ((DouPlusHolder) aUListenerS218S0200000_20.l1).LJIIJJI;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.width = (int) (UtilityKotlinExtentionsKt.LJIIIZ(52) * fFloatValue);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS218S0200000_20 aUListenerS218S0200000_20, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<unused var>");
        Object animatedValue = ((ValueAnimator) aUListenerS218S0200000_20.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = ((DouPlusHolder) aUListenerS218S0200000_20.l1).LJIIJJI;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.width = (int) (UtilityKotlinExtentionsKt.LJIIIZ(50) * fFloatValue);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS218S0200000_20 aUListenerS218S0200000_20, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((AvCallViewDelegate) aUListenerS218S0200000_20.l0).LJJJI().setColor(((Integer) animatedValue).intValue());
        ((View) aUListenerS218S0200000_20.l1).setBackground(((AvCallViewDelegate) aUListenerS218S0200000_20.l0).LJJJI());
    }

    public static final void onAnimationUpdate$8(AUListenerS218S0200000_20 aUListenerS218S0200000_20, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullExpressionValue(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue != null) {
            int iIntValue = ((Integer) animatedValue).intValue();
            ((ViewPager2) aUListenerS218S0200000_20.l0).fakeDragBy(-(iIntValue - ((Ref.IntRef) aUListenerS218S0200000_20.l1).element));
            ((Ref.IntRef) aUListenerS218S0200000_20.l1).element = iIntValue;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
    }

    public static final void onAnimationUpdate$9(AUListenerS218S0200000_20 aUListenerS218S0200000_20, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ((ViewPager2) aUListenerS218S0200000_20.l1).fakeDragBy(-(iIntValue - ((Ref.IntRef) aUListenerS218S0200000_20.l0).element));
        ((Ref.IntRef) aUListenerS218S0200000_20.l0).element = iIntValue;
    }

    public static final void onAnimationUpdate$15(AUListenerS218S0200000_20 aUListenerS218S0200000_20, ValueAnimator animation) {
        C10930049d c10930049d;
        Intrinsics.checkNotNullParameter(animation, "animation");
        C0XO4 c0xo4 = (C0XO4) aUListenerS218S0200000_20.l0;
        if (c0xo4.LIZIZ > 0) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - c0xo4.LIZ < c0xo4.LIZIZ) {
                return;
            } else {
                c0xo4.LIZ = jUptimeMillis;
            }
        }
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (iIntValue >= 0 && iIntValue < 641) {
            float f = (iIntValue * 1.0f) / 640;
            C0XO3 c0xo3 = ((LiveAnimatorManager) aUListenerS218S0200000_20.l1).LIZ;
            if (c0xo3 != null && (c10930049d = c0xo3.LIZ) != null) {
                c10930049d.setFractionWithAlpha(f);
            }
        }
    }

    public static final void onAnimationUpdate$16(AUListenerS218S0200000_20 aUListenerS218S0200000_20, ValueAnimator animation) {
        float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        C0XO4 c0xo4 = (C0XO4) aUListenerS218S0200000_20.l0;
        if (c0xo4.LIZIZ > 0) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - c0xo4.LIZ < c0xo4.LIZIZ) {
                return;
            } else {
                c0xo4.LIZ = jUptimeMillis;
            }
        }
        float animatedFraction = animation.getAnimatedFraction();
        if (animatedFraction <= 0.5f) {
            f = 1.0f - ((animatedFraction / 0.5f) * 0.08f);
        } else {
            f = 0.92f + (((animatedFraction - 0.5f) / 0.5f) * 0.08f);
        }
        C0XO3 c0xo3 = ((LiveAnimatorManager) aUListenerS218S0200000_20.l1).LIZ;
        if (c0xo3 != null) {
            View view = c0xo3.LIZJ;
            if (view != null) {
                view.setScaleX(f);
            }
            View view2 = c0xo3.LIZJ;
            if (view2 != null) {
                view2.setScaleY(f);
            }
            View view3 = c0xo3.LIZIZ;
            if (view3 != null) {
                view3.setScaleX(f);
            }
            View view4 = c0xo3.LIZIZ;
            if (view4 != null) {
                view4.setScaleY(f);
            }
        }
    }

    public static final void onAnimationUpdate$18(AUListenerS218S0200000_20 aUListenerS218S0200000_20, ValueAnimator valueAnimator) {
        ZoomableControllerImp zoomableControllerImp = (ZoomableControllerImp) aUListenerS218S0200000_20.l0;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = (ValueAnimator.AnimatorUpdateListener) aUListenerS218S0200000_20.l1;
        Matrix matrix = zoomableControllerImp.r;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int i = 0;
        do {
            zoomableControllerImp.p[i] = ((1.0f - fFloatValue) * zoomableControllerImp.n[i]) + (zoomableControllerImp.o[i] * fFloatValue);
            i++;
        } while (i < 9);
        matrix.setValues(zoomableControllerImp.p);
        zoomableControllerImp.k.set(zoomableControllerImp.r);
        zoomableControllerImp.LIZIZ();
        if (animatorUpdateListener != null) {
            animatorUpdateListener.onAnimationUpdate(valueAnimator);
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS218S0200000_20 aUListenerS218S0200000_20, ValueAnimator animation) {
        Activity activity;
        Window window;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) aUListenerS218S0200000_20.l0;
        if (layoutParams != null) {
            layoutParams.screenBrightness = fFloatValue;
        }
        WeakReference<Activity> weakReference = ((LiveBrightnessService) aUListenerS218S0200000_20.l1).activityContext;
        if (weakReference != null && (activity = weakReference.get()) != null && (window = activity.getWindow()) != null) {
            window.setAttributes((WindowManager.LayoutParams) aUListenerS218S0200000_20.l0);
        }
        ((LiveBrightnessService) aUListenerS218S0200000_20.l1).haveChanged = true;
    }

    public AUListenerS218S0200000_20(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AUListenerS218S0200000_20(androidx.viewpager2.widget.ViewPager2 r2, kotlin.jvm.internal.Ref.IntRef r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 8 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AUListenerS218S0200000_20.<init>(androidx.viewpager2.widget.ViewPager2, kotlin.jvm.internal.Ref$IntRef, int):void");
    }
}
