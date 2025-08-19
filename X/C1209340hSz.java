package X;

import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.BaseAiTextPresenter;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.viewmodel.AiTextRenderState;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hSz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1209340hSz implements Observer, FunctionAdapter {
    public final /* synthetic */ BaseAiTextPresenter<S> a;

    public C1209340hSz(BaseAiTextPresenter<S> baseAiTextPresenter) {
        this.a = baseAiTextPresenter;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.a, BaseAiTextPresenter.class, "onRenderStateChanged", "onRenderStateChanged(Lcom/ss/android/ugc/aweme/search/ai/commonbiz/component/text/viewmodel/AiTextRenderState;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        AiTextRenderState p0 = (AiTextRenderState) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.a.Y(p0);
    }
}
