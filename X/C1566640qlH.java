package X;

import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qlH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566640qlH extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.feedAdTagClick";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        InterfaceC1566620qlF interfaceC1566620qlF;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        if (mannorContextProviderFactory != null && (interfaceC1566620qlF = (InterfaceC1566620qlF) mannorContextProviderFactory.LIZIZ(InterfaceC1566620qlF.class)) != null) {
            component.LJIIIZ().getType();
            interfaceC1566620qlF.LIZ(params, iReturn);
        }
    }
}
