package X;

import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18yF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21499618yF extends AbstractC21494718xS {
    public final String LIZIZ = "mannor.openWeiXinMiniApp";

    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        InterfaceC21499718yG interfaceC21499718yG;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        if (mannorContextProviderFactory != null && (interfaceC21499718yG = (InterfaceC21499718yG) mannorContextProviderFactory.LIZIZ(InterfaceC21499718yG.class)) != null) {
            component.LJIIIZ().getType();
            interfaceC21499718yG.LIZ();
        }
    }
}
