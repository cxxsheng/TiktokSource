package X;

import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0Ld7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC551380Ld7 extends C0LOB implements InterfaceC551310Ld0 {
    public final MutableStateFlow<Boolean> b;
    public final MutableStateFlow c;

    public void LJIJJ() {
    }

    public final void LJIJJLI() {
        this.b.setValue(Boolean.TRUE);
    }

    public AbstractC551380Ld7() {
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.b = MutableStateFlow;
        this.c = MutableStateFlow;
    }
}
