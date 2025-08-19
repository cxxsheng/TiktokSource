package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor_data.model.AdData;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.route.AdRouterParams;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18xH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21493618xH extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.clickButton";
    }

    public final void LIZJ(C21505818zF c21505818zF, String str, JSONObject jSONObject) throws JSONException {
        Long lValueOf;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ad_extra_data");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            ComponentData componentData = (ComponentData) ((LinkedHashMap) c21505818zF.LJI).get(str);
            String string = null;
            if (componentData == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(componentData.getId());
            }
            jSONObjectOptJSONObject.put("component_id", lValueOf);
            StringBuilder sb = new StringBuilder("mannor.clickButton addOtherAdExtraData type = ");
            sb.append(str);
            sb.append(", component_id = ");
            ComponentData componentData2 = (ComponentData) ((LinkedHashMap) c21505818zF.LJI).get(str);
            if (componentData2 != null) {
                string = Long.valueOf(componentData2.getId()).toString();
            }
            sb.append((Object) string);
            C21504918z6.LIZLLL("Spider_Mannor_SDK_Info", sb.toString());
            jSONObject.put("ad_extra_data", jSONObjectOptJSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.man1.met.MannorClickButtonMethod", "addOtherAdExtraData", "java/lang/Exception", ProfileManager.VERSION);
            C21504918z6.LIZIZ("Spider_Mannor_SDK_Crash", e.toString());
        }
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) throws JSONException {
        C21505818zF c21505818zF;
        String webUrl;
        Long creativeId;
        InterfaceC21493718xI interfaceC21493718xI;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        String openUrl = null;
        if (mannorContextProviderFactory != null && (c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class)) != null) {
            MannorContextProviderFactory mannorContextProviderFactory2 = this.LIZ;
            if (mannorContextProviderFactory2 != null && (interfaceC21493718xI = (InterfaceC21493718xI) mannorContextProviderFactory2.LIZIZ(InterfaceC21493718xI.class)) != null) {
                LIZJ(c21505818zF, component.LJIIIZ().getType(), params);
                interfaceC21493718xI.LIZ(component.LJIIIZ().getType(), params, iReturn);
                return;
            }
            AdData adData = c21505818zF.LIZIZ;
            if (adData != null) {
                openUrl = adData.getOpenUrl();
            }
            if (openUrl != null && openUrl.length() != 0) {
                params.optString("refer");
                params.optString("tag");
                params.optJSONObject(MiPushMessage.KEY_EXTRA);
                params.optJSONObject("ad_extra_data");
                AdData adData2 = c21505818zF.LIZIZ;
                if (adData2 != null && (creativeId = adData2.getCreativeId()) != null) {
                    creativeId.longValue();
                }
                C21505118z8.LIZ.LIZ();
            }
            AdData adData3 = c21505818zF.LIZIZ;
            if (adData3 != null && (webUrl = adData3.getWebUrl()) != null && webUrl.length() != 0) {
                AdRouterParams adRouterParamsLIZ = C21490518wm.LIZ(c21505818zF, params);
                Context context = c21505818zF.LIZ;
                if (context == null) {
                    return;
                }
                C1558270qXm.LIZ(adRouterParamsLIZ, context);
                return;
            }
            iReturn.onFailed(-1, "web_url is null");
        }
    }

    public final void LIZLLL(String type, JSONObject params, InterfaceC1565110qio iReturn) {
        C21505818zF c21505818zF;
        InterfaceC21493718xI interfaceC21493718xI;
        String webUrl;
        Long creativeId;
        InterfaceC21494118xM interfaceC21494118xM;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        String openUrl = null;
        if (mannorContextProviderFactory != null && (c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class)) != null) {
            MannorContextProviderFactory mannorContextProviderFactory2 = this.LIZ;
            if (mannorContextProviderFactory2 == null) {
                interfaceC21493718xI = null;
            } else {
                interfaceC21493718xI = (InterfaceC21493718xI) mannorContextProviderFactory2.LIZIZ(InterfaceC21493718xI.class);
            }
            MannorContextProviderFactory mannorContextProviderFactory3 = this.LIZ;
            if (mannorContextProviderFactory3 != null && (interfaceC21494118xM = (InterfaceC21494118xM) mannorContextProviderFactory3.LIZIZ(InterfaceC21494118xM.class)) != null) {
                LIZJ(c21505818zF, type, params);
                interfaceC21494118xM.LJIIIZ();
                return;
            }
            if (interfaceC21493718xI != null) {
                LIZJ(c21505818zF, type, params);
                interfaceC21493718xI.LIZ(type, params, iReturn);
                return;
            }
            AdData adData = c21505818zF.LIZIZ;
            if (adData != null) {
                openUrl = adData.getOpenUrl();
            }
            if (openUrl != null && openUrl.length() != 0) {
                params.optString("refer");
                params.optString("tag");
                params.optJSONObject(MiPushMessage.KEY_EXTRA);
                params.optJSONObject("ad_extra_data");
                AdData adData2 = c21505818zF.LIZIZ;
                if (adData2 != null && (creativeId = adData2.getCreativeId()) != null) {
                    creativeId.longValue();
                }
                C21505118z8.LIZ.LIZ();
            }
            AdData adData3 = c21505818zF.LIZIZ;
            if (adData3 == null || (webUrl = adData3.getWebUrl()) == null || webUrl.length() == 0) {
                return;
            }
            AdRouterParams adRouterParamsLIZ = C21490518wm.LIZ(c21505818zF, params);
            Context context = c21505818zF.LIZ;
            if (context == null) {
                return;
            }
            C1558270qXm.LIZ(adRouterParamsLIZ, context);
        }
    }
}
