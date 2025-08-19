package com.bytedance.android.live.wallet.platform.jsbridge.methods;

import O.O;
import X.C20878916gK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class AuthCertifiFromFinanceMethod extends BaseStatefulMethod<JSONObject, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public void onTerminate() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callBack(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", 1);
            jSONObject.put("status_code", i);
            finishWithResult(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.wal.pla.j.met1.aut68", "calbac", "java/lang/Exception", ProfileManager.VERSION);
            C20878916gK.LJ("AuthCertifiFromFinanceMethod", O.C("jsb call back error occurs  ", e.getMessage()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void invoke(org.json.JSONObject r10, com.bytedance.ies.web.jsbridge2.CallContext r11) {
        /*
            r9 = this;
            android.content.Context r0 = r11.getContext()
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 != 0) goto L9
            return
        L9:
            java.lang.String r0 = "merchant_id"
            java.lang.String r2 = r10.optString(r0)
            java.lang.String r0 = "app_id"
            java.lang.String r3 = r10.optString(r0)
            java.lang.String r0 = "log_params"
            java.lang.String r4 = r10.optString(r0)
            java.lang.String r0 = "theme"
            java.lang.String r1 = r10.optString(r0)
            java.lang.String r0 = "pay"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L58
            java.lang.String r5 = "auth"
            boolean r0 = android.text.TextUtils.equals(r1, r5)
            if (r0 != 0) goto L58
        L31:
            java.lang.String r0 = "scene"
            java.lang.String r6 = r10.optString(r0)
            if (r6 != 0) goto L3b
            java.lang.String r6 = ""
        L3b:
            java.lang.String r0 = "style"
            java.lang.String r7 = r10.optString(r0)
            X.17ji r0 = X.C21163017l3.LIZIZ()
            X.0msq r0 = X.C21160317kc.LIZIZ(r0)
            android.content.Context r1 = r11.getContext()
            android.app.Activity r1 = (android.app.Activity) r1
            X.0mo6 r8 = new X.0mo6
            r8.<init>()
            r0.LJJIIZI(r1, r2, r3, r4, r5, r6, r7, r8)
            return
        L58:
            r5 = r1
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.wallet.platform.jsbridge.methods.AuthCertifiFromFinanceMethod.invoke(org.json.JSONObject, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }
}
