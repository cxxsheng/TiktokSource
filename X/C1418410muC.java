package X;

import com.bytedance.android.live.browser.webview.config.LiveHybridSettingKeys;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0muC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1418410muC extends BaseStatelessMethod<Object, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(Object obj, CallContext callContext) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        C04UF c04uf = C04UF.LIZJ;
        if (c04uf.LIZ != null && System.currentTimeMillis() - c04uf.LIZIZ > C04UF.LIZLLL) {
            c04uf.LIZ = null;
        }
        if (c04uf.LIZ == null) {
            c04uf.LIZ = ((IMiddlewareNetworkService) ServiceManager.getService(IMiddlewareNetworkService.class)).getCommonParams();
            c04uf.LIZIZ = System.currentTimeMillis();
        }
        Map<String, String> map = c04uf.LIZ;
        for (String str : map.keySet()) {
            String str2 = map.get(str);
            if (!StringUtils.isEmpty(str) && !StringUtils.isEmpty(str2)) {
                jSONObject.put(str, str2);
            }
        }
        if (!LiveHybridSettingKeys.ARGUS_API_PARAM_JSB_DELETE_TOKEN.getValue().booleanValue()) {
            JSONObject jSONObject2 = new JSONObject();
            Map<String, String> mapM2 = ((InterfaceC1429040nBL) ServiceManager.getService(InterfaceC1429040nBL.class)).M2("https://hotsoon.snssdk.com");
            if (mapM2 != null) {
                for (Map.Entry<String, String> entry : mapM2.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("tt_token", jSONObject2);
        }
        return jSONObject;
    }
}
