package X;

import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18xg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21496118xg extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "m.getContentProgress";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        C21505818zF c21505818zF;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        Object objLIZIZ = null;
        if (mannorContextProviderFactory != null) {
            objLIZIZ = mannorContextProviderFactory.LIZIZ(C21505818zF.class);
        }
        if (objLIZIZ == null) {
            iReturn.onFailed(0, "get context error");
            return;
        }
        MannorContextProviderFactory mannorContextProviderFactory2 = this.LIZ;
        if (mannorContextProviderFactory2 != null && (c21505818zF = (C21505818zF) mannorContextProviderFactory2.LIZIZ(C21505818zF.class)) != null && c21505818zF.LIZIZ != null) {
            iReturn.onFailed(0, "can't get progress time");
        } else {
            iReturn.onFailed(0, "ad_data is empty");
        }
    }
}
