package Y;

import X.C10ZK;
import X.C1361090lPk;
import X.C1899560zQF;
import X.ViewOnTouchListenerC1362840lSZ;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.comment.newinput.view.Audio2TextBtnView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment;
import com.ss.android.ugc.aweme.interaction.clonex.compose.CloneXAvatarComposeLayout;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideScrollOptiFrameLayout;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerScene;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene;
import com.ss.android.ugc.aweme.tools.infini.erase.ui.AIEraseTouchView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class AUListenerS224S0200000_29 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS224S0200000_29 aUListenerS224S0200000_29, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        View placeHolderView = ((C1361090lPk) aUListenerS224S0200000_29.l0).getPlaceHolderView();
        Object animatedValue = ((ValueAnimator) aUListenerS224S0200000_29.l1).getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        placeHolderView.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$10(AUListenerS224S0200000_29 aUListenerS224S0200000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS224S0200000_29.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((BaseSlideScene) aUListenerS224S0200000_29.l1).LLJZIJLIL(), (ViewGroup.LayoutParams) aUListenerS224S0200000_29.l0);
    }

    public static final void onAnimationUpdate$12(AUListenerS224S0200000_29 aUListenerS224S0200000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Audio2TextBtnView audio2TextBtnView = (Audio2TextBtnView) aUListenerS224S0200000_29.l0;
        Object animatedValue = ((ValueAnimator) aUListenerS224S0200000_29.l1).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        audio2TextBtnView.i = ((Integer) animatedValue).intValue();
        ((Audio2TextBtnView) aUListenerS224S0200000_29.l0).invalidate();
    }

    public static final void onAnimationUpdate$2(AUListenerS224S0200000_29 aUListenerS224S0200000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - ((C1899560zQF) aUListenerS224S0200000_29.l0).h > 50) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            C1899560zQF c1899560zQF = (C1899560zQF) aUListenerS224S0200000_29.l0;
            c1899560zQF.d = (int) (fFloatValue * 255);
            c1899560zQF.h = jCurrentTimeMillis;
            ((Function0) aUListenerS224S0200000_29.l1).invoke();
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS224S0200000_29 aUListenerS224S0200000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((C1899560zQF) aUListenerS224S0200000_29.l0).d = (int) (((Float) animatedValue).floatValue() * 255);
        ((Function0) aUListenerS224S0200000_29.l1).invoke();
    }

    public static final void onAnimationUpdate$6(AUListenerS224S0200000_29 aUListenerS224S0200000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((ContactSelectFragment) aUListenerS224S0200000_29.l0).y;
        if (view != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setTranslationY(((Float) animatedValue).floatValue());
        }
        LinearLayout linearLayout = (LinearLayout) aUListenerS224S0200000_29.l1;
        if (linearLayout != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            linearLayout.setTranslationY(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS224S0200000_29 aUListenerS224S0200000_29, ValueAnimator valueAnimator) {
        List list = (List) aUListenerS224S0200000_29.l0;
        List list2 = (List) aUListenerS224S0200000_29.l1;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((C10ZK) it.next()).LJLI(1.0f - fFloatValue);
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            ((C10ZK) it2.next()).LJLI(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS224S0200000_29 aUListenerS224S0200000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS224S0200000_29.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        SlideScrollOptiFrameLayout slideScrollOptiFrameLayout = ((SlideSlipBottomStickerScene) aUListenerS224S0200000_29.l1).j;
        if (slideScrollOptiFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootSlideSlipContainer");
            slideScrollOptiFrameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(slideScrollOptiFrameLayout, (ViewGroup.LayoutParams) aUListenerS224S0200000_29.l0);
    }

    public static final void onAnimationUpdate$1(AUListenerS224S0200000_29 aUListenerS224S0200000_29, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        View view = ((ViewOnTouchListenerC1362840lSZ) aUListenerS224S0200000_29.l0).k;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setAlpha(((Float) animatedValue).floatValue());
        View view2 = ((ViewOnTouchListenerC1362840lSZ) aUListenerS224S0200000_29.l0).f3265m;
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        view2.setAlpha(((Float) animatedValue2).floatValue());
        List<View> list = ((ViewOnTouchListenerC1362840lSZ) aUListenerS224S0200000_29.l0).n;
        View view3 = (View) aUListenerS224S0200000_29.l1;
        for (View view4 : list) {
            if (!Intrinsics.areEqual(view4, view3)) {
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                view4.setAlpha(((Float) animatedValue3).floatValue());
            }
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS224S0200000_29 aUListenerS224S0200000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((ContactSelectFragment) aUListenerS224S0200000_29.l0).f10827t;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                View view2 = (View) aUListenerS224S0200000_29.l1;
                int i = 0;
                if (view2 == null || view2.getId() != R.id.hek) {
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) animatedValue).floatValue();
                    int i2 = ContactSelectFragment.L1;
                    i = (int) (fFloatValue * ContactSelectFragment.T1);
                }
                layoutParams.width = i;
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        View view3 = ((ContactSelectFragment) aUListenerS224S0200000_29.l0).f10827t;
        if (view3 != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view3.setAlpha(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS224S0200000_29 aUListenerS224S0200000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((ContactSelectFragment) aUListenerS224S0200000_29.l0).f10827t;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                View view2 = (View) aUListenerS224S0200000_29.l1;
                int i = 0;
                if (view2 == null || view2.getId() != R.id.hek) {
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) animatedValue).floatValue();
                    int i2 = ContactSelectFragment.L1;
                    i = (int) (fFloatValue * ContactSelectFragment.T1);
                }
                layoutParams.width = i;
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        View view3 = ((ContactSelectFragment) aUListenerS224S0200000_29.l0).f10827t;
        if (view3 != null) {
            Object animatedValue2 = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            view3.setAlpha(((Float) animatedValue2).floatValue());
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS224S0200000_29 aUListenerS224S0200000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS224S0200000_29.l0;
        float f = ((CloneXAvatarComposeLayout) aUListenerS224S0200000_29.l1).k;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        view.setScaleX(f * ((Float) animatedValue).floatValue());
        View view2 = (View) aUListenerS224S0200000_29.l0;
        float f2 = ((CloneXAvatarComposeLayout) aUListenerS224S0200000_29.l1).k;
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        view2.setScaleY(f2 * ((Float) animatedValue2).floatValue());
        ImageView imageView = ((CloneXAvatarComposeLayout) aUListenerS224S0200000_29.l1).b;
        Object animatedValue3 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        imageView.setScaleX(((Float) animatedValue3).floatValue());
        ImageView imageView2 = ((CloneXAvatarComposeLayout) aUListenerS224S0200000_29.l1).b;
        Object animatedValue4 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
        imageView2.setScaleY(((Float) animatedValue4).floatValue());
    }

    public static final void onAnimationUpdate$11(AUListenerS224S0200000_29 aUListenerS224S0200000_29, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        AIEraseTouchView.Preview preview = (AIEraseTouchView.Preview) aUListenerS224S0200000_29.l0;
        float[] fArr = preview.LJ;
        float[] fArr2 = preview.LJI;
        float f = fArr2[0];
        float[] fArr3 = preview.LJII;
        fArr[0] = f + ((fArr3[0] - f) * fFloatValue);
        float f2 = fArr2[1];
        fArr[1] = f2 + ((fArr3[1] - f2) * fFloatValue);
        float f3 = fArr2[2];
        fArr[2] = f3 + ((fArr3[2] - f3) * fFloatValue);
        float f4 = fArr2[3];
        fArr[3] = f4 + (fFloatValue * (fArr3[3] - f4));
        preview.LIZIZ.reset();
        AIEraseTouchView aIEraseTouchView = (AIEraseTouchView) aUListenerS224S0200000_29.l1;
        float[] fArr4 = ((AIEraseTouchView.Preview) aUListenerS224S0200000_29.l0).LJ;
        aIEraseTouchView.getClass();
        float f5 = fArr4[2] - fArr4[0];
        AIEraseTouchView aIEraseTouchView2 = (AIEraseTouchView) aUListenerS224S0200000_29.l1;
        float[] fArr5 = ((AIEraseTouchView.Preview) aUListenerS224S0200000_29.l0).LIZLLL;
        aIEraseTouchView2.getClass();
        float f6 = f5 / (fArr5[2] - fArr5[0]);
        ((AIEraseTouchView.Preview) aUListenerS224S0200000_29.l0).LIZIZ.postScale(f6, f6, ((AIEraseTouchView) aUListenerS224S0200000_29.l1).getWidth() / 2.0f, ((AIEraseTouchView) aUListenerS224S0200000_29.l1).getHeight() / 2.0f);
        AIEraseTouchView.Preview preview2 = (AIEraseTouchView.Preview) aUListenerS224S0200000_29.l0;
        Matrix matrix = preview2.LIZIZ;
        AIEraseTouchView aIEraseTouchView3 = (AIEraseTouchView) aUListenerS224S0200000_29.l1;
        float[] fArr6 = preview2.LJ;
        aIEraseTouchView3.getClass();
        float width = ((fArr6[2] + fArr6[0]) / 2.0f) - (((AIEraseTouchView) aUListenerS224S0200000_29.l1).getWidth() / 2.0f);
        AIEraseTouchView aIEraseTouchView4 = (AIEraseTouchView) aUListenerS224S0200000_29.l1;
        float[] fArr7 = ((AIEraseTouchView.Preview) aUListenerS224S0200000_29.l0).LJ;
        aIEraseTouchView4.getClass();
        matrix.postTranslate(width, ((fArr7[3] + fArr7[1]) / 2.0f) - (((AIEraseTouchView) aUListenerS224S0200000_29.l1).getHeight() / 2.0f));
        ((AIEraseTouchView) aUListenerS224S0200000_29.l1).invalidate();
    }

    public AUListenerS224S0200000_29(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
