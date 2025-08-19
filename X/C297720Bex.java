package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Bex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C297720Bex extends BaseStatefulMethod<JSONObject, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, final CallContext callContext) {
        JSONObject jSONObject2 = jSONObject;
        final String strOptString = jSONObject2.optString("key");
        final String strOptString2 = jSONObject2.optString("value");
        C297690Beu.LIZ.submit(new Runnable() { // from class: X.0Bew
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C297720Bex c297720Bex = this.a;
                CallContext callContext2 = callContext;
                String str = strOptString;
                String str2 = strOptString2;
                c297720Bex.getClass();
                C297690Beu.LIZ(callContext2).putString(str, str2).apply();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("code", 1);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.kvm1", "lam112", "org/json/JSONException", ProfileManager.VERSION);
                }
                c297720Bex.finishWithResult(jSONObject3);
            }
        });
    }
}
