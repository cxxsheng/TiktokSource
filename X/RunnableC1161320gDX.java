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

/* renamed from: X.0gDX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1161320gDX implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final InterfaceC1155220g3h b;

    @Override // java.lang.Runnable
    public final void run() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GetTaskListRequest_run_handler");
        try {
            StringBuilder sb = new StringBuilder(LuckyCatConfigManager.getInstance().addCommonParams(LuckyCatConfigManager.getInstance().getTaskListUrl(), true));
            if (!TextUtils.isEmpty(this.a)) {
                sb.append("&polaris_page=");
                sb.append(this.a);
            }
            String strExecuteGet = LuckyCatConfigManager.getInstance().executeGet(20480, sb.toString());
            if (TextUtils.isEmpty(strExecuteGet)) {
                transmitHandler.post(new Runnable() { // from class: X.0gDb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1155220g3h interfaceC1155220g3h = this.a.b;
                        if (interfaceC1155220g3h != null) {
                            interfaceC1155220g3h.onFailed(90001, "response empty");
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObject = new JSONObject(strExecuteGet);
            if (!C1142800fjf.LIZ(jSONObject)) {
                transmitHandler.post(new Runnable() { // from class: X.0gDY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iOptInt = jSONObject.optInt("err_no");
                        String strOptString = jSONObject.optString("err_tips");
                        InterfaceC1155220g3h interfaceC1155220g3h = this.b.b;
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
                QmiHandler.setName2(transmitHandler2, "GetTaskListRequest_run");
                transmitHandler2.post(new Runnable() { // from class: X.0gDa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1155220g3h interfaceC1155220g3h = this.b.b;
                        if (interfaceC1155220g3h != null) {
                            interfaceC1155220g3h.onSuccess(jSONObjectOptJSONObject);
                        }
                    }
                });
            } else {
                TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler3, "GetTaskListRequest_run");
                transmitHandler3.post(new Runnable() { // from class: X.0gDc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1155220g3h interfaceC1155220g3h = this.a.b;
                        if (interfaceC1155220g3h != null) {
                            interfaceC1155220g3h.onFailed(90002, "data empty");
                        }
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.n.req1.GetTaskListRequest", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            transmitHandler.post(new Runnable() { // from class: X.0gDZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1155220g3h interfaceC1155220g3h = this.b.b;
                    if (interfaceC1155220g3h != null) {
                        interfaceC1155220g3h.onFailed(90003, th.toString());
                    }
                }
            });
        }
    }

    public RunnableC1161320gDX(String str, InterfaceC1155220g3h interfaceC1155220g3h) {
        this.a = str;
        this.b = interfaceC1155220g3h;
    }
}
