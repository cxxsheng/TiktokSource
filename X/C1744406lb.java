package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: X.06lb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1744406lb extends BaseStatelessMethod<JSONObject, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(JSONObject jSONObject, CallContext callContext) {
        JSONObject jSONObject2 = jSONObject;
        String strOptString = jSONObject2.optString("eventName");
        String strOptString2 = jSONObject2.optString("labelName");
        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("params");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString3 = jSONObjectOptJSONObject.optString(next);
            itKeys.remove();
            map.put(next, strOptString3);
        }
        ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).logEvent(true, strOptString, strOptString2, map);
        return null;
    }
}
