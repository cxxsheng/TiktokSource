package X;

import androidx.lifecycle.ViewModelKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0EuS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC383770EuS {
    public C383780EuT LIZ;

    public void LJIIIIZZ() {
    }

    public void LJIIJ(C1212290hXk data, InterfaceC1217010hfM interfaceC1217010hfM) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final CoroutineScope LJIIIZ() {
        CoroutineScope viewModelScope;
        C383780EuT c383780EuT = this.LIZ;
        if (c383780EuT == null || (viewModelScope = ViewModelKt.getViewModelScope(c383780EuT.LIZ)) == null) {
            return GlobalScope.INSTANCE;
        }
        return viewModelScope;
    }
}
