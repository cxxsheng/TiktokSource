package Y;

import X.AbstractViewOnTouchListenerC2384681IGp;
import X.C1003110c6M;
import X.C1003120c6N;
import X.C1010920cIx;
import X.C1010950cJ0;
import X.C1017150cT0;
import X.C987510bhC;
import X.C990600bmB;
import X.C990700bmL;
import X.C999310c0E;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.aweme.groupon.basic.ui.CustomTabLayout;
import com.bytedance.locallife.aweme.groupon.basic.ui.NestedHorizontalScrollView;
import com.ss.android.ugc.aweme.bizmodule.common.switchbutton.NearbyC2SwitchButton;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.NearbyTabPopupMenu;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.component.NearbyDiamondAnimationComponent;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.ui.NearbySkyLightTouchEventFrameLayout;
import com.ss.android.ugc.aweme.container.c2.NearbyC2Fragment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.shortvideo.widget.AllInOneRecordLayout;
import com.ss.android.ugc.aweme.widgetcompat.LineProgressBar;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class AUListenerS208S0100000_23 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public AUListenerS208S0100000_23(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$0(AUListenerS208S0100000_23 aUListenerS208S0100000_23, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        NestedHorizontalScrollView nestedHorizontalScrollView = ((CustomTabLayout) aUListenerS208S0100000_23.l0).e;
        if (nestedHorizontalScrollView != null) {
            nestedHorizontalScrollView.setScrollX(iIntValue);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS208S0100000_23 aUListenerS208S0100000_23, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        FrameLayout frameLayout = ((C990600bmB) aUListenerS208S0100000_23.l0).f2769m;
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C990700bmL.LIZ((int) ((Float) animatedValue).floatValue(), frameLayout);
    }

    public static final void onAnimationUpdate$14(AUListenerS208S0100000_23 aUListenerS208S0100000_23, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        AbstractViewOnTouchListenerC2384681IGp abstractViewOnTouchListenerC2384681IGp = (AbstractViewOnTouchListenerC2384681IGp) aUListenerS208S0100000_23.l0;
        abstractViewOnTouchListenerC2384681IGp.p2 = fFloatValue * abstractViewOnTouchListenerC2384681IGp.L;
        abstractViewOnTouchListenerC2384681IGp.invalidate();
    }

    public static final void onAnimationUpdate$15(AUListenerS208S0100000_23 aUListenerS208S0100000_23, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        AbstractViewOnTouchListenerC2384681IGp abstractViewOnTouchListenerC2384681IGp = ((C1017150cT0) aUListenerS208S0100000_23.l0).a;
        abstractViewOnTouchListenerC2384681IGp.p2 = fFloatValue * abstractViewOnTouchListenerC2384681IGp.L;
        abstractViewOnTouchListenerC2384681IGp.invalidate();
    }

    public static final void onAnimationUpdate$16(AUListenerS208S0100000_23 aUListenerS208S0100000_23, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        UtilsKt.LJI(((Integer) animatedValue).intValue(), (View) aUListenerS208S0100000_23.l0);
    }

    public static final void onAnimationUpdate$2(AUListenerS208S0100000_23 aUListenerS208S0100000_23, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        FrameLayout frameLayout = ((C990600bmB) aUListenerS208S0100000_23.l0).f2769m;
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C990700bmL.LIZ((int) ((Float) animatedValue).floatValue(), frameLayout);
    }

    public static final void onAnimationUpdate$3(AUListenerS208S0100000_23 aUListenerS208S0100000_23, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        FrameLayout frameLayout = ((C990600bmB) aUListenerS208S0100000_23.l0).k;
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C990700bmL.LIZ((int) ((Float) animatedValue).floatValue(), frameLayout);
    }

    public static final void onAnimationUpdate$4(AUListenerS208S0100000_23 aUListenerS208S0100000_23, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        FrameLayout frameLayout = ((C990600bmB) aUListenerS208S0100000_23.l0).k;
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        C990700bmL.LIZ((int) ((Float) animatedValue).floatValue(), frameLayout);
    }

    public static final void onAnimationUpdate$10(AUListenerS208S0100000_23 aUListenerS208S0100000_23, ValueAnimator it) {
        MutableLiveData<Float> mutableLiveData;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        NearbySkyLightTouchEventFrameLayout nearbySkyLightTouchEventFrameLayout = ((NearbyDiamondAnimationComponent) aUListenerS208S0100000_23.l0).r;
        if (nearbySkyLightTouchEventFrameLayout != null) {
            nearbySkyLightTouchEventFrameLayout.setTranslationY(fFloatValue);
        }
        C999310c0E c999310c0E = ((NearbyDiamondAnimationComponent) aUListenerS208S0100000_23.l0).y;
        if (c999310c0E != null && (mutableLiveData = c999310c0E.V0) != null) {
            mutableLiveData.setValue(Float.valueOf(fFloatValue));
        }
    }

    public static final void onAnimationUpdate$11(AUListenerS208S0100000_23 aUListenerS208S0100000_23, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C987510bhC c987510bhC = ((NearbyC2Fragment) aUListenerS208S0100000_23.l0).B;
        C987510bhC c987510bhC2 = null;
        if (c987510bhC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("c2Container");
            c987510bhC = null;
        }
        ViewGroup.LayoutParams layoutParams = c987510bhC.LJFF.getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        C987510bhC c987510bhC3 = ((NearbyC2Fragment) aUListenerS208S0100000_23.l0).B;
        if (c987510bhC3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("c2Container");
        } else {
            c987510bhC2 = c987510bhC3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c987510bhC2.LJFF, layoutParams);
    }

    public static final void onAnimationUpdate$12(AUListenerS208S0100000_23 aUListenerS208S0100000_23, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        AllInOneRecordLayout allInOneRecordLayout = (AllInOneRecordLayout) aUListenerS208S0100000_23.l0;
        allInOneRecordLayout.f12636J = fFloatValue * allInOneRecordLayout.V;
        allInOneRecordLayout.invalidate();
    }

    public static final void onAnimationUpdate$13(AUListenerS208S0100000_23 aUListenerS208S0100000_23, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        AllInOneRecordLayout allInOneRecordLayout = (AllInOneRecordLayout) aUListenerS208S0100000_23.l0;
        allInOneRecordLayout.f12636J = fFloatValue * allInOneRecordLayout.V;
        allInOneRecordLayout.invalidate();
    }

    public static final void onAnimationUpdate$18(AUListenerS208S0100000_23 aUListenerS208S0100000_23, ValueAnimator anim) {
        Float f;
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            LinearLayout linearLayout = ((C1003110c6M) aUListenerS208S0100000_23.l0).b;
            if (linearLayout != null) {
                linearLayout.setAlpha(fFloatValue);
            }
            LinearLayout linearLayout2 = ((C1003110c6M) aUListenerS208S0100000_23.l0).c;
            if (linearLayout2 != null) {
                linearLayout2.setAlpha(1 - fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$19(AUListenerS208S0100000_23 aUListenerS208S0100000_23, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        DuxTextView duxTextView = ((C1003120c6N) aUListenerS208S0100000_23.l0).a;
        if (duxTextView != null) {
            duxTextView.setAlpha(fFloatValue);
        }
        DuxTextView duxTextView2 = ((C1003120c6N) aUListenerS208S0100000_23.l0).b;
        if (duxTextView2 != null) {
            duxTextView2.setAlpha(1 - fFloatValue);
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS208S0100000_23 aUListenerS208S0100000_23, ValueAnimator anim) {
        Float f;
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            View view = ((NearbyC2SwitchButton) aUListenerS208S0100000_23.l0).LJFF;
            if (view != null) {
                view.setAlpha(fFloatValue);
            }
            View view2 = ((NearbyC2SwitchButton) aUListenerS208S0100000_23.l0).LJ;
            if (view2 != null) {
                view2.setAlpha(1 - fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS208S0100000_23 aUListenerS208S0100000_23, ValueAnimator anim) {
        Float f;
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            NearbyTabPopupMenu nearbyTabPopupMenu = (NearbyTabPopupMenu) aUListenerS208S0100000_23.l0;
            ConstraintLayout constraintLayout = nearbyTabPopupMenu.a;
            if (constraintLayout != null) {
                constraintLayout.setTranslationY((fFloatValue - 1) * nearbyTabPopupMenu.u);
            }
            ConstraintLayout constraintLayout2 = ((NearbyTabPopupMenu) aUListenerS208S0100000_23.l0).a;
            if (constraintLayout2 != null) {
                constraintLayout2.setAlpha(fFloatValue);
            }
            View view = ((NearbyTabPopupMenu) aUListenerS208S0100000_23.l0).k;
            if (view != null) {
                view.setAlpha(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS208S0100000_23 aUListenerS208S0100000_23, ValueAnimator anim) {
        Float f;
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            NearbyTabPopupMenu nearbyTabPopupMenu = (NearbyTabPopupMenu) aUListenerS208S0100000_23.l0;
            ConstraintLayout constraintLayout = nearbyTabPopupMenu.a;
            if (constraintLayout != null) {
                constraintLayout.setTranslationY((fFloatValue - 1) * nearbyTabPopupMenu.u);
            }
            ConstraintLayout constraintLayout2 = ((NearbyTabPopupMenu) aUListenerS208S0100000_23.l0).a;
            if (constraintLayout2 != null) {
                constraintLayout2.setAlpha(fFloatValue);
            }
            View view = ((NearbyTabPopupMenu) aUListenerS208S0100000_23.l0).j;
            if (view != null) {
                view.setAlpha(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$17(AUListenerS208S0100000_23 aUListenerS208S0100000_23, ValueAnimator valueAnimator) {
        float fIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        if (fIntValue > 0.0f && fIntValue <= 100.0f) {
            float f = fIntValue / 100.0f;
            ((LineProgressBar) aUListenerS208S0100000_23.l0).a.setAlpha(f);
            ((LineProgressBar) aUListenerS208S0100000_23.l0).a.setScaleX(f * 0.8f);
        } else {
            if (fIntValue <= 100.0f || fIntValue > 200.0f) {
                return;
            }
            float f2 = (fIntValue - 100.0f) / 100.0f;
            ((LineProgressBar) aUListenerS208S0100000_23.l0).a.setAlpha(1.0f - f2);
            ((LineProgressBar) aUListenerS208S0100000_23.l0).a.setScaleX((f2 * 0.2f) + 0.8f);
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS208S0100000_23 aUListenerS208S0100000_23, ValueAnimator anim) {
        Float f;
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            float fFloatValue = f.floatValue();
            View view = ((NearbyTabPopupMenu) aUListenerS208S0100000_23.l0).h;
            if (view != null) {
                view.setAlpha(fFloatValue);
            }
            View view2 = ((NearbyTabPopupMenu) aUListenerS208S0100000_23.l0).j;
            if (view2 != null) {
                view2.setAlpha(fFloatValue);
            }
            View view3 = ((NearbyTabPopupMenu) aUListenerS208S0100000_23.l0).i;
            if (view3 != null) {
                view3.setAlpha(1 - fFloatValue);
            }
            View view4 = ((NearbyTabPopupMenu) aUListenerS208S0100000_23.l0).k;
            if (view4 != null) {
                view4.setAlpha(1 - fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS208S0100000_23 aUListenerS208S0100000_23, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        for (C1010950cJ0 c1010950cJ0 : ((C1010920cIx) aUListenerS208S0100000_23.l0).LIZ) {
            if (iIntValue == 0) {
                c1010950cJ0.LJFF = false;
                c1010950cJ0.LIZ.setTranslationY(c1010950cJ0.LJ + c1010950cJ0.LIZLLL);
                c1010950cJ0.LIZ.setAlpha(0.0f);
            } else {
                int i = c1010950cJ0.LIZJ;
                if (iIntValue >= i) {
                    if (!c1010950cJ0.LJFF) {
                        c1010950cJ0.LIZ.setTranslationY(c1010950cJ0.LJ);
                        c1010950cJ0.LIZ.setAlpha(1.0f);
                        c1010950cJ0.LJFF = true;
                    }
                } else {
                    int i2 = c1010950cJ0.LIZIZ;
                    if (iIntValue < i && i2 <= iIntValue) {
                        float f = (iIntValue - i2) / (i - i2);
                        c1010950cJ0.LIZ.setTranslationY(c1010950cJ0.LJ + (c1010950cJ0.LIZLLL * (1 - f)));
                        c1010950cJ0.LIZ.setAlpha(f);
                    }
                }
            }
        }
    }
}
