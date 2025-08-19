package X;

import android.content.Context;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18xo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21496918xo extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.showToast";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Context context;
        InterfaceC21497118xq interfaceC21497118xq;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        C21505818zF c21505818zF = null;
        if (mannorContextProviderFactory != null) {
            c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class);
        }
        MannorContextProviderFactory mannorContextProviderFactory2 = this.LIZ;
        if (mannorContextProviderFactory2 != null && (interfaceC21497118xq = (InterfaceC21497118xq) mannorContextProviderFactory2.LIZIZ(InterfaceC21497118xq.class)) != null) {
            C21502818yl.LJ(component, c21505818zF);
            interfaceC21497118xq.LIZ();
        } else if (c21505818zF != null && (context = c21505818zF.LIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, params.optString("message"), 0));
        }
    }
}
