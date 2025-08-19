package X;

import android.animation.Animator;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedRecommendFeedbackCardPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Function;
import kotlin.Pair;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0thT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1679600thT implements Observer, FunctionAdapter {
    public final /* synthetic */ FeedRecommendFeedbackCardPresenter a;

    public C1679600thT(FeedRecommendFeedbackCardPresenter feedRecommendFeedbackCardPresenter) {
        this.a = feedRecommendFeedbackCardPresenter;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.a, FeedRecommendFeedbackCardPresenter.class, "onSelected", "onSelected(Z)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        QLiveData<Pair<Float, String>> qLiveData;
        QLiveData<Pair<Float, String>> qLiveData2;
        View viewLJJJJ;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FeedRecommendFeedbackCardPresenter feedRecommendFeedbackCardPresenter = this.a;
        if (zBooleanValue) {
            if (feedRecommendFeedbackCardPresenter.A && (viewLJJJJ = feedRecommendFeedbackCardPresenter.LJJJJ()) != null) {
                viewLJJJJ.setVisibility(8);
            }
            if (feedRecommendFeedbackCardPresenter.LJJJIL() == FeedRecommendFeedbackCardPresenter.State.AVAILABLE) {
                FeedItemFragmentVM feedItemFragmentVM = feedRecommendFeedbackCardPresenter.u;
                if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.v2) != null) {
                    Fragment fragment = feedRecommendFeedbackCardPresenter.g.fragment;
                    Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
                    qLiveData2.observe(fragment, (Observer) feedRecommendFeedbackCardPresenter.H.getValue());
                    return;
                }
                return;
            }
            if (!feedRecommendFeedbackCardPresenter.A) {
                return;
            }
            feedRecommendFeedbackCardPresenter.LJJJJLL(true);
            return;
        }
        feedRecommendFeedbackCardPresenter.LJJJJLL(false);
        feedRecommendFeedbackCardPresenter.C = false;
        Animator animator = feedRecommendFeedbackCardPresenter.B;
        if (animator != null) {
            animator.end();
        }
        FeedItemFragmentVM feedItemFragmentVM2 = feedRecommendFeedbackCardPresenter.u;
        if (feedItemFragmentVM2 == null || (qLiveData = feedItemFragmentVM2.v2) == null) {
            return;
        }
        qLiveData.removeObserver((Observer) feedRecommendFeedbackCardPresenter.H.getValue());
    }
}
