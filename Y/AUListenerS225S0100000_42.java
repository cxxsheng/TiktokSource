package Y;

import X.C20551215Nb;
import X.C20565715Sq;
import X.C20636415iJ;
import X.C207465160e;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.deepfeed.ui.DeepFeedProductBannerIndicatorAnimator;
import com.bytedance.android.shopping.deepfeed.weights.DeepFeedProductHeaderView;
import com.bytedance.android.shopping.infeed.ui.InFeedProductBannerIndicatorAnimator;
import com.bytedance.android.shopping.infeed.weights.InFeedProductHeaderView;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionLayout;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionZoomableControllerImp;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.im.sdk.view.growth.NumberSlipTextView;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeCancelableProgressDialog;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class AUListenerS225S0100000_42 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) throws NumberFormatException {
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
        }
    }

    public AUListenerS225S0100000_42(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$13(AUListenerS225S0100000_42 aUListenerS225S0100000_42, ValueAnimator valueAnimator) {
        ((AwemeCancelableProgressDialog) aUListenerS225S0100000_42.l0).mRootView.getLayoutParams().width = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        ((AwemeCancelableProgressDialog) aUListenerS225S0100000_42.l0).mRootView.requestLayout();
    }

    public static final void onAnimationUpdate$3(AUListenerS225S0100000_42 aUListenerS225S0100000_42, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        DeepFeedProductHeaderView deepFeedProductHeaderView = ((DeepFeedProductBannerIndicatorAnimator) aUListenerS225S0100000_42.l0).LIZ;
        deepFeedProductHeaderView.b.LIZJ(animation.getAnimatedFraction());
    }

    public static final void onAnimationUpdate$4(AUListenerS225S0100000_42 aUListenerS225S0100000_42, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        InFeedProductHeaderView inFeedProductHeaderView = ((InFeedProductBannerIndicatorAnimator) aUListenerS225S0100000_42.l0).LIZ;
        inFeedProductHeaderView.c.LIZJ(animation.getAnimatedFraction());
    }

    public static final void onAnimationUpdate$8(AUListenerS225S0100000_42 aUListenerS225S0100000_42, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DuxAvatar duxAvatar = ((C20636415iJ) aUListenerS225S0100000_42.l0).l;
        if (duxAvatar != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            duxAvatar.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS225S0100000_42 aUListenerS225S0100000_42, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DuxAvatar duxAvatar = ((C20636415iJ) aUListenerS225S0100000_42.l0).l;
        if (duxAvatar != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            duxAvatar.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS225S0100000_42 aUListenerS225S0100000_42, ValueAnimator it) {
        Integer num;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            SliceCardView slicecardview = ((C20565715Sq) aUListenerS225S0100000_42.l0).c;
            if (slicecardview != 0 && (layoutParams = slicecardview.getLayoutParams()) != null) {
                C20565715Sq c20565715Sq = (C20565715Sq) aUListenerS225S0100000_42.l0;
                layoutParams.height = num.intValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c20565715Sq.c, layoutParams);
            }
            Function1<? super Integer, Unit> function1 = ((C20565715Sq) aUListenerS225S0100000_42.l0).f4173m;
            if (function1 != null) {
                function1.invoke(num);
            }
        }
    }

    public static final void onAnimationUpdate$11(AUListenerS225S0100000_42 aUListenerS225S0100000_42, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            C20551215Nb c20551215Nb = (C20551215Nb) aUListenerS225S0100000_42.l0;
            float fFloatValue = f.floatValue();
            NumberSlipTextView numberSlipTextView = c20551215Nb.b;
            if (numberSlipTextView != null) {
                numberSlipTextView.setAlpha(fFloatValue);
            }
        }
    }

    public static final void onAnimationUpdate$12(AUListenerS225S0100000_42 aUListenerS225S0100000_42, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            C20551215Nb c20551215Nb = (C20551215Nb) aUListenerS225S0100000_42.l0;
            int iIntValue = num.intValue();
            NumberSlipTextView numberSlipTextView = c20551215Nb.b;
            if (numberSlipTextView != null) {
                numberSlipTextView.setTextColor(iIntValue);
            }
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS225S0100000_42 aUListenerS225S0100000_42, ValueAnimator it) {
        Integer num;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            SliceCardView slicecardview = ((C20565715Sq) aUListenerS225S0100000_42.l0).c;
            if (slicecardview != 0 && (layoutParams = slicecardview.getLayoutParams()) != null) {
                C20565715Sq c20565715Sq = (C20565715Sq) aUListenerS225S0100000_42.l0;
                layoutParams.height = num.intValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c20565715Sq.c, layoutParams);
            }
            Function1<? super Integer, Unit> function1 = ((C20565715Sq) aUListenerS225S0100000_42.l0).f4173m;
            if (function1 != null) {
                function1.invoke(num);
            }
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS225S0100000_42 aUListenerS225S0100000_42, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View viewCheckAndGetChildView = ((TransitionLayout) aUListenerS225S0100000_42.l0).checkAndGetChildView();
        if (viewCheckAndGetChildView == null) {
            return;
        }
        viewCheckAndGetChildView.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$7(AUListenerS225S0100000_42 aUListenerS225S0100000_42, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TransitionZoomableControllerImp transitionZoomableControllerImp = (TransitionZoomableControllerImp) aUListenerS225S0100000_42.l0;
        Iterator<TransitionListener> it2 = transitionZoomableControllerImp.transitionListeners.iterator();
        while (it2.hasNext()) {
            it2.next().onTransitionChanged(transitionZoomableControllerImp.transitionState, fFloatValue);
        }
    }

    public static final void onAnimationUpdate$10(AUListenerS225S0100000_42 aUListenerS225S0100000_42, ValueAnimator it) throws NumberFormatException {
        String string;
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((C207465160e) aUListenerS225S0100000_42.l0).LIZJ.getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue == null || (string = animatedValue.toString()) == null) {
            string = "0";
        }
        int i = Integer.parseInt(string);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("newWidth:");
        sb.append(i);
        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb));
        layoutParams.width = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((C207465160e) aUListenerS225S0100000_42.l0).LIZJ, layoutParams);
        ((C207465160e) aUListenerS225S0100000_42.l0).LIZIZ.setAlpha((r2.LJII - i) / r2.LJIIIIZZ);
    }

    public static final void onAnimationUpdate$5(AUListenerS225S0100000_42 aUListenerS225S0100000_42, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        View viewCheckAndGetChildView = ((TransitionLayout) aUListenerS225S0100000_42.l0).checkAndGetChildView();
        if (viewCheckAndGetChildView == null) {
            return;
        }
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TransitionLayout transitionLayout = (TransitionLayout) aUListenerS225S0100000_42.l0;
        Rect rect = transitionLayout.workingRect;
        Rect rect2 = transitionLayout.workingStartRect;
        int i = rect2.left;
        Rect rect3 = transitionLayout.endWorkingRect;
        rect.left = (int) (i + ((rect3.left - i) * fFloatValue));
        rect.top = (int) (rect2.top + ((rect3.top - r2) * fFloatValue));
        rect.right = (int) (rect2.right + ((rect3.right - r2) * fFloatValue));
        rect.bottom = (int) (rect2.bottom + ((rect3.bottom - r2) * fFloatValue));
        transitionLayout.transformView(rect, viewCheckAndGetChildView);
        TransitionLayout transitionLayout2 = (TransitionLayout) aUListenerS225S0100000_42.l0;
        Iterator<TransitionListener> it = transitionLayout2.transitionListeners.iterator();
        while (it.hasNext()) {
            it.next().onTransitionChanged(transitionLayout2.transitionState, fFloatValue);
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS225S0100000_42 aUListenerS225S0100000_42, ValueAnimator valueAnimator) {
        Object animatedValue;
        if (valueAnimator != null && (animatedValue = valueAnimator.getAnimatedValue()) != null) {
            float fFloatValue = ((Float) animatedValue).floatValue();
            com.bytedance.photodraweeview.transition.TransitionLayout transitionLayout = (com.bytedance.photodraweeview.transition.TransitionLayout) aUListenerS225S0100000_42.l0;
            Rect rect = transitionLayout.d;
            Rect rect2 = transitionLayout.a;
            int i = rect2.left;
            Rect rect3 = transitionLayout.b;
            rect.left = (int) (i + ((rect3.left - i) * fFloatValue));
            rect.top = (int) (rect2.top + ((rect3.top - r2) * fFloatValue));
            rect.right = (int) (rect2.right + ((rect3.right - r2) * fFloatValue));
            rect.bottom = (int) (rect2.bottom + ((rect3.bottom - r2) * fFloatValue));
            transitionLayout.LIZJ(rect);
            Iterator<com.bytedance.photodraweeview.transition.TransitionListener> it = ((com.bytedance.photodraweeview.transition.TransitionLayout) aUListenerS225S0100000_42.l0).l.iterator();
            while (it.hasNext()) {
                it.next().onTransitionChanged(((com.bytedance.photodraweeview.transition.TransitionLayout) aUListenerS225S0100000_42.l0).j, fFloatValue);
            }
            com.bytedance.photodraweeview.transition.TransitionLayout transitionLayout2 = (com.bytedance.photodraweeview.transition.TransitionLayout) aUListenerS225S0100000_42.l0;
            if (transitionLayout2.j == 2 && transitionLayout2.getDismissAnimationType() == 1) {
                ((com.bytedance.photodraweeview.transition.TransitionLayout) aUListenerS225S0100000_42.l0).setAlpha(1 - fFloatValue);
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
    }
}
