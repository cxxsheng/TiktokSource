package X;

import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18yP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21500618yP extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.destroy";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        InterfaceC21500718yQ interfaceC21500718yQ;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        component.destroy();
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        if (mannorContextProviderFactory != null && (interfaceC21500718yQ = (InterfaceC21500718yQ) mannorContextProviderFactory.LIZIZ(InterfaceC21500718yQ.class)) != null) {
            component.LJIIIZ().getType();
            interfaceC21500718yQ.onDestroy();
        }
    }
}
