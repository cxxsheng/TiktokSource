package X;

import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.presenter.BaseQueryCardPresenter;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hNn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1206120hNn implements Observer, FunctionAdapter {
    public final /* synthetic */ BaseQueryCardPresenter a;

    public C1206120hNn(BaseQueryCardPresenter baseQueryCardPresenter) {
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
        return new FunctionReferenceImpl(1, this.a, BaseQueryCardPresenter.class, "onAppendEventNotify", "onAppendEventNotify(Lcom/ss/android/ugc/aweme/search/ai/specificbiz/container/card/query/v2/viewmodule/QueryBindingStateViewModel$AppendEvent;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C1205740hNB p0 = (C1205740hNB) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.a.X(p0);
    }
}
