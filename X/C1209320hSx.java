package X;

import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.search.ai.card.text.model.CachedStreamContent;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.AiTextMarkdownControlPresenter;
import java.util.List;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hSx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1209320hSx implements Observer, FunctionAdapter {
    public final /* synthetic */ AiTextMarkdownControlPresenter<S> a;

    public C1209320hSx(AiTextMarkdownControlPresenter<S> aiTextMarkdownControlPresenter) {
        this.a = aiTextMarkdownControlPresenter;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.a, AiTextMarkdownControlPresenter.class, "onAppendContent", "onAppendContent(Ljava/util/List;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        InterfaceC1209350hT0 interfaceC1209350hT0;
        List<C1205890hNQ> streamData;
        CachedStreamContent cachedStreamContentA0;
        List p0 = (List) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        AiTextMarkdownControlPresenter<S> aiTextMarkdownControlPresenter = this.a;
        aiTextMarkdownControlPresenter.getClass();
        if (!p0.isEmpty()) {
            C1209290hSu c1209290hSu = (C1209290hSu) aiTextMarkdownControlPresenter.b;
            if (c1209290hSu != null && (interfaceC1209350hT0 = c1209290hSu.i) != null && (streamData = interfaceC1209350hT0.getStreamData()) != null && (cachedStreamContentA0 = aiTextMarkdownControlPresenter.a0()) != null) {
                cachedStreamContentA0.LJII(streamData);
            }
            aiTextMarkdownControlPresenter.e0(false);
        }
    }
}
