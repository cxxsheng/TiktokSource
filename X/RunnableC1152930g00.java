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
import org.json.JSONObject;

/* renamed from: X.0g00, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1152930g00 implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final InterfaceC1152990g06 b;
    public JSONObject c;

    @Override // java.lang.Runnable
    public final void run() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GetRewardTaskRequest_run_handler");
        try {
            String strAddCommonParams = LuckyCatConfigManager.getInstance().addCommonParams(O.C(LuckyCatConfigManager.getInstance().getTaskAwardUrl(), this.a), true);
            if (this.c == null) {
                this.c = new JSONObject();
            }
            String strExecutePost = LuckyCatConfigManager.getInstance().executePost(20480, strAddCommonParams, this.c);
            if (TextUtils.isEmpty(strExecutePost)) {
                transmitHandler.post(new Runnable() { // from class: X.0g04
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1152990g06 interfaceC1152990g06 = this.a.b;
                        if (interfaceC1152990g06 != null) {
                            interfaceC1152990g06.onFailed(90001, "response empty");
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObject = new JSONObject(strExecutePost);
            if (!C1142800fjf.LIZ(jSONObject)) {
                transmitHandler.post(new Runnable() { // from class: X.0g01
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iOptInt = jSONObject.optInt("err_no");
                        String strOptString = jSONObject.optString("err_tips");
                        InterfaceC1152990g06 interfaceC1152990g06 = this.b.b;
                        if (interfaceC1152990g06 != null) {
                            interfaceC1152990g06.onFailed(iOptInt, strOptString);
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler2, "GetRewardTaskRequest_run");
                transmitHandler2.post(new Runnable() { // from class: X.0g05
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1152990g06 interfaceC1152990g06 = this.b.b;
                        if (interfaceC1152990g06 != null) {
                            interfaceC1152990g06.onSuccess(jSONObjectOptJSONObject);
                        }
                    }
                });
            } else {
                TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler3, "GetRewardTaskRequest_run");
                transmitHandler3.post(new Runnable() { // from class: X.0g03
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1152990g06 interfaceC1152990g06 = this.a.b;
                        if (interfaceC1152990g06 != null) {
                            interfaceC1152990g06.onFailed(90002, "data empty");
                        }
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.n.req1.GetRewardTaskRequest", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            transmitHandler.post(new Runnable() { // from class: X.0g02
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1152990g06 interfaceC1152990g06 = this.b.b;
                    if (interfaceC1152990g06 != null) {
                        interfaceC1152990g06.onFailed(90003, th.toString());
                    }
                }
            });
        }
    }

    public RunnableC1152930g00(String str, JSONObject jSONObject, InterfaceC1152990g06 interfaceC1152990g06) {
        this.a = str;
        this.b = interfaceC1152990g06;
        this.c = jSONObject;
    }
}
