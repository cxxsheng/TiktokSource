package X;

import com.bytedance.android.annie.Annie;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aPH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937960aPH extends BaseStatelessMethod<JSONObject, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    public final Object invoke(JSONObject jSONObject, CallContext callContext) throws JSONException {
        String strOptString = jSONObject.optString("eventName");
        Integer numValueOf = Integer.valueOf(jSONObject.optInt("no_prefix"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
        HashMap map = new HashMap();
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString2 = jSONObjectOptJSONObject.optString(next);
                itKeys.remove();
                map.put(next, strOptString2);
            }
        }
        if (callContext.isAnnieXCall()) {
            map.put("is_open_anniex", ProfileManager.VERSION);
        } else {
            map.put("is_open_anniex", "0");
        }
        if (numValueOf.intValue() == 1) {
            ((InterfaceC937980aPJ) Annie.LJIIIZ(InterfaceC937980aPJ.class, callContext.getBizKey())).LJJZZI(strOptString, map);
        } else {
            ((InterfaceC937980aPJ) Annie.LJIIIZ(InterfaceC937980aPJ.class, callContext.getBizKey())).logV3(strOptString, map);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", 1);
        jSONObject2.put("msg", "SUCCESS");
        return jSONObject2;
    }
}
