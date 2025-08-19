package X;

import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18xh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21496218xh extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.showNativeButton";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        InterfaceC1673120tX1 interfaceC1673120tX1;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        if (mannorContextProviderFactory != null && (interfaceC1673120tX1 = (InterfaceC1673120tX1) mannorContextProviderFactory.LIZIZ(InterfaceC1673120tX1.class)) != null) {
            component.LJIIIZ().getType();
            interfaceC1673120tX1.LIZ(params, iReturn);
        }
    }
}
