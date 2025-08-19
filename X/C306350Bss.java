package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Bss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C306350Bss extends BaseStatefulMethod<JSONObject, Object> {
    public static final Map<String, LiveTracingMonitor.EventModule> a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    static {
        HashMap map = new HashMap();
        a = map;
        map.put("ttlive_real_name", LiveTracingMonitor.EventModule.REAL_NAME);
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext callContext) throws JSONException {
        JSONObject jSONObject2 = jSONObject;
        String string = JSONObjectProtectorUtils.getString(jSONObject2, "level");
        String string2 = JSONObjectProtectorUtils.getString(jSONObject2, "tag");
        String string3 = JSONObjectProtectorUtils.getString(jSONObject2, "message");
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("codePosition");
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("file");
                String strOptString2 = jSONObjectOptJSONObject.optString("line");
                String strOptString3 = jSONObjectOptJSONObject.optString("function");
                TextUtils.isEmpty(strOptString);
                TextUtils.isEmpty(strOptString2);
                TextUtils.isEmpty(strOptString3);
            }
            if (((HashMap) a).containsKey(string2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tag 类型不允许调用JSB，需要注册，tag=");
                sb.append(string2);
                finishWithFailure(new Throwable(StringBuilderCache.release(sb)));
                return;
            }
            if ("info".equals(string)) {
                ALogger.i(string2, string3);
            } else if ("verbose".equals(string)) {
                ALogger.v(string2, string3);
            } else if ("warn".equals(string)) {
                ALogger.w(string2, string3);
            } else if ("error".equals(string)) {
                ALogger.e(string2, string3);
            } else if ("debug".equals(string)) {
                ALogger.d(string2, string3);
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("code", 1);
            jSONObject3.put("msg", "SUCCESS");
            finishWithResult(jSONObject3);
            return;
        }
        finishWithFailure();
    }
}
