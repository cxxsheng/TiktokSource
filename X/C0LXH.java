package X;

import androidx.lifecycle.ViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0LXH, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LXH extends ViewModel {
    public final MutableStateFlow<C2237841Cbb> a;
    public final StateFlow<C2237841Cbb> b;

    public C0LXH(C2237841Cbb defaultState) {
        Intrinsics.checkNotNullParameter(defaultState, "defaultState");
        MutableStateFlow<C2237841Cbb> MutableStateFlow = StateFlowKt.MutableStateFlow(defaultState);
        this.a = MutableStateFlow;
        this.b = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final void setState(Function1<? super C2237841Cbb, C2237841Cbb> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        MutableStateFlow<C2237841Cbb> mutableStateFlow = this.a;
        mutableStateFlow.tryEmit(block.invoke(mutableStateFlow.getValue()));
    }
}
