package com.bytedance.android.live.wallet.utils.monitor;

import X.C936910aNa;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class OrderMonitor {

    /* loaded from: classes39.dex */
    public enum Stage {
        CREATE_ORDER("create"),
        ALI_PAY("alipay"),
        WECHAT_PAY("wxpay"),
        GOOGLE_PAY("google_pay"),
        CHECK_ORDER("check"),
        WALLET("wallet"),
        VERIFY("verify"),
        CONSUME("consume");

        public final String domain;

        public String getDomain() {
            return this.domain;
        }

        Stage(String str) {
            this.domain = str;
        }
    }

    public static void LIZ(Stage stage, String str, String str2, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.wal.ut.mon.ord17", "fa", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        jSONObject.put("errorDomain", stage.domain);
        jSONObject.put("errorCode", str);
        jSONObject.put("errorDesc", str2);
        C936910aNa.LJIIL("hotsoon_live_recharge_failure_rate", 1, jSONObject);
    }
}
