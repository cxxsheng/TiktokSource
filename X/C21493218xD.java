package X;

import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor_data.model.AdData;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18xD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21493218xD extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.openOtherApp";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        C21505818zF c21505818zF;
        Long creativeId;
        InterfaceC21493418xF interfaceC21493418xF;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        if (mannorContextProviderFactory != null && (interfaceC21493418xF = (InterfaceC21493418xF) mannorContextProviderFactory.LIZIZ(InterfaceC21493418xF.class)) != null) {
            component.LJIIIZ().getType();
            interfaceC21493418xF.LIZ();
            return;
        }
        MannorContextProviderFactory mannorContextProviderFactory2 = this.LIZ;
        if (mannorContextProviderFactory2 != null && (c21505818zF = (C21505818zF) mannorContextProviderFactory2.LIZIZ(C21505818zF.class)) != null) {
            params.optString("url");
            params.optString("refer");
            params.optString("tag");
            params.optJSONObject(MiPushMessage.KEY_EXTRA);
            params.optJSONObject("ad_extra_data");
            AdData adData = c21505818zF.LIZIZ;
            if (adData != null && (creativeId = adData.getCreativeId()) != null) {
                creativeId.longValue();
            }
            C21505118z8.LIZ.LIZ();
            iReturn.onFailed(0, "appLink failed");
        }
    }
}
