package X;

import android.view.View;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.error.presenter.AiErrorRetryPresenter;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hSG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1208890hSG implements Observer, FunctionAdapter {
    public final /* synthetic */ AiErrorRetryPresenter<S> a;

    public C1208890hSG(AiErrorRetryPresenter<S> aiErrorRetryPresenter) {
        this.a = aiErrorRetryPresenter;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.a, AiErrorRetryPresenter.class, "onShowRetryChanged", "onShowRetryChanged(Z)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        AiErrorRetryPresenter<S> aiErrorRetryPresenter = this.a;
        if (zBooleanValue) {
            View view = (View) aiErrorRetryPresenter.f.getValue();
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = (View) aiErrorRetryPresenter.f.getValue();
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }
}
