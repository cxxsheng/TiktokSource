package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qo6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1568390qo6 extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "loki_component_status";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Fragment fragmentLIZLLL;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        int iOptInt = params.optInt("status", -1);
        C1567810qnA c1567810qnA = this.LIZ;
        if (c1567810qnA != null && (fragmentLIZLLL = c1567810qnA.LIZLLL()) != null) {
            ((C13HO) ViewModelProviders.of(fragmentLIZLLL).get(C13HO.class)).a.postValue(Integer.valueOf(iOptInt));
            iReturn.onSuccess(null);
        } else {
            iReturn.onFailed(0, "loki context data is null");
        }
    }
}
