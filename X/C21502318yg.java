package X;

import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18yg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21502318yg extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "m.changeComponentStatus";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) throws JSONException {
        C21505818zF c21505818zF;
        C21510218zx c21510218zx;
        C21510218zx c21510218zx2;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        MannorContextProviderFactory mannorContextProviderFactory2 = null;
        if (mannorContextProviderFactory == null) {
            c21505818zF = null;
        } else {
            c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class);
        }
        String strOptString = params.optString("status");
        if (Intrinsics.areEqual(strOptString, "show")) {
            IComponentView iComponentViewLJIIJ = component.LJIIJ();
            if (iComponentViewLJIIJ != null) {
                iComponentViewLJIIJ.setVisible(true);
            }
            C21506218zJ c21506218zJ = new C21506218zJ();
            if (c21505818zF != null && (c21510218zx2 = c21505818zF.LJIILL) != null) {
                mannorContextProviderFactory2 = c21510218zx2.LIZIZ;
            }
            c21506218zJ.LIZ(mannorContextProviderFactory2);
            c21506218zJ.LIZIZ(component, params, iReturn);
            return;
        }
        if (!Intrinsics.areEqual(strOptString, "hide")) {
            return;
        }
        C21506418zL c21506418zL = new C21506418zL();
        if (c21505818zF != null && (c21510218zx = c21505818zF.LJIILL) != null) {
            mannorContextProviderFactory2 = c21510218zx.LIZIZ;
        }
        c21506418zL.LIZ(mannorContextProviderFactory2);
        if (!params.has("release_component")) {
            params.put("release_component", false);
        }
        c21506418zL.LIZIZ(component, params, iReturn);
    }
}
