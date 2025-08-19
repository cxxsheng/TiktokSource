package X;

import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.BaseQueryCardPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.viewmodule.QueryBindingStateViewModel;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hNo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1206130hNo implements Observer, FunctionAdapter {
    public final /* synthetic */ BaseQueryCardPresenter a;

    public C1206130hNo(BaseQueryCardPresenter baseQueryCardPresenter) {
        this.a = baseQueryCardPresenter;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.a, BaseQueryCardPresenter.class, "onBindStateChange", "onBindStateChange(Lcom/ss/android/ugc/aweme/search/ai/specificbiz/container/card/query/v2/viewmodule/QueryBindingStateViewModel$BindStat;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        QueryBindingStateViewModel.BindStat p0 = (QueryBindingStateViewModel.BindStat) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.a.Y(p0);
    }
}
