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
import org.json.JSONObject;

/* renamed from: X.0g3i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1155230g3i implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public JSONObject b;
    public final InterfaceC1155220g3h c;

    @Override // java.lang.Runnable
    public final void run() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ExecutePostRequest_run_handler");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LuckyCatConfigManager.getInstance().getUrlPrefix());
            sb.append(this.a);
            String strAddCommonParams = LuckyCatConfigManager.getInstance().addCommonParams(StringBuilderCache.release(sb), true);
            if (this.b == null) {
                this.b = new JSONObject();
            }
            String strExecutePost = LuckyCatConfigManager.getInstance().executePost(20480, strAddCommonParams, this.b);
            if (TextUtils.isEmpty(strExecutePost)) {
                transmitHandler.post(new Runnable() { // from class: X.0g3m
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1155220g3h interfaceC1155220g3h = this.a.c;
                        if (interfaceC1155220g3h != null) {
                            interfaceC1155220g3h.onFailed(90001, "response_empty");
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObject = new JSONObject(strExecutePost);
            if (!C1142800fjf.LIZ(jSONObject)) {
                transmitHandler.post(new Runnable() { // from class: X.0g3j
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iOptInt = jSONObject.optInt("err_no");
                        String strOptString = jSONObject.optString("err_tips");
                        InterfaceC1155220g3h interfaceC1155220g3h = this.b.c;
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
                QmiHandler.setName2(transmitHandler2, "ExecutePostRequest_run");
                transmitHandler2.post(new Runnable() { // from class: X.0g3l
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1155220g3h interfaceC1155220g3h = this.b.c;
                        if (interfaceC1155220g3h != null) {
                            interfaceC1155220g3h.onSuccess(jSONObjectOptJSONObject);
                        }
                    }
                });
                return;
            }
            transmitHandler.post(new Runnable() { // from class: X.0g3n
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1155220g3h interfaceC1155220g3h = this.a.c;
                    if (interfaceC1155220g3h != null) {
                        interfaceC1155220g3h.onFailed(90002, "response_data_empty");
                    }
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.n.req1.ExecutePostRequest", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            transmitHandler.post(new Runnable() { // from class: X.0g3k
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1155220g3h interfaceC1155220g3h = this.b.c;
                    if (interfaceC1155220g3h != null) {
                        interfaceC1155220g3h.onFailed(90003, th.toString());
                    }
                }
            });
        }
    }

    public RunnableC1155230g3i(String str, JSONObject jSONObject, InterfaceC1155220g3h interfaceC1155220g3h) {
        this.a = str;
        this.b = jSONObject;
        this.c = interfaceC1155220g3h;
    }
}
