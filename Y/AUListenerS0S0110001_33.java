package Y;

import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedRecommendFeedbackCardPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.QuestionnaireCardPresenter;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes28.dex */
public class AUListenerS0S0110001_33 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f2;
    public Object l0;
    public boolean z1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS0S0110001_33 aUListenerS0S0110001_33, ValueAnimator it) {
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 550;
        }
        float f = 1;
        ((QuestionnaireCardPresenter) aUListenerS0S0110001_33.l0).getView().setAlpha(f - RangesKt___RangesKt.coerceIn(QuestionnaireCardPresenter.P.getInterpolation(RangesKt___RangesKt.coerceIn(iIntValue / 333.0f, 0.0f, 1.0f)), 0.0f, 1.0f));
        if (iIntValue > 183) {
            int i = iIntValue - 183;
            Iterator<View> it2 = ((QuestionnaireCardPresenter) aUListenerS0S0110001_33.l0).v.iterator();
            while (it2.hasNext()) {
                it2.next().setAlpha(RangesKt___RangesKt.coerceIn(QuestionnaireCardPresenter.P.getInterpolation(RangesKt___RangesKt.coerceIn(i / 267.0f, 0.0f, 1.0f)), 0.0f, 1.0f));
            }
            if (aUListenerS0S0110001_33.z1 && i > 17) {
                int i2 = i - 17;
                View viewLJJJJ = ((QuestionnaireCardPresenter) aUListenerS0S0110001_33.l0).LJJJJ();
                if (viewLJJJJ != null) {
                    viewLJJJJ.setAlpha(RangesKt___RangesKt.coerceIn(QuestionnaireCardPresenter.P.getInterpolation(RangesKt___RangesKt.coerceIn(i2 / 350.0f, 0.0f, 1.0f)), 0.0f, 1.0f));
                }
                float fCoerceIn = (f - RangesKt___RangesKt.coerceIn(QuestionnaireCardPresenter.f10052O.getInterpolation(RangesKt___RangesKt.coerceIn(i2 / 350.0f, 0.0f, 1.0f)), 0.0f, 1.0f)) * aUListenerS0S0110001_33.f2;
                QuestionnaireCardPresenter questionnaireCardPresenter = (QuestionnaireCardPresenter) aUListenerS0S0110001_33.l0;
                Iterator<View> it3 = questionnaireCardPresenter.v.iterator();
                while (it3.hasNext()) {
                    it3.next().setTranslationY(fCoerceIn);
                    View view = questionnaireCardPresenter.w;
                    if (view != null) {
                        view.setTranslationY(fCoerceIn);
                    }
                    View viewLJJJJ2 = questionnaireCardPresenter.LJJJJ();
                    if (viewLJJJJ2 != null) {
                        viewLJJJJ2.setTranslationY(fCoerceIn);
                    }
                }
            }
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0110001_33 aUListenerS0S0110001_33, ValueAnimator it) {
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 550;
        }
        float f = 1;
        ((FeedRecommendFeedbackCardPresenter) aUListenerS0S0110001_33.l0).getView().setAlpha(f - RangesKt___RangesKt.coerceIn(FeedRecommendFeedbackCardPresenter.L.getInterpolation(RangesKt___RangesKt.coerceIn(iIntValue / 333.0f, 0.0f, 1.0f)), 0.0f, 1.0f));
        if (iIntValue > 183) {
            int i = iIntValue - 183;
            Iterator<View> it2 = ((FeedRecommendFeedbackCardPresenter) aUListenerS0S0110001_33.l0).v.iterator();
            while (it2.hasNext()) {
                it2.next().setAlpha(RangesKt___RangesKt.coerceIn(FeedRecommendFeedbackCardPresenter.L.getInterpolation(RangesKt___RangesKt.coerceIn(i / 267.0f, 0.0f, 1.0f)), 0.0f, 1.0f));
            }
            if (aUListenerS0S0110001_33.z1 && i > 17) {
                int i2 = i - 17;
                View viewLJJJJ = ((FeedRecommendFeedbackCardPresenter) aUListenerS0S0110001_33.l0).LJJJJ();
                if (viewLJJJJ != null) {
                    viewLJJJJ.setAlpha(RangesKt___RangesKt.coerceIn(FeedRecommendFeedbackCardPresenter.L.getInterpolation(RangesKt___RangesKt.coerceIn(i2 / 350.0f, 0.0f, 1.0f)), 0.0f, 1.0f));
                }
                float fCoerceIn = (f - RangesKt___RangesKt.coerceIn(FeedRecommendFeedbackCardPresenter.K.getInterpolation(RangesKt___RangesKt.coerceIn(i2 / 350.0f, 0.0f, 1.0f)), 0.0f, 1.0f)) * aUListenerS0S0110001_33.f2;
                FeedRecommendFeedbackCardPresenter feedRecommendFeedbackCardPresenter = (FeedRecommendFeedbackCardPresenter) aUListenerS0S0110001_33.l0;
                Iterator<View> it3 = feedRecommendFeedbackCardPresenter.v.iterator();
                while (it3.hasNext()) {
                    it3.next().setTranslationY(fCoerceIn);
                    View view = feedRecommendFeedbackCardPresenter.w;
                    if (view != null) {
                        view.setTranslationY(fCoerceIn);
                    }
                    View viewLJJJJ2 = feedRecommendFeedbackCardPresenter.LJJJJ();
                    if (viewLJJJJ2 != null) {
                        viewLJJJJ2.setTranslationY(fCoerceIn);
                    }
                }
            }
        }
    }

    public AUListenerS0S0110001_33(Object obj, boolean z, float f, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
        this.f2 = f;
    }
}
