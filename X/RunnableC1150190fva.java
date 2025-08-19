package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fva, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1150190fva implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final InterfaceC1150230fve b;

    @Override // java.lang.Runnable
    public final void run() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UploadInviteCodeRequest_run_handler");
        try {
            String strAddCommonParams = LuckyCatConfigManager.getInstance().addCommonParams(O.C(LuckyCatConfigManager.getInstance().getTaskAwardUrl(), "post_invite_code"), true);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("invite_code", this.a);
            jSONObject.put("is_auto_input", true);
            String strExecutePost = LuckyCatConfigManager.getInstance().executePost(20480, strAddCommonParams, jSONObject);
            if (TextUtils.isEmpty(strExecutePost)) {
                transmitHandler.post(new Runnable() { // from class: X.0fvc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        InterfaceC1150230fve interfaceC1150230fve = this.a.b;
                        if (interfaceC1150230fve != null) {
                            ((C1150170fvY) interfaceC1150230fve).LIZ(90001, "response_empty");
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObject2 = new JSONObject(strExecutePost);
            if (!C1142800fjf.LIZ(jSONObject2)) {
                transmitHandler.post(new Runnable() { // from class: X.0fvZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        int iOptInt = jSONObject2.optInt("err_no");
                        String strOptString = jSONObject2.optString("err_tips");
                        InterfaceC1150230fve interfaceC1150230fve = this.b.b;
                        if (interfaceC1150230fve != null) {
                            ((C1150170fvY) interfaceC1150230fve).LIZ(iOptInt, strOptString);
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler2, "UploadInviteCodeRequest_run");
                transmitHandler2.post(new Runnable() { // from class: X.0fvX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        String strOptString = jSONObjectOptJSONObject.optString("popup_text");
                        String strOptString2 = jSONObjectOptJSONObject.optString("open_url");
                        C0WGE c0wge = new C0WGE();
                        c0wge.LIZ = strOptString;
                        c0wge.LIZIZ = strOptString2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                        c0wge.LIZJ = jSONObjectOptJSONObject;
                        InterfaceC1150230fve interfaceC1150230fve = this.b.b;
                        if (interfaceC1150230fve != null) {
                            C1150170fvY c1150170fvY = (C1150170fvY) interfaceC1150230fve;
                            c1150170fvY.getClass();
                            if (LuckyCatConfigManager.getInstance().isEnableTTLiteInviteCodeRecognitionDialog()) {
                                c1150170fvY.LIZJ.LJI = false;
                                C1150140fvV c1150140fvV = c1150170fvY.LIZJ;
                                c1150140fvV.LIZLLL = c0wge;
                                if (c1150170fvY.LIZ) {
                                    c1150140fvV.LIZJ();
                                }
                                InterfaceC1150150fvW interfaceC1150150fvW = c1150170fvY.LIZIZ;
                                if (interfaceC1150150fvW != null) {
                                    interfaceC1150150fvW.onSuccess();
                                }
                                C1156380g5Z.LJIILJJIL(0, true);
                                C1156380g5Z.LJIILL();
                                return;
                            }
                            c1150170fvY.LIZJ.LIZ = true;
                            c1150170fvY.LIZJ.LJI = false;
                            c1150170fvY.LIZJ.LIZLLL = c0wge;
                            C1150310fvm.LIZ().LJII("key_had_upload_invite_code", true);
                            if (c1150170fvY.LIZ) {
                                c1150170fvY.LIZJ.LIZJ();
                            }
                            InterfaceC1150150fvW interfaceC1150150fvW2 = c1150170fvY.LIZIZ;
                            if (interfaceC1150150fvW2 != null) {
                                interfaceC1150150fvW2.onSuccess();
                            }
                            C1156380g5Z.LJIILJJIL(0, true);
                            C1156380g5Z.LJIILL();
                        }
                    }
                });
                return;
            }
            transmitHandler.post(new Runnable() { // from class: X.0fvd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    InterfaceC1150230fve interfaceC1150230fve = this.a.b;
                    if (interfaceC1150230fve != null) {
                        ((C1150170fvY) interfaceC1150230fve).LIZ(90002, "data_empty");
                    }
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.n.req1.UploadInviteCodeRequest", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            transmitHandler.post(new Runnable() { // from class: X.0fvb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    InterfaceC1150230fve interfaceC1150230fve = this.b.b;
                    if (interfaceC1150230fve != null) {
                        ((C1150170fvY) interfaceC1150230fve).LIZ(90003, th.toString());
                    }
                }
            });
        }
    }

    public RunnableC1150190fva(String str, C1150170fvY c1150170fvY) {
        this.b = c1150170fvY;
        this.a = str;
    }
}
