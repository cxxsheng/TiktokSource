package X;

import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.copilot.presenter.AiCopilotDisplayPresenter;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hSd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1209120hSd implements Observer, FunctionAdapter {
    public final /* synthetic */ AiCopilotDisplayPresenter<S> a;

    public C1209120hSd(AiCopilotDisplayPresenter<S> aiCopilotDisplayPresenter) {
        this.a = aiCopilotDisplayPresenter;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.a, AiCopilotDisplayPresenter.class, "onCopilotContentChange", "onCopilotContentChange(Lcom/ss/android/ugc/aweme/search/module/copilot/AiCopilotContent;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.a.a0((C1209030hSU) obj);
    }
}
