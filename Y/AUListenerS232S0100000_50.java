package Y;

import X.AbstractC2309161FKd;
import X.C0PHZ;
import X.C1FIV;
import X.C1GFL;
import X.C2183241APv;
import X.C2307841FFb;
import X.C2307911FFi;
import X.C2308761FIp;
import X.C2308821FIv;
import X.InterfaceC2308771FIq;
import X.InterfaceC2312111FVm;
import X.InterfaceC2312281FWd;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.photodraweeview.transition.TransitionListener;
import com.bytedance.photodraweeview.transition.TransitionZoomableControllerImp;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressEventDelegate;
import com.ss.android.ugc.aweme.homepage.tab.ui.bottom.BottomTabDelegate;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.players.DropDownView;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.gesture.ScaleGestureLayout;
import com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardModulePresenter;
import com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardPictureExpModulePresenter;
import com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardVideoModulePresenter;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.mediaview.LayerHostMediaLayout;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes47.dex */
public class AUListenerS232S0100000_50 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;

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
            case 19:
                onAnimationUpdate$19(this, valueAnimator);
                break;
            case 20:
                onAnimationUpdate$20(this, valueAnimator);
                break;
            case 21:
                onAnimationUpdate$21(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onAnimationUpdate$22(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onAnimationUpdate$23(this, valueAnimator);
                break;
            case 24:
                onAnimationUpdate$24(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onAnimationUpdate$25(this, valueAnimator);
                break;
        }
    }

    public AUListenerS232S0100000_50(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$1(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((Float) animatedValue).floatValue();
        C1GFL c1gfl = (C1GFL) aUListenerS232S0100000_50.l0;
        if (c1gfl != null) {
            c1gfl.LIZ();
        }
    }

    public static final void onAnimationUpdate$12(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator it) {
        InterfaceC2312281FWd interfaceC2312281FWd;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (interfaceC2312281FWd = ((ScaleGestureLayout) aUListenerS232S0100000_50.l0).B) != null) {
            interfaceC2312281FWd.LIZ(((Number) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$14(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator it) {
        InterfaceC2312281FWd interfaceC2312281FWd;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (interfaceC2312281FWd = ((ScaleGestureLayout) aUListenerS232S0100000_50.l0).B) != null) {
            interfaceC2312281FWd.LIZ(((Number) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$17(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator it) {
        InterfaceC2312111FVm interfaceC2312111FVm;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (interfaceC2312111FVm = ((com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.ScaleGestureLayout) aUListenerS232S0100000_50.l0).z) != null) {
            interfaceC2312111FVm.LIZ(((Number) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator it) {
        InterfaceC2312111FVm interfaceC2312111FVm;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (interfaceC2312111FVm = ((com.bytedance.creativex.mediaimport.widget.gesture.ScaleGestureLayout) aUListenerS232S0100000_50.l0).C) != null) {
            interfaceC2312111FVm.LIZ(((Number) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator it) {
        InterfaceC2312111FVm interfaceC2312111FVm;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (interfaceC2312111FVm = ((com.bytedance.creativex.mediaimport.widget.gesture.ScaleGestureLayout) aUListenerS232S0100000_50.l0).C) != null) {
            interfaceC2312111FVm.LIZ(((Number) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$11(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator animation) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        View viewLJJIL = ((C2307841FFb) aUListenerS232S0100000_50.l0).LIZ.LJJIL();
        if (viewLJJIL != null) {
            viewLJJIL.setAlpha(fFloatValue);
        }
        ((C2307841FFb) aUListenerS232S0100000_50.l0).LIZ.LIZIZ(fFloatValue, C2307911FFi.LIZ);
    }

    public static final void onAnimationUpdate$13(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue instanceof Float) {
            InterfaceC2312281FWd interfaceC2312281FWd = ((ScaleGestureLayout) aUListenerS232S0100000_50.l0).B;
            if (interfaceC2312281FWd != null) {
                interfaceC2312281FWd.LIZ(((Number) animatedValue).floatValue());
            }
            ((ScaleGestureLayout) aUListenerS232S0100000_50.l0).setAlpha(((Number) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$15(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue instanceof Matrix) {
            ScaleGestureLayout scaleGestureLayout = (ScaleGestureLayout) aUListenerS232S0100000_50.l0;
            Matrix matrix = (Matrix) animatedValue;
            scaleGestureLayout.f10541m = matrix;
            scaleGestureLayout.z = C0PHZ.LIZ(matrix);
            ViewCompat.postInvalidateOnAnimation((ScaleGestureLayout) aUListenerS232S0100000_50.l0);
        }
    }

    public static final void onAnimationUpdate$16(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue instanceof Matrix) {
            com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.ScaleGestureLayout scaleGestureLayout = (com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.ScaleGestureLayout) aUListenerS232S0100000_50.l0;
            Matrix matrix = (Matrix) animatedValue;
            scaleGestureLayout.f11210m = matrix;
            scaleGestureLayout.x = C2183241APv.LIZ(matrix);
            ViewCompat.postInvalidateOnAnimation((com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.ScaleGestureLayout) aUListenerS232S0100000_50.l0);
        }
    }

    public static final void onAnimationUpdate$18(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator animator) {
        Float f;
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            AbstractC2309161FKd abstractC2309161FKd = (AbstractC2309161FKd) aUListenerS232S0100000_50.l0;
            float fFloatValue = f.floatValue();
            View viewLIZJ = abstractC2309161FKd.LIZJ(abstractC2309161FKd.LIZIZ - (abstractC2309161FKd.LIZLLL - 2));
            View viewLIZJ2 = abstractC2309161FKd.LIZJ(abstractC2309161FKd.LIZIZ + 1);
            viewLIZJ.setAlpha(1.0f - fFloatValue);
            viewLIZJ2.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$25(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DropDownView dropDownView = (DropDownView) aUListenerS232S0100000_50.l0;
        float f = dropDownView.j;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        dropDownView.k = (long) (f * ((Float) animatedValue).floatValue());
        ((DropDownView) aUListenerS232S0100000_50.l0).invalidate();
    }

    public static final void onAnimationUpdate$3(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue instanceof Float) {
            InterfaceC2312111FVm interfaceC2312111FVm = ((com.bytedance.creativex.mediaimport.widget.gesture.ScaleGestureLayout) aUListenerS232S0100000_50.l0).C;
            if (interfaceC2312111FVm != null) {
                interfaceC2312111FVm.LIZ(((Number) animatedValue).floatValue());
            }
            ((com.bytedance.creativex.mediaimport.widget.gesture.ScaleGestureLayout) aUListenerS232S0100000_50.l0).setAlpha(((Number) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue instanceof Matrix) {
            com.bytedance.creativex.mediaimport.widget.gesture.ScaleGestureLayout scaleGestureLayout = (com.bytedance.creativex.mediaimport.widget.gesture.ScaleGestureLayout) aUListenerS232S0100000_50.l0;
            Matrix matrix = (Matrix) animatedValue;
            scaleGestureLayout.f7479m = matrix;
            scaleGestureLayout.A = C2183241APv.LIZ(matrix);
            ViewCompat.postInvalidateOnAnimation((com.bytedance.creativex.mediaimport.widget.gesture.ScaleGestureLayout) aUListenerS232S0100000_50.l0);
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator it) {
        Intrinsics.checkNotNullExpressionValue(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue != null) {
            float fFloatValue = ((Float) animatedValue).floatValue();
            Iterator<TransitionListener> it2 = ((TransitionZoomableControllerImp) aUListenerS232S0100000_50.l0).z.iterator();
            while (it2.hasNext()) {
                it2.next().onTransitionChanged(((TransitionZoomableControllerImp) aUListenerS232S0100000_50.l0).A, fFloatValue);
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
    }

    public static final void onAnimationUpdate$7(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LongPressEventDelegate longPressEventDelegate = (LongPressEventDelegate) aUListenerS232S0100000_50.l0;
        Function2<? super View, ? super Float, Unit> function2 = longPressEventDelegate.LJ;
        if (function2 != null) {
            function2.invoke(longPressEventDelegate.LIZ, Float.valueOf(fFloatValue));
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((Float) animatedValue).floatValue();
        LongPressEventDelegate longPressEventDelegate = (LongPressEventDelegate) aUListenerS232S0100000_50.l0;
        Function2<? super View, ? super Float, Unit> function2 = longPressEventDelegate.LJ;
        if (function2 != null) {
            View view = longPressEventDelegate.LIZ;
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            function2.invoke(view, animatedValue2);
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator animation) {
        float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        float animatedFraction = animation.getAnimatedFraction();
        if (animatedFraction <= 0.5f) {
            f = 1.0f - (((C1FIV) aUListenerS232S0100000_50.l0).LJIIIZ * (animatedFraction / 0.5f));
        } else {
            float f2 = ((C1FIV) aUListenerS232S0100000_50.l0).LJIIIZ;
            f = (1.0f - f2) + (f2 * ((animatedFraction - 0.5f) / 0.5f));
        }
        ((C1FIV) aUListenerS232S0100000_50.l0).LIZIZ.setScaleX(f);
        ((C1FIV) aUListenerS232S0100000_50.l0).LIZIZ.setScaleY(f);
        View view = ((C1FIV) aUListenerS232S0100000_50.l0).LJ;
        if (view != null) {
            view.setScaleX(f);
        }
        View view2 = ((C1FIV) aUListenerS232S0100000_50.l0).LJ;
        if (view2 != null) {
            view2.setScaleY(f);
        }
    }

    public static final void onAnimationUpdate$10(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float selectedTitleAlpha = ((BottomTabDelegate) aUListenerS232S0100000_50.l0).b.getSelectedTitleAlpha() - ((((BottomTabDelegate) aUListenerS232S0100000_50.l0).b.getSelectedTitleAlpha() - ((BottomTabDelegate) aUListenerS232S0100000_50.l0).b.getUnSelectedTitleAlpha()) * ((Float) animatedValue).floatValue());
        BottomTabDelegate bottomTabDelegate = (BottomTabDelegate) aUListenerS232S0100000_50.l0;
        C2308761FIp c2308761FIp = bottomTabDelegate.H;
        if (c2308761FIp != null) {
            c2308761FIp.LJIIIZ(selectedTitleAlpha);
            return;
        }
        bottomTabDelegate.f.setAlpha(selectedTitleAlpha);
        View view = ((BottomTabDelegate) aUListenerS232S0100000_50.l0).i;
        if (view != null) {
            view.setAlpha(selectedTitleAlpha);
        }
        InterfaceC2308771FIq interfaceC2308771FIq = C2308821FIv.LIZ;
        C2308821FIv.LIZ.LJFF(selectedTitleAlpha, ((BottomTabDelegate) aUListenerS232S0100000_50.l0).i);
    }

    public static final void onAnimationUpdate$19(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator anim) {
        Float f;
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            AbstractC2309161FKd abstractC2309161FKd = (AbstractC2309161FKd) aUListenerS232S0100000_50.l0;
            float fFloatValue = f.floatValue();
            float fLIZIZ = (fFloatValue - abstractC2309161FKd.LJII) * abstractC2309161FKd.LIZIZ();
            int i = abstractC2309161FKd.LIZIZ;
            int i2 = i - (abstractC2309161FKd.LIZLLL - 2);
            int i3 = i + 1;
            if (i2 <= i3) {
                while (true) {
                    View viewLIZJ = abstractC2309161FKd.LIZJ(i2);
                    viewLIZJ.setY(viewLIZJ.getY() - fLIZIZ);
                    if (i2 == i3) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            abstractC2309161FKd.LJII = fFloatValue;
        }
    }

    public static final void onAnimationUpdate$23(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator valueAnimator) {
        LayerHostMediaLayout layerHostMediaLayout = ((VideoContext) aUListenerS232S0100000_50.l0).layerHostMediaLayout;
        if (layerHostMediaLayout == null) {
            return;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layerHostMediaLayout.getLayoutParams();
        float f = 1.0f - fFloatValue;
        VideoContext videoContext = (VideoContext) aUListenerS232S0100000_50.l0;
        int[] iArr = videoContext.location;
        marginLayoutParams.leftMargin = (int) (iArr[0] * f);
        marginLayoutParams.topMargin = (int) (f * iArr[1]);
        marginLayoutParams.width = (int) (videoContext.halfScreenWidth + ((videoContext.screenWidth - r2) * fFloatValue));
        marginLayoutParams.height = (int) (videoContext.halfScreenHeight + (fFloatValue * (videoContext.screenHeight - r2)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(layerHostMediaLayout, marginLayoutParams);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFullScreen onAnimationUpdate:");
        sb.append(marginLayoutParams);
        StringBuilderCache.release(sb);
    }

    public static final void onAnimationUpdate$24(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator valueAnimator) {
        LayerHostMediaLayout layerHostMediaLayout = ((VideoContext) aUListenerS232S0100000_50.l0).layerHostMediaLayout;
        if (layerHostMediaLayout == null) {
            return;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layerHostMediaLayout.getLayoutParams();
        VideoContext videoContext = (VideoContext) aUListenerS232S0100000_50.l0;
        int[] iArr = videoContext.location;
        marginLayoutParams.leftMargin = (int) (iArr[0] * fFloatValue);
        marginLayoutParams.topMargin = (int) (iArr[1] * fFloatValue);
        float f = 1.0f - fFloatValue;
        marginLayoutParams.width = (int) (videoContext.halfScreenWidth + ((videoContext.screenWidth - r2) * f));
        marginLayoutParams.height = (int) (videoContext.halfScreenHeight + (f * (videoContext.screenHeight - r2)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(layerHostMediaLayout, marginLayoutParams);
    }

    public static final void onAnimationUpdate$9(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float unSelectedTitleAlpha = ((BottomTabDelegate) aUListenerS232S0100000_50.l0).b.getUnSelectedTitleAlpha() + ((((BottomTabDelegate) aUListenerS232S0100000_50.l0).b.getSelectedTitleAlpha() - ((BottomTabDelegate) aUListenerS232S0100000_50.l0).b.getUnSelectedTitleAlpha()) * ((Float) animatedValue).floatValue());
        BottomTabDelegate bottomTabDelegate = (BottomTabDelegate) aUListenerS232S0100000_50.l0;
        C2308761FIp c2308761FIp = bottomTabDelegate.H;
        if (c2308761FIp != null) {
            c2308761FIp.LJIIIZ(unSelectedTitleAlpha);
        } else {
            bottomTabDelegate.f.setAlpha(unSelectedTitleAlpha);
            View view = ((BottomTabDelegate) aUListenerS232S0100000_50.l0).i;
            if (view != null) {
                view.setAlpha(unSelectedTitleAlpha);
            }
        }
        SmartImageView smartImageView = ((BottomTabDelegate) aUListenerS232S0100000_50.l0).n;
        if (smartImageView != null) {
            smartImageView.setAlpha(unSelectedTitleAlpha);
        }
    }

    public static final void onAnimationUpdate$20(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator animator) {
        Float f;
        int i;
        int i2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            PoiDetailCardVideoModulePresenter poiDetailCardVideoModulePresenter = (PoiDetailCardVideoModulePresenter) aUListenerS232S0100000_50.l0;
            float fFloatValue = f.floatValue();
            if (poiDetailCardVideoModulePresenter.f11722m) {
                fFloatValue = 1.0f - fFloatValue;
            }
            ImageView imageView = poiDetailCardVideoModulePresenter.I;
            int i3 = 0;
            if (imageView != null && (layoutParams3 = imageView.getLayoutParams()) != null) {
                i = layoutParams3.width;
            } else {
                i = 0;
            }
            ImageView imageView2 = poiDetailCardVideoModulePresenter.I;
            if (imageView2 != null && (layoutParams2 = imageView2.getLayoutParams()) != null) {
                i2 = layoutParams2.height;
            } else {
                i2 = 0;
            }
            DmtButton dmtButton = poiDetailCardVideoModulePresenter.E;
            if (dmtButton != null && (layoutParams = dmtButton.getLayoutParams()) != null) {
                i3 = layoutParams.height;
            }
            float fK0 = poiDetailCardVideoModulePresenter.k0(15.0d) + (poiDetailCardVideoModulePresenter.f11720X * fFloatValue);
            float fK02 = poiDetailCardVideoModulePresenter.k0(44.0d) + (poiDetailCardVideoModulePresenter.W * fFloatValue);
            DmtTextView dmtTextView = poiDetailCardVideoModulePresenter.f11718J;
            if (dmtTextView != null) {
                dmtTextView.setAlpha(fFloatValue);
            }
            ImageView imageView3 = poiDetailCardVideoModulePresenter.I;
            if (imageView3 != null) {
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(i, i2);
                layoutParams4.setMarginStart(MathKt__MathJVMKt.roundToInt(fK0));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams4);
            }
            DmtButton dmtButton2 = poiDetailCardVideoModulePresenter.E;
            if (dmtButton2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtButton2, new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(fK02), i3));
            }
        }
    }

    public static final void onAnimationUpdate$21(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator animator) {
        Float f;
        int i;
        int i2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            PoiDetailCardModulePresenter poiDetailCardModulePresenter = (PoiDetailCardModulePresenter) aUListenerS232S0100000_50.l0;
            float fFloatValue = f.floatValue();
            if (poiDetailCardModulePresenter.s) {
                fFloatValue = 1.0f - fFloatValue;
            }
            ImageView imageView = poiDetailCardModulePresenter.Z;
            int i3 = 0;
            if (imageView != null && (layoutParams3 = imageView.getLayoutParams()) != null) {
                i = layoutParams3.width;
            } else {
                i = 0;
            }
            ImageView imageView2 = poiDetailCardModulePresenter.Z;
            if (imageView2 != null && (layoutParams2 = imageView2.getLayoutParams()) != null) {
                i2 = layoutParams2.height;
            } else {
                i2 = 0;
            }
            DmtButton dmtButton = poiDetailCardModulePresenter.U;
            if (dmtButton != null && (layoutParams = dmtButton.getLayoutParams()) != null) {
                i3 = layoutParams.height;
            }
            float fN0 = poiDetailCardModulePresenter.n0(15.0d) + (poiDetailCardModulePresenter.x2 * fFloatValue);
            float fN02 = poiDetailCardModulePresenter.n0(44.0d) + (poiDetailCardModulePresenter.v2 * fFloatValue);
            DmtTextView dmtTextView = poiDetailCardModulePresenter.H0;
            if (dmtTextView != null) {
                dmtTextView.setAlpha(fFloatValue);
            }
            ImageView imageView3 = poiDetailCardModulePresenter.Z;
            if (imageView3 != null) {
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(i, i2);
                layoutParams4.setMarginStart(MathKt__MathJVMKt.roundToInt(fN0));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams4);
            }
            DmtButton dmtButton2 = poiDetailCardModulePresenter.U;
            if (dmtButton2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtButton2, new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(fN02), i3));
            }
        }
    }

    public static final void onAnimationUpdate$22(AUListenerS232S0100000_50 aUListenerS232S0100000_50, ValueAnimator animator) {
        Float f;
        int i;
        int i2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            PoiDetailCardPictureExpModulePresenter poiDetailCardPictureExpModulePresenter = (PoiDetailCardPictureExpModulePresenter) aUListenerS232S0100000_50.l0;
            float fFloatValue = f.floatValue();
            if (poiDetailCardPictureExpModulePresenter.r) {
                fFloatValue = 1.0f - fFloatValue;
            }
            ImageView imageView = poiDetailCardPictureExpModulePresenter.f11714X;
            int i3 = 0;
            if (imageView != null && (layoutParams3 = imageView.getLayoutParams()) != null) {
                i = layoutParams3.width;
            } else {
                i = 0;
            }
            ImageView imageView2 = poiDetailCardPictureExpModulePresenter.f11714X;
            if (imageView2 != null && (layoutParams2 = imageView2.getLayoutParams()) != null) {
                i2 = layoutParams2.height;
            } else {
                i2 = 0;
            }
            DmtButton dmtButton = poiDetailCardPictureExpModulePresenter.R;
            if (dmtButton != null && (layoutParams = dmtButton.getLayoutParams()) != null) {
                i3 = layoutParams.height;
            }
            float fM0 = poiDetailCardPictureExpModulePresenter.m0(15.0d) + (poiDetailCardPictureExpModulePresenter.H1 * fFloatValue);
            float fM02 = poiDetailCardPictureExpModulePresenter.m0(44.0d) + (poiDetailCardPictureExpModulePresenter.C1 * fFloatValue);
            DmtTextView dmtTextView = poiDetailCardPictureExpModulePresenter.f11715Y;
            if (dmtTextView != null) {
                dmtTextView.setAlpha(fFloatValue);
            }
            ImageView imageView3 = poiDetailCardPictureExpModulePresenter.f11714X;
            if (imageView3 != null) {
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(i, i2);
                layoutParams4.setMarginStart(MathKt__MathJVMKt.roundToInt(fM0));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams4);
            }
            DmtButton dmtButton2 = poiDetailCardPictureExpModulePresenter.R;
            if (dmtButton2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtButton2, new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(fM02), i3));
            }
        }
    }
}
