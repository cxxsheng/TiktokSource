package X;

import com.bytedance.android.live.browser.webview.config.LiveHybridSettingKeys;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0muD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1418420muD extends BaseStatelessMethod<Object, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(Object obj, CallContext callContext) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (LiveHybridSettingKeys.ARGUS_DELETE_GET_XTT_TOKEN_JSB.getValue().booleanValue()) {
            callContext.getContext();
        } else {
            Map<String, String> mapM2 = ((InterfaceC1429040nBL) ServiceManager.getService(InterfaceC1429040nBL.class)).M2("https://hotsoon.snssdk.com");
            if (mapM2 != null) {
                for (Map.Entry<String, String> entry : mapM2.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("token", jSONObject2);
                return jSONObject;
            }
        }
        return jSONObject;
    }
}
