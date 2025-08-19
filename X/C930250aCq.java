package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.lib.MobClickCombiner;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aCq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930250aCq extends BaseStatelessMethod<JSONObject, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(JSONObject jSONObject, CallContext callContext) throws JSONException {
        JSONObject jSONObject2 = jSONObject;
        String strOptString = jSONObject2.optString("tag");
        String strOptString2 = jSONObject2.optString("label");
        String strOptString3 = jSONObject2.optString("refer");
        String strOptString4 = jSONObject2.optString("logExtra");
        String strOptString5 = jSONObject2.optString("groupID");
        String strOptString6 = jSONObject2.optString("creativeID");
        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("extraParams");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        jSONObjectOptJSONObject.put("refer", strOptString3);
        jSONObjectOptJSONObject.put("log_extra", strOptString4);
        jSONObjectOptJSONObject.put("is_ad_event", ProfileManager.VERSION);
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObjectOptJSONObject.optString(next));
        }
        map.put("category", "umeng");
        map.put("tag", strOptString);
        map.put("value", strOptString6);
        map.put("ext_value", strOptString5);
        if (TextUtils.equals("click", strOptString2)) {
            ((IHostLog) ServiceManager.getService(IHostLog.class)).logV3("realtime_click", map);
            jSONObjectOptJSONObject.put("has_v3", ProfileManager.VERSION);
            try {
                MobClickCombiner.onEvent(callContext.getContext(), strOptString, strOptString2, Long.parseLong(strOptString6), Long.parseLong(strOptString5), jSONObjectOptJSONObject);
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.rep39", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        map.put("ad_event_version", "3");
        ((IHostLog) ServiceManager.getService(IHostLog.class)).logV3(strOptString2, map);
        return null;
    }
}
