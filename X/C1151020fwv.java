package X;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.annotation.BridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeMethod;
import com.bytedance.sdk.bridge.annotation.BridgeParam;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fwv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1151020fwv implements ByteXGenericLifecycleObserver {
    public IBridgeContext a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    @androidx.lifecycle.OnLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_RESUME)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResume() throws org.json.JSONException {
        /*
            r8 = this;
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            java.lang.String r6 = "cancel"
            r1 = 0
            com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager r0 = com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager.getInstance()     // Catch: org.json.JSONException -> L1f
            boolean r0 = r0.isLogin()     // Catch: org.json.JSONException -> L1f
            if (r0 == 0) goto L17
            r1 = 1
            java.lang.String r6 = "success"
            r5 = 1
            goto L19
        L17:
            r5 = 0
            r1 = 2
        L19:
            java.lang.String r0 = "status"
            r7.put(r0, r1)     // Catch: org.json.JSONException -> L22
            goto L31
        L1f:
            r4 = move-exception
            r5 = r1
            goto L23
        L22:
            r4 = move-exception
        L23:
            java.lang.String r3 = "c.b.ug.sd.lu.im.bro1.br.LuckyCatLoginBridge"
            java.lang.String r2 = "chpen1log"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L31:
            com.bytedance.sdk.bridge.model.IBridgeContext r1 = r8.a
            if (r1 == 0) goto L3c
            com.bytedance.sdk.bridge.model.BridgeResult r0 = X.C1151830fyE.LIZ(r5, r7, r6)
            r1.callback(r0)
        L3c:
            r0 = 0
            r8.a = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1151020fwv.onResume():void");
    }

    @BridgeMethod("luckycatIsLogin")
    public void isLogin(@BridgeContext IBridgeContext iBridgeContext) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            if (LuckyCatConfigManager.getInstance().isLogin()) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("is_login", i);
            iBridgeContext.callback(C1151830fyE.LIZ(1, jSONObject, "success"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatLoginBridge", "islog", "org/json/JSONException", ProfileManager.VERSION);
            iBridgeContext.callback(C1151830fyE.LIZ(0, jSONObject, e.toString()));
        }
    }

    @BridgeMethod("is_login")
    public void isLoginOld(@BridgeContext IBridgeContext iBridgeContext) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            if (LuckyCatConfigManager.getInstance().isLogin()) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("is_login", i);
            iBridgeContext.callback(C1151830fyE.LIZ(1, jSONObject, "success"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatLoginBridge", "isLoginOld", "org/json/JSONException", ProfileManager.VERSION);
            iBridgeContext.callback(C1151830fyE.LIZ(0, jSONObject, e.toString()));
        }
    }

    @BridgeMethod("luckycatLogin")
    public void login(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("platform") String str, @BridgeParam("enter_from") String str2) {
        Activity activity = iBridgeContext.getActivity();
        if (activity == null) {
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, "context null"));
        } else {
            this.a = iBridgeContext;
            LuckyCatConfigManager.getInstance().login(activity, str, str2, new InterfaceC1144120fln() { // from class: X.0fww
                @Override // X.InterfaceC1144120fln
                public final void loginSuccess() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("status", 1);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatLoginBridge$1", "loginSuccess", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    IBridgeContext iBridgeContext2 = this.LIZ.a;
                    if (iBridgeContext2 != null) {
                        iBridgeContext2.callback(C1151830fyE.LIZ(1, jSONObject, "login success"));
                    }
                    this.LIZ.a = null;
                }

                @Override // X.InterfaceC1144120fln
                public final void loginFailed(int i, String str3) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("detail_err_code", i);
                        jSONObject.put("detail_err_msg", str3);
                        jSONObject.put("status", 0);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatLoginBridge$1", "loginFailed", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    IBridgeContext iBridgeContext2 = this.LIZ.a;
                    if (iBridgeContext2 != null) {
                        iBridgeContext2.callback(C1151830fyE.LIZ(1, jSONObject, "login failed"));
                    }
                    this.LIZ.a = null;
                }
            });
        }
    }

    @BridgeMethod("login")
    public void loginOld(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("platform") String str, @BridgeParam("enter_from") String str2) {
        Activity activity = iBridgeContext.getActivity();
        if (activity == null) {
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, "context null"));
        } else {
            this.a = iBridgeContext;
            LuckyCatConfigManager.getInstance().login(activity, str, str2, new InterfaceC1144120fln() { // from class: X.0fwx
                @Override // X.InterfaceC1144120fln
                public final void loginSuccess() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("status", 1);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatLoginBridge$2", "loginSuccess", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    IBridgeContext iBridgeContext2 = this.LIZ.a;
                    if (iBridgeContext2 != null) {
                        iBridgeContext2.callback(C1151830fyE.LIZ(1, jSONObject, "login success"));
                    }
                    this.LIZ.a = null;
                }

                @Override // X.InterfaceC1144120fln
                public final void loginFailed(int i, String str3) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("detail_err_code", i);
                        jSONObject.put("detail_err_msg", str3);
                        jSONObject.put("status", 0);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatLoginBridge$2", "loginFailed", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    IBridgeContext iBridgeContext2 = this.LIZ.a;
                    if (iBridgeContext2 != null) {
                        iBridgeContext2.callback(C1151830fyE.LIZ(1, jSONObject, "login failed"));
                    }
                    this.LIZ.a = null;
                }
            });
        }
    }
}
