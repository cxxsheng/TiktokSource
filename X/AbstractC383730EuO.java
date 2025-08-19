package X;

import androidx.lifecycle.ViewModelKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0EuO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC383730EuO {
    public C383740EuP LIZ;

    public void LIZ() {
    }

    public void LIZLLL(C1212270hXi data, InterfaceC1184130goK interfaceC1184130goK, C881690Ybc c881690Ybc) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final CoroutineScope LIZJ() {
        CoroutineScope viewModelScope;
        C383740EuP c383740EuP = this.LIZ;
        if (c383740EuP == null || (viewModelScope = ViewModelKt.getViewModelScope(c383740EuP.LIZ)) == null) {
            return GlobalScope.INSTANCE;
        }
        return viewModelScope;
    }
}
