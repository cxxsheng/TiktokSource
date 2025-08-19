package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lhq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC554310Lhq<K extends FlowAwemeSet> extends BaseDataFlowViewModel<Aweme, K> {
    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC554310Lhq(C554320Lhr config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
    }
}
