package X;

import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18yI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21499918yI extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.openEcomSchema";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        InterfaceC21500018yJ interfaceC21500018yJ;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        if (mannorContextProviderFactory != null && (interfaceC21500018yJ = (InterfaceC21500018yJ) mannorContextProviderFactory.LIZIZ(InterfaceC21500018yJ.class)) != null) {
            component.LJIIIZ().getType();
            interfaceC21500018yJ.open();
        }
    }
}
