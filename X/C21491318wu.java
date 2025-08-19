package X;

import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18wu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21491318wu extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.getAppInfo";
    }

    public final JSONObject LIZJ(JSONObject params) {
        InterfaceC21491418wv interfaceC21491418wv;
        JSONObject jSONObjectLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        if (mannorContextProviderFactory == null || (interfaceC21491418wv = (InterfaceC21491418wv) mannorContextProviderFactory.LIZIZ(InterfaceC21491418wv.class)) == null || (jSONObjectLIZ = interfaceC21491418wv.LIZ(params)) == null) {
            return new JSONObject();
        }
        return jSONObjectLIZ;
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        JSONObject jSONObject;
        InterfaceC21491418wv interfaceC21491418wv;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        if (mannorContextProviderFactory == null || (interfaceC21491418wv = (InterfaceC21491418wv) mannorContextProviderFactory.LIZIZ(InterfaceC21491418wv.class)) == null || (jSONObject = interfaceC21491418wv.LIZ(params)) == null) {
            jSONObject = new JSONObject();
        }
        iReturn.onRawSuccess(jSONObject);
    }
}
