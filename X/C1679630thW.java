package X;

import android.animation.Animator;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.feed.quick.presenter.QuestionnaireCardPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Function;
import kotlin.Pair;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0thW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1679630thW implements Observer, FunctionAdapter {
    public final /* synthetic */ QuestionnaireCardPresenter a;

    public C1679630thW(QuestionnaireCardPresenter questionnaireCardPresenter) {
        this.a = questionnaireCardPresenter;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.a, QuestionnaireCardPresenter.class, "onSelected", "onSelected(Z)V", 0);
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
        QuestionnaireCardPresenter questionnaireCardPresenter = this.a;
        if (zBooleanValue) {
            if (questionnaireCardPresenter.A && (viewLJJJJ = questionnaireCardPresenter.LJJJJ()) != null) {
                viewLJJJJ.setVisibility(8);
            }
            if (questionnaireCardPresenter.E) {
                if (questionnaireCardPresenter.LJJJIL() == QuestionnaireCardPresenter.State.AVAILABLE) {
                    FeedItemFragmentVM feedItemFragmentVM = questionnaireCardPresenter.u;
                    if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.v2) != null) {
                        Fragment fragment = questionnaireCardPresenter.g.fragment;
                        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
                        qLiveData2.observe(fragment, (Observer) questionnaireCardPresenter.L.getValue());
                        return;
                    }
                    return;
                }
                if (!questionnaireCardPresenter.A) {
                    return;
                }
                questionnaireCardPresenter.LJJJJZ(true);
                return;
            }
            return;
        }
        questionnaireCardPresenter.LJJJJZ(false);
        questionnaireCardPresenter.C = false;
        Animator animator = questionnaireCardPresenter.B;
        if (animator != null) {
            animator.end();
        }
        FeedItemFragmentVM feedItemFragmentVM2 = questionnaireCardPresenter.u;
        if (feedItemFragmentVM2 == null || (qLiveData = feedItemFragmentVM2.v2) == null) {
            return;
        }
        qLiveData.removeObserver((Observer) questionnaireCardPresenter.L.getValue());
    }
}
