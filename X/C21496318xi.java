package X;

import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18xi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21496318xi extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.setFeedVideoStatus";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        InterfaceC880320YYp interfaceC880320YYp;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        if (mannorContextProviderFactory != null && (interfaceC880320YYp = (InterfaceC880320YYp) mannorContextProviderFactory.LIZIZ(InterfaceC880320YYp.class)) != null) {
            component.LJIIIZ().getType();
            interfaceC880320YYp.LIZ(params, iReturn);
        }
    }
}
