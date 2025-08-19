package X;

import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* renamed from: X.0XJz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851040XJz<State> {
    public final State LIZ;
    public final AtomicReference<State> LIZIZ;
    public final MutableSharedFlow<State> LIZJ;

    public C851040XJz(State state) {
        this.LIZ = state;
        this.LIZIZ = new AtomicReference<>(state);
        MutableSharedFlow<State> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(1, 63, BufferOverflow.SUSPEND);
        MutableSharedFlow.tryEmit(state);
        this.LIZJ = MutableSharedFlow;
    }
}
