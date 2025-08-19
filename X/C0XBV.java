package X;

import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0XBV, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XBV {
    public final MutableStateFlow<Boolean> LIZ;
    public final MutableStateFlow LIZIZ;
    public final MutableStateFlow<String> LIZJ;
    public final MutableStateFlow LIZLLL;

    public C0XBV() {
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.LIZ = MutableStateFlow;
        this.LIZIZ = MutableStateFlow;
        MutableStateFlow<String> MutableStateFlow2 = StateFlowKt.MutableStateFlow("");
        this.LIZJ = MutableStateFlow2;
        this.LIZLLL = MutableStateFlow2;
    }
}
