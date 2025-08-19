package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Bes, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C297670Bes extends BaseStatelessMethod<JSONObject, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(JSONObject jSONObject, CallContext callContext) throws JSONException {
        SharedPreferences sharedPreferences;
        JSONObject jSONObject2 = jSONObject;
        JSONObject jSONObject3 = new JSONObject();
        String strOptString = jSONObject2.optString("fileName", "");
        if (TextUtils.isEmpty(strOptString)) {
            ExecutorService executorService = C297690Beu.LIZ;
            sharedPreferences = KevaSpAopHook.getSharedPreferences(callContext.getContext(), "js_kv_methods_20191113", 0);
        } else {
            ExecutorService executorService2 = C297690Beu.LIZ;
            sharedPreferences = KevaSpAopHook.getSharedPreferences(callContext.getContext(), strOptString, 0);
        }
        if (TextUtils.equals(jSONObject2.optString("type", ""), "all")) {
            Map<String, ?> all = sharedPreferences.getAll();
            JSONObject jSONObject4 = new JSONObject();
            if (all != null && !all.isEmpty()) {
                for (String str : all.keySet()) {
                    if (str != null) {
                        jSONObject4.put(str.toString(), sharedPreferences.getString(str.toString(), ""));
                    }
                }
            }
            jSONObject3.put("value", jSONObject4);
        } else {
            jSONObject3.put("value", sharedPreferences.getString(jSONObject2.optString("key"), ""));
        }
        jSONObject3.put("code", 1);
        return jSONObject3;
    }
}
