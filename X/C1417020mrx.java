package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import org.json.JSONObject;

/* renamed from: X.0mrx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1417020mrx extends BaseStatelessMethod<JSONObject, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(JSONObject jSONObject, CallContext callContext) {
        JSONObject jSONObject2 = jSONObject;
        String strOptString = jSONObject2.optString("type");
        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("args");
        strOptString.getClass();
        if (strOptString.equals("recharge") && TextUtils.equals(jSONObjectOptJSONObject.optString("status"), ProfileManager.VERSION)) {
            RxBus.LIZJ().LIZ(new C1647920ssN(1, 0));
            return null;
        }
        return null;
    }
}
