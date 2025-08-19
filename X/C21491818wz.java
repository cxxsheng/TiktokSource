package X;

import android.content.Context;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor_data.model.AdData;
import com.ss.android.mannor_data.route.AdRouterParams;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18wz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21491818wz extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.openSchema";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        C21505818zF c21505818zF;
        String webUrl;
        String nativeSiteConfig;
        String strLIZIZ;
        String str;
        Long creativeId;
        InterfaceC21491918x0 interfaceC21491918x0;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        Long groupId = null;
        if (mannorContextProviderFactory != null && (c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class)) != null) {
            MannorContextProviderFactory mannorContextProviderFactory2 = this.LIZ;
            if (mannorContextProviderFactory2 != null && (interfaceC21491918x0 = (InterfaceC21491918x0) mannorContextProviderFactory2.LIZIZ(InterfaceC21491918x0.class)) != null) {
                interfaceC21491918x0.LIZ(component.LJIIIZ().getType(), params, iReturn);
            } else {
                AdData adData = c21505818zF.LIZIZ;
                if (adData == null) {
                    webUrl = null;
                } else {
                    webUrl = adData.getWebUrl();
                }
                AdData adData2 = c21505818zF.LIZIZ;
                if (adData2 == null) {
                    nativeSiteConfig = null;
                } else {
                    nativeSiteConfig = adData2.getNativeSiteConfig();
                }
                C1569370qpg c1569370qpgLIZ = C1569390qpi.LIZ(nativeSiteConfig);
                if (c1569370qpgLIZ == null) {
                    strLIZIZ = null;
                } else {
                    strLIZIZ = c1569370qpgLIZ.LIZIZ();
                }
                if (webUrl == null) {
                    str = "";
                } else {
                    str = webUrl;
                }
                if (str.length() <= 0) {
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    if (strLIZIZ.length() <= 0) {
                        iReturn.onFailed(-1, "web_url is null");
                        return;
                    }
                }
                AdRouterParams adRouterParamsLIZ = C21490518wm.LIZ(c21505818zF, params);
                Context context = c21505818zF.LIZ;
                if (context == null) {
                    return;
                }
                C1558270qXm.LIZ(adRouterParamsLIZ, context);
                if (webUrl != null) {
                    String strOptString = params.optString("refer");
                    String strOptString2 = params.optString("tag");
                    JSONObject jSONObjectOptJSONObject = params.optJSONObject(MiPushMessage.KEY_EXTRA);
                    JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("ad_extra_data");
                    AdData adData3 = c21505818zF.LIZIZ;
                    if (adData3 == null) {
                        creativeId = null;
                    } else {
                        creativeId = adData3.getCreativeId();
                    }
                    String strValueOf = String.valueOf(creativeId);
                    String str2 = c21505818zF.LJ;
                    AdData adData4 = c21505818zF.LIZIZ;
                    if (adData4 != null) {
                        groupId = adData4.getGroupId();
                    }
                    C21502618yj.LIZ("open_url_h5", strOptString2, "umeng", strOptString, strValueOf, str2, String.valueOf(groupId), jSONObjectOptJSONObject2, jSONObjectOptJSONObject);
                }
            }
            iReturn.onSuccess("success");
        }
    }
}
