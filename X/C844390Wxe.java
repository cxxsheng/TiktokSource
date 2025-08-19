package X;

import com.bytedance.ies.ugc.aweme.classroom.datasource.InitialRequestEvent;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* renamed from: X.0Wxe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844390Wxe extends AbstractC374180Eez<InitialRequestEvent> {
    public final MutableSharedFlow<InitialRequestEvent> b = SharedFlowKt.MutableSharedFlow(1, 63, BufferOverflow.SUSPEND);

    @Override // X.AbstractC374180Eez
    public final MutableSharedFlow<InitialRequestEvent> Yk1() {
        return this.b;
    }
}
