package X;

import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.AiTextCardState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hRW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1208430hRW implements Observer, FunctionAdapter {
    public final /* synthetic */ BaseTextCardPresenter a;

    public C1208430hRW(BaseTextCardPresenter baseTextCardPresenter) {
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
        return new FunctionReferenceImpl(1, this.a, BaseTextCardPresenter.class, "onTextCardStateChange", "onTextCardStateChange(Lcom/ss/android/ugc/aweme/search/ai/specificbiz/container/card/quick/text/AiTextCardState;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        AiTextCardState p0 = (AiTextCardState) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.a.Y(p0);
    }
}
