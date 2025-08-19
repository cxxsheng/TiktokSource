package Y;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedRecommendFeedbackCardPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.QuestionnaireCardPresenter;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;

/* loaded from: classes28.dex */
public class AUListenerS0S0111002_33 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f3;
    public float f4;
    public int i2;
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

    public static final void onAnimationUpdate$0(AUListenerS0S0111002_33 aUListenerS0S0111002_33, ValueAnimator it) {
        int iIntValue;
        int i;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 716;
        }
        Iterator<View> it2 = ((FeedRecommendFeedbackCardPresenter) aUListenerS0S0111002_33.l0).v.iterator();
        while (it2.hasNext()) {
            it2.next().setAlpha(1.0f - RangesKt___RangesKt.coerceIn(FeedRecommendFeedbackCardPresenter.K.getInterpolation(RangesKt___RangesKt.coerceIn(iIntValue / 533.0f, 0.0f, 1.0f)), 0.0f, 1.0f));
        }
        if (aUListenerS0S0111002_33.z1) {
            View viewLJJJJ = ((FeedRecommendFeedbackCardPresenter) aUListenerS0S0111002_33.l0).LJJJJ();
            if (viewLJJJJ != null) {
                viewLJJJJ.setAlpha(1.0f - RangesKt___RangesKt.coerceIn(FeedRecommendFeedbackCardPresenter.K.getInterpolation(RangesKt___RangesKt.coerceIn(iIntValue / 250.0f, 0.0f, 1.0f)), 0.0f, 1.0f));
            }
            float fCoerceIn = RangesKt___RangesKt.coerceIn(FeedRecommendFeedbackCardPresenter.K.getInterpolation(RangesKt___RangesKt.coerceIn(iIntValue / 450.0f, 0.0f, 1.0f)), 0.0f, 1.0f) * aUListenerS0S0111002_33.i2;
            FeedRecommendFeedbackCardPresenter feedRecommendFeedbackCardPresenter = (FeedRecommendFeedbackCardPresenter) aUListenerS0S0111002_33.l0;
            View viewLJJJJ2 = feedRecommendFeedbackCardPresenter.LJJJJ();
            if (viewLJJJJ2 != null) {
                viewLJJJJ2.setTranslationY(fCoerceIn);
            }
            View view = feedRecommendFeedbackCardPresenter.w;
            if (view != null) {
                view.setTranslationY(fCoerceIn);
            }
            Iterator<View> it3 = feedRecommendFeedbackCardPresenter.v.iterator();
            while (it3.hasNext()) {
                it3.next().setTranslationY(fCoerceIn);
            }
        }
        if (iIntValue > 183) {
            int i2 = iIntValue - 183;
            float f = 1;
            float f2 = i2;
            ((FeedRecommendFeedbackCardPresenter) aUListenerS0S0111002_33.l0).getView().setTranslationY((f - RangesKt___RangesKt.coerceIn(FeedRecommendFeedbackCardPresenter.L.getInterpolation(RangesKt___RangesKt.coerceIn(f2 / 367.0f, 0.0f, 1.0f)), 0.0f, 1.0f)) * aUListenerS0S0111002_33.f3);
            ((FeedRecommendFeedbackCardPresenter) aUListenerS0S0111002_33.l0).getView().setAlpha(RangesKt___RangesKt.coerceIn(FeedRecommendFeedbackCardPresenter.K.getInterpolation(RangesKt___RangesKt.coerceIn(f2 / 533.0f, 0.0f, 1.0f)), 0.0f, 1.0f));
            View view2 = ((FeedRecommendFeedbackCardPresenter) aUListenerS0S0111002_33.l0).getView();
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
            Sequence<View> children = ViewGroupKt.getChildren((ViewGroup) view2);
            float f3 = aUListenerS0S0111002_33.f4;
            int i3 = 0;
            for (View view3 : children) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View view4 = view3;
                if (i3 != 0 && i2 > (i = (i3 - 1) * 30)) {
                    float f4 = (i2 - i) / 367.0f;
                    view4.setTranslationY((f - RangesKt___RangesKt.coerceIn(FeedRecommendFeedbackCardPresenter.L.getInterpolation(RangesKt___RangesKt.coerceIn(f4, 0.0f, 1.0f)), 0.0f, 1.0f)) * f3);
                    view4.setAlpha(RangesKt___RangesKt.coerceIn(FeedRecommendFeedbackCardPresenter.K.getInterpolation(RangesKt___RangesKt.coerceIn(f4, 0.0f, 1.0f)), 0.0f, 1.0f));
                }
                i3 = i4;
            }
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0111002_33 aUListenerS0S0111002_33, ValueAnimator it) {
        int iIntValue;
        int i;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 716;
        }
        Iterator<View> it2 = ((QuestionnaireCardPresenter) aUListenerS0S0111002_33.l0).v.iterator();
        while (it2.hasNext()) {
            it2.next().setAlpha(1.0f - RangesKt___RangesKt.coerceIn(QuestionnaireCardPresenter.f10052O.getInterpolation(RangesKt___RangesKt.coerceIn(iIntValue / 533.0f, 0.0f, 1.0f)), 0.0f, 1.0f));
        }
        if (aUListenerS0S0111002_33.z1) {
            View viewLJJJJ = ((QuestionnaireCardPresenter) aUListenerS0S0111002_33.l0).LJJJJ();
            if (viewLJJJJ != null) {
                viewLJJJJ.setAlpha(1.0f - RangesKt___RangesKt.coerceIn(QuestionnaireCardPresenter.f10052O.getInterpolation(RangesKt___RangesKt.coerceIn(iIntValue / 250.0f, 0.0f, 1.0f)), 0.0f, 1.0f));
            }
            float fCoerceIn = RangesKt___RangesKt.coerceIn(QuestionnaireCardPresenter.f10052O.getInterpolation(RangesKt___RangesKt.coerceIn(iIntValue / 450.0f, 0.0f, 1.0f)), 0.0f, 1.0f) * aUListenerS0S0111002_33.i2;
            QuestionnaireCardPresenter questionnaireCardPresenter = (QuestionnaireCardPresenter) aUListenerS0S0111002_33.l0;
            View viewLJJJJ2 = questionnaireCardPresenter.LJJJJ();
            if (viewLJJJJ2 != null) {
                viewLJJJJ2.setTranslationY(fCoerceIn);
            }
            View view = questionnaireCardPresenter.w;
            if (view != null) {
                view.setTranslationY(fCoerceIn);
            }
            Iterator<View> it3 = questionnaireCardPresenter.v.iterator();
            while (it3.hasNext()) {
                it3.next().setTranslationY(fCoerceIn);
            }
        }
        if (iIntValue > 183) {
            int i2 = iIntValue - 183;
            float f = 1;
            float f2 = i2;
            ((QuestionnaireCardPresenter) aUListenerS0S0111002_33.l0).getView().setTranslationY((f - RangesKt___RangesKt.coerceIn(QuestionnaireCardPresenter.P.getInterpolation(RangesKt___RangesKt.coerceIn(f2 / 367.0f, 0.0f, 1.0f)), 0.0f, 1.0f)) * aUListenerS0S0111002_33.f3);
            ((QuestionnaireCardPresenter) aUListenerS0S0111002_33.l0).getView().setAlpha(RangesKt___RangesKt.coerceIn(QuestionnaireCardPresenter.f10052O.getInterpolation(RangesKt___RangesKt.coerceIn(f2 / 533.0f, 0.0f, 1.0f)), 0.0f, 1.0f));
            View view2 = ((QuestionnaireCardPresenter) aUListenerS0S0111002_33.l0).getView();
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
            Sequence<View> children = ViewGroupKt.getChildren((ViewGroup) view2);
            float f3 = aUListenerS0S0111002_33.f4;
            int i3 = 0;
            for (View view3 : children) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View view4 = view3;
                if (i3 != 0 && i2 > (i = (i3 - 1) * 30)) {
                    float f4 = (i2 - i) / 367.0f;
                    view4.setTranslationY((f - RangesKt___RangesKt.coerceIn(QuestionnaireCardPresenter.P.getInterpolation(RangesKt___RangesKt.coerceIn(f4, 0.0f, 1.0f)), 0.0f, 1.0f)) * f3);
                    view4.setAlpha(RangesKt___RangesKt.coerceIn(QuestionnaireCardPresenter.f10052O.getInterpolation(RangesKt___RangesKt.coerceIn(f4, 0.0f, 1.0f)), 0.0f, 1.0f));
                }
                i3 = i4;
            }
        }
    }

    public AUListenerS0S0111002_33(Object obj, boolean z, int i, float f, float f2, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.z1 = z;
        this.i2 = i;
        this.f3 = f;
        this.f4 = f2;
    }
}
