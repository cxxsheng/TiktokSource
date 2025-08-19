package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0g3b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1155160g3b implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final InterfaceC1155220g3h b;
    public final Map<String, String> c;

    @Override // java.lang.Runnable
    public final void run() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ExecuteGetRequest_run_handler");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LuckyCatConfigManager.getInstance().getUrlPrefix());
            sb.append(this.a);
            String strExecuteGet = LuckyCatConfigManager.getInstance().executeGet(20480, C602202Gj.LIZ(LuckyCatConfigManager.getInstance().addCommonParams(StringBuilderCache.release(sb), true), this.c));
            if (TextUtils.isEmpty(strExecuteGet)) {
                transmitHandler.post(new Runnable() { // from class: X.0g3e
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1155220g3h interfaceC1155220g3h = this.a.b;
                        if (interfaceC1155220g3h != null) {
                            interfaceC1155220g3h.onFailed(90001, "response_empty");
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObject = new JSONObject(strExecuteGet);
            if (!C1142800fjf.LIZ(jSONObject)) {
                transmitHandler.post(new Runnable() { // from class: X.0g3c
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
                QmiHandler.setName2(transmitHandler2, "ExecuteGetRequest_run");
                transmitHandler2.post(new Runnable() { // from class: X.0g3g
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
                QmiHandler.setName2(transmitHandler3, "ExecuteGetRequest_run");
                transmitHandler3.post(new Runnable() { // from class: X.0g3f
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1155220g3h interfaceC1155220g3h = this.a.b;
                        if (interfaceC1155220g3h != null) {
                            interfaceC1155220g3h.onFailed(90002, "data_empty");
                        }
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.n.req1.ExecuteGetRequest", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            transmitHandler.post(new Runnable() { // from class: X.0g3d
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

    public RunnableC1155160g3b(String str, InterfaceC1155220g3h interfaceC1155220g3h) {
        this.a = str;
        this.b = interfaceC1155220g3h;
    }

    public RunnableC1155160g3b(String str, Map<String, String> map, InterfaceC1155220g3h interfaceC1155220g3h) {
        this(str, interfaceC1155220g3h);
        this.c = map;
    }
}
