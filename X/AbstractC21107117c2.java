package X;

import X.InterfaceC289520BGh;
import com.bytedance.android.anya.MVIState;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17c2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21107117c2<SUPER_STATE extends MVIState<SUPER_STATE>, STATE extends MVIState<STATE>, ACTION extends InterfaceC289520BGh> extends AbstractC21113417d3<SUPER_STATE, STATE, ACTION> {
    @Override // com.bytedance.android.anya.BaseMVIComposableViewModel, com.bytedance.android.anya.BaseMVIViewModel
    public final boolean LJJIIZ(ACTION action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC21107117c2(Collection<? extends InterfaceC21107017c1<STATE, ?, ?>> childNodes) {
        super(childNodes);
        Intrinsics.checkNotNullParameter(childNodes, "childNodes");
    }
}
