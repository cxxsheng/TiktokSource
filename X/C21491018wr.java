package X;

import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18wr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21491018wr extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.getLivePreviewDuration";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        InterfaceC21386218fx interfaceC21386218fx;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        if (mannorContextProviderFactory != null && (interfaceC21386218fx = (InterfaceC21386218fx) mannorContextProviderFactory.LIZIZ(InterfaceC21386218fx.class)) != null) {
            interfaceC21386218fx.LIZ(iReturn);
        }
    }
}
