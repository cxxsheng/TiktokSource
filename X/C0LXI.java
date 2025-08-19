package X;

import androidx.lifecycle.ViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* renamed from: X.0LXI, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LXI extends ViewModel {
    public final MutableSharedFlow<AbstractC19346510fk> a;
    public final SharedFlow<AbstractC19346510fk> b;

    public C0LXI() {
        MutableSharedFlow<AbstractC19346510fk> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(1, 63, BufferOverflow.SUSPEND);
        this.a = MutableSharedFlow;
        this.b = FlowKt.asSharedFlow(MutableSharedFlow);
    }

    public final void Yk1(AbstractC19346510fk event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.a.tryEmit(event);
    }
}
