package X;

import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18y0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21498118y0 extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.tryOpenApp";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        C21505818zF c21505818zF;
        InterfaceC21498218y1 interfaceC21498218y1;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        if (mannorContextProviderFactory == null) {
            c21505818zF = null;
        } else {
            c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class);
        }
        MannorContextProviderFactory mannorContextProviderFactory2 = this.LIZ;
        if (mannorContextProviderFactory2 != null && (interfaceC21498218y1 = (InterfaceC21498218y1) mannorContextProviderFactory2.LIZIZ(InterfaceC21498218y1.class)) != null) {
            C21502818yl.LJ(component, c21505818zF);
            interfaceC21498218y1.LIZ();
        }
    }
}
