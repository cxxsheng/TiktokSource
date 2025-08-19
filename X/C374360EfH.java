package X;

import X.InterfaceC373960Eed;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* renamed from: X.0EfH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374360EfH<S extends InterfaceC373960Eed> {
    public final MutableSharedFlow<S> LIZ;
    public volatile S LIZIZ;
    public final SharedFlow<S> LIZJ;

    public C374360EfH(S initialState, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(scope, "scope");
        MutableSharedFlow<S> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(1, 63, BufferOverflow.SUSPEND);
        MutableSharedFlow.tryEmit(initialState);
        this.LIZ = MutableSharedFlow;
        this.LIZIZ = initialState;
        this.LIZJ = FlowKt.asSharedFlow(MutableSharedFlow);
    }
}
