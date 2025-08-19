package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0gE4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1161650gE4 implements Runnable {
    public CallbackRunnable _d_p;
    public final InterfaceC1155220g3h a = C455870HnS.LIZIZ;

    @Override // java.lang.Runnable
    public final void run() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PageUrlConfigRequest_run_handler");
        try {
            if (!C433810Gsy.LIZ(LuckyCatConfigManager.getInstance().getAppContext())) {
                transmitHandler.post(new Runnable() { // from class: X.0gE8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1155220g3h interfaceC1155220g3h = this.a.a;
                        if (interfaceC1155220g3h != null) {
                            interfaceC1155220g3h.onFailed(90043, "");
                        }
                    }
                });
                return;
            }
            String strExecuteGet = LuckyCatConfigManager.getInstance().executeGet(20480, LuckyCatConfigManager.getInstance().addCommonParams(LuckyCatConfigManager.getInstance().getPageUrlConfigUrl(), true));
            if (TextUtils.isEmpty(strExecuteGet)) {
                transmitHandler.post(new Runnable() { // from class: X.0gE9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1155220g3h interfaceC1155220g3h = this.a.a;
                        if (interfaceC1155220g3h != null) {
                            interfaceC1155220g3h.onFailed(90001, "response_empty");
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObject = new JSONObject(strExecuteGet);
            if (!C1142800fjf.LIZ(jSONObject)) {
                transmitHandler.post(new Runnable() { // from class: X.0gE5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iOptInt = jSONObject.optInt("err_no");
                        String strOptString = jSONObject.optString("err_tips");
                        InterfaceC1155220g3h interfaceC1155220g3h = this.b.a;
                        if (interfaceC1155220g3h != null) {
                            interfaceC1155220g3h.onFailed(iOptInt, strOptString);
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler2, "PageUrlConfigRequest_run");
                transmitHandler2.post(new Runnable() { // from class: X.0gE7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1155220g3h interfaceC1155220g3h = this.b.a;
                        if (interfaceC1155220g3h != null) {
                            interfaceC1155220g3h.onSuccess(jSONObjectOptJSONObject);
                        }
                    }
                });
            } else {
                TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler3, "PageUrlConfigRequest_run");
                transmitHandler3.post(new Runnable() { // from class: X.0gEA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1155220g3h interfaceC1155220g3h = this.a.a;
                        if (interfaceC1155220g3h != null) {
                            interfaceC1155220g3h.onFailed(90002, "data_empty");
                        }
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.n.req1.PageUrlConfigRequest", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            transmitHandler.post(new Runnable() { // from class: X.0gE6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1155220g3h interfaceC1155220g3h = this.b.a;
                    if (interfaceC1155220g3h != null) {
                        interfaceC1155220g3h.onFailed(90003, th.toString());
                    }
                }
            });
        }
    }
}
