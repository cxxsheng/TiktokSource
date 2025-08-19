package X;

import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* renamed from: X.0Ef0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374190Ef0 extends AbstractC374180Eez<C844730WyC> {
    public final MutableSharedFlow<C844730WyC> b = SharedFlowKt.MutableSharedFlow(1, 63, BufferOverflow.SUSPEND);

    @Override // X.AbstractC374180Eez
    public final MutableSharedFlow<C844730WyC> Yk1() {
        return this.b;
    }
}
