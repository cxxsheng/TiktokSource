package X;

import O.O;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18Pc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class RunnableC21320918Pc implements Runnable {
    public CallbackRunnable _d_p;
    public final InterfaceC21321718Pk a;

    @Override // java.lang.Runnable
    public final void run() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PopUpRequest_run_handler");
        try {
            String strExecuteGet = LuckyCatConfigManager.getInstance().executeGet(20480, O.C(LuckyCatConfigManager.getInstance().addCommonParams(LuckyCatConfigManager.getInstance().getPopUpUrl(), true), "&key=my_tab&page=my_tab"));
            if (TextUtils.isEmpty(strExecuteGet)) {
                transmitHandler.post(new Runnable() { // from class: X.18Ph
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC21321718Pk interfaceC21321718Pk = this.a.a;
                        if (interfaceC21321718Pk != null) {
                            ((C21321618Pj) interfaceC21321718Pk).LIZ.LIZIZ = false;
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObject = new JSONObject(strExecuteGet);
            if (!C1142800fjf.LIZ(jSONObject)) {
                transmitHandler.post(new Runnable() { // from class: X.18Pe
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        jSONObject.optInt("err_no");
                        jSONObject.optString("err_tips");
                        InterfaceC21321718Pk interfaceC21321718Pk = this.b.a;
                        if (interfaceC21321718Pk != null) {
                            ((C21321618Pj) interfaceC21321718Pk).LIZ.LIZIZ = false;
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                transmitHandler.post(new Runnable() { // from class: X.18Pf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        C824680WGp c824680WGp;
                        JSONObject jSONObject2 = jSONObjectOptJSONObject;
                        if (jSONObject2 == null) {
                            c824680WGp = null;
                        } else {
                            c824680WGp = new C824680WGp();
                            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("image_info");
                            if (jSONObjectOptJSONObject2 != null) {
                                c824680WGp.LIZ = jSONObjectOptJSONObject2.optString("url", "");
                                jSONObjectOptJSONObject2.optInt("width", 0);
                                jSONObjectOptJSONObject2.optInt("height", 0);
                            }
                            jSONObject2.optBoolean("pop_up", false);
                            jSONObject2.optString("pop_key", "");
                            jSONObject2.optString("callback_url", "");
                            c824680WGp.LIZIZ = jSONObject2.optString("action_url", "");
                            c824680WGp.LIZJ = jSONObject2.optString("destination", "");
                        }
                        InterfaceC21321718Pk interfaceC21321718Pk = this.b.a;
                        if (interfaceC21321718Pk != null) {
                            C21321618Pj c21321618Pj = (C21321618Pj) interfaceC21321718Pk;
                            c21321618Pj.LIZ.LIZIZ = false;
                            c21321618Pj.LIZ.getClass();
                            Activity topActivity = LifecycleSDK.getTopActivity();
                            if (topActivity != null) {
                                InterfaceC824670WGo popUpInfoDialog = LuckyCatConfigManager.getInstance().getPopUpInfoDialog(topActivity);
                                new Object(topActivity, c824680WGp, popUpInfoDialog) { // from class: X.0WGn
                                    {
                                        if (popUpInfoDialog != null) {
                                            popUpInfoDialog.initDialog(c824680WGp, new C824650WGm(popUpInfoDialog, topActivity, c824680WGp));
                                        }
                                    }
                                };
                                if (popUpInfoDialog != null) {
                                    popUpInfoDialog.show();
                                }
                                C1156380g5Z.LJIIJJI("pop_up");
                            }
                        }
                    }
                });
            } else {
                transmitHandler.post(new Runnable() { // from class: X.18Pi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC21321718Pk interfaceC21321718Pk = this.a.a;
                        if (interfaceC21321718Pk != null) {
                            ((C21321618Pj) interfaceC21321718Pk).LIZ.LIZIZ = false;
                        }
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.n.req1.PopUpRequest", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            transmitHandler.post(new Runnable() { // from class: X.18Pg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC21321718Pk interfaceC21321718Pk = this.b.a;
                    if (interfaceC21321718Pk != null) {
                        th.toString();
                        ((C21321618Pj) interfaceC21321718Pk).LIZ.LIZIZ = false;
                    }
                }
            });
        }
    }

    public RunnableC21320918Pc(C21321618Pj c21321618Pj) {
        this.a = c21321618Pj;
    }
}
