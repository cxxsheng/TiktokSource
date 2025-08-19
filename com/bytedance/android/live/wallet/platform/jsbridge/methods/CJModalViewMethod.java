package com.bytedance.android.live.wallet.platform.jsbridge.methods;

import X.C21160317kc;
import X.C21163017l3;
import X.InterfaceC1417570msq;
import X.InterfaceC1417890mtM;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class CJModalViewMethod extends BaseStatefulMethod<JSONObject, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public void onTerminate() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0mtJ] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public void invoke(JSONObject jSONObject, CallContext callContext) throws JSONException {
        JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "order_info");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("default_channel", jSONObject.optString("default_channel"));
        jSONObject3.put("channels", jSONObject.optJSONArray("channels"));
        String strOptString = jSONObject.optString("nav_bar_color", "#ffffff");
        InterfaceC1417570msq interfaceC1417570msqLIZIZ = C21160317kc.LIZIZ(C21163017l3.LIZIZ());
        Context context = callContext.getContext();
        String strOptString2 = jSONObject.optString("url");
        int iOptInt = jSONObject.optInt("style");
        jSONObject.optInt("hide_status_bar");
        interfaceC1417570msqLIZIZ.LJJIFFI(context, jSONObject2, jSONObject3, strOptString2, iOptInt, strOptString, new InterfaceC1417890mtM() { // from class: X.0mtJ
            @Override // X.InterfaceC1417890mtM
            public final void LIZ(C1417880mtL c1417880mtL) throws JSONException {
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put("code", 1);
                    jSONObject4.put("status_code", c1417880mtL.LIZIZ);
                    Map<String, String> map = c1417880mtL.LIZ;
                    if (map != null) {
                        JSONObject jSONObject5 = new JSONObject(map.get("pay_info"));
                        jSONObject4.put("amount", jSONObject5.optString("amount"));
                        jSONObject4.put("paytype", jSONObject5.optString("paytype"));
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.wal.pla.j.met1.CJModalViewMethod$1", "onPayCallback", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                this.LIZ.finishWithResult(jSONObject4);
            }

            @Override // X.InterfaceC1417890mtM
            public void onEvent(String str, Map<String, String> map) {
                C21063217Nz.LIZIZ(str, map);
            }
        });
    }
}
