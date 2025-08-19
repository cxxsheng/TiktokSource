package X;

import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* renamed from: X.091b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23460091b {
    public static C23459091a LIZ() {
        BufferOverflow bufferOverflow = BufferOverflow.DROP_OLDEST;
        return new C23459091a(SharedFlowKt.MutableSharedFlow(0, 63, bufferOverflow), SharedFlowKt.MutableSharedFlow(1, 63, bufferOverflow));
    }
}
