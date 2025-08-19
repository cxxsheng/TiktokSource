package X;

import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.AiCardAttachPresenter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hRu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208670hRu<S, T> extends C1208680hRv<S, T> {
    @Override // X.C1208680hRv, X.InterfaceC1208740hS1
    public final List<QPresenter> LIZIZ() {
        List<QPresenter> arrayList;
        List<QPresenter> list = this.LIZIZ;
        if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(new AiCardAttachPresenter());
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1208670hRu(InterfaceC1208760hS3 transformer) {
        super(transformer, null);
        Intrinsics.checkNotNullParameter(transformer, "transformer");
    }
}
