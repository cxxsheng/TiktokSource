package X;

import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiStreamState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hRV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1208420hRV implements Observer, FunctionAdapter {
    public final /* synthetic */ BaseTextCardPresenter a;

    public C1208420hRV(BaseTextCardPresenter baseTextCardPresenter) {
        this.a = baseTextCardPresenter;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.a, BaseTextCardPresenter.class, "onStreamStateChange", "onStreamStateChange(Lcom/ss/android/ugc/aweme/search/ai/specificbiz/bizmodule/chat/viewmodel/AiStreamState;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        AiStreamState p0 = (AiStreamState) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.a.X(p0);
    }
}
