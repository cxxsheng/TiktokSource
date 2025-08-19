package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qoZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1568680qoZ extends AbstractC1569050qpA {
    public final String LIZIZ = "hideLivePreviewInfo";

    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Fragment fragmentLIZLLL;
        C1568730qoe c1568730qoe;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C1567810qnA c1567810qnA = this.LIZ;
        if (c1567810qnA != null) {
            fragmentLIZLLL = c1567810qnA.LIZLLL();
        } else {
            fragmentLIZLLL = null;
        }
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragmentLIZLLL, null, true);
        if (viewModelProviderLIZ != null && (c1568730qoe = (C1568730qoe) viewModelProviderLIZ.get(C1568730qoe.class)) != null) {
            c1568730qoe.b.setValue(new C1568720qod(false, component.LJIIIZ().getComponentId()));
        } else {
            iReturn.onFailed(-1, "vm is null");
        }
    }
}
