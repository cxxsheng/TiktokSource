package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor.api.applink.AppLinkEventConfig;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor_data.model.AdData;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18x6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21492518x6 extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.launchWXMiniPro";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        C21505818zF c21505818zF;
        boolean z;
        JSONObject jSONObject;
        long jLongValue;
        String str;
        AdData adData;
        Long creativeId;
        String wcMiniAppInfo;
        AdData adData2;
        InterfaceC21492818x9 interfaceC21492818x9;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        JSONObject jSONObject2 = null;
        if (mannorContextProviderFactory != null && (interfaceC21492818x9 = (InterfaceC21492818x9) mannorContextProviderFactory.LIZIZ(InterfaceC21492818x9.class)) != null) {
            component.LJIIIZ().getType();
            interfaceC21492818x9.LIZ();
            return;
        }
        try {
            MannorContextProviderFactory mannorContextProviderFactory2 = this.LIZ;
            if (mannorContextProviderFactory2 == null) {
                c21505818zF = null;
            } else {
                c21505818zF = (C21505818zF) mannorContextProviderFactory2.LIZIZ(C21505818zF.class);
            }
            String wcAppInfoStr = params.optString("wc_miniapp_info");
            String strOptString = params.optString("tag");
            String strOptString2 = params.optString("refer");
            String it = params.optString("ad_extra_data");
            Intrinsics.checkNotNullExpressionValue(it, "it");
            if (it.length() > 0) {
                jSONObject2 = new JSONObject(it);
            }
            Intrinsics.checkNotNullExpressionValue(wcAppInfoStr, "wcAppInfoStr");
            if (wcAppInfoStr.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            String str2 = "";
            if (z) {
                if (c21505818zF == null || (adData2 = c21505818zF.LIZIZ) == null || (wcMiniAppInfo = adData2.getWcMiniAppInfo()) == null) {
                    wcMiniAppInfo = "";
                }
                jSONObject = new JSONObject(wcMiniAppInfo);
            } else {
                jSONObject = new JSONObject(wcAppInfoStr);
            }
            C19811012Wj c19811012WjLIZ = C19811112Wk.LIZ(jSONObject);
            C19810712Wg c19810712Wg = new C19810712Wg();
            if (c21505818zF == null || (adData = c21505818zF.LIZIZ) == null || (creativeId = adData.getCreativeId()) == null) {
                jLongValue = 0;
            } else {
                jLongValue = creativeId.longValue();
            }
            c19810712Wg.LIZ.LIZ = jLongValue;
            if (c21505818zF != null && (str = c21505818zF.LJ) != null) {
                str2 = str;
            }
            c19810712Wg.LIZ.LIZIZ = str2;
            if (c19811012WjLIZ == null) {
                c19811012WjLIZ = new C19811012Wj();
            }
            c19810712Wg.LIZ.LIZJ = c19811012WjLIZ;
            C19810512We appLinkModel = c19810712Wg.LIZ();
            C12VW c12vw = new C12VW();
            AppLinkEventConfig appLinkEventConfig = c12vw.LIZ;
            appLinkEventConfig.LIZLLL = strOptString;
            appLinkEventConfig.LJ = strOptString2;
            appLinkEventConfig.LJFF = jSONObject2;
            AppLinkEventConfig appLinkEventConfig2 = c12vw.LIZ();
            Intrinsics.checkNotNullParameter(appLinkModel, "appLinkModel");
            Intrinsics.checkNotNullParameter(appLinkEventConfig2, "appLinkEventConfig");
            C21505118z8.LIZ.LIZ();
            iReturn.onFailed(0, "launch wx failed");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.man1.met.MannorLaunchWXMiniAppMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
            iReturn.onFailed(1, Intrinsics.stringPlus("launch wx err = ", e.getMessage()));
        }
    }
}
