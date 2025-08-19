package X;

import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.scene.Scene;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0g3o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1155290g3o implements Runnable {
    public CallbackRunnable _d_p;
    public final InterfaceC1155220g3h a;
    public final String b;

    @Override // java.lang.Runnable
    public final void run() {
        String strExecuteGet;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RedDotRequest_run_handler");
        try {
            String strLIZ = LIZ(LuckyCatConfigManager.getInstance().addCommonParams(LuckyCatConfigManager.getInstance().getRedDotUrl(), true));
            if (C1150440fvz.LIZ()) {
                SsResponse ssResponseLIZIZ = C1150440fvz.LIZIZ(strLIZ);
                if (ssResponseLIZIZ != null) {
                    strExecuteGet = (String) ssResponseLIZIZ.body();
                } else {
                    strExecuteGet = null;
                }
            } else {
                strExecuteGet = LuckyCatConfigManager.getInstance().executeGet(20480, strLIZ);
            }
            if (TextUtils.isEmpty(strExecuteGet)) {
                transmitHandler.post(new Runnable() { // from class: X.0g3u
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
                transmitHandler.post(new Runnable() { // from class: X.0g3r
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
                QmiHandler.setName2(transmitHandler2, "RedDotRequest_run");
                transmitHandler2.post(new Runnable() { // from class: X.0g3t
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
                QmiHandler.setName2(transmitHandler3, "RedDotRequest_run");
                transmitHandler3.post(new Runnable() { // from class: X.0g3v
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
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.n.req1.RedDotRequest", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            transmitHandler.post(new Runnable() { // from class: X.0g3s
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

    public final String LIZ(String str) {
        StringBuilder sb = new StringBuilder(str);
        if (sb.toString().indexOf(63) < 0) {
            sb.append("?");
        } else {
            sb.append("&");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Scene.SCENE_SERVICE, this.b);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        }
        sb.append(C602202Gj.LIZJ(arrayList));
        return sb.toString();
    }

    public RunnableC1155290g3o(String str, C1155310g3q c1155310g3q) {
        this.a = c1155310g3q;
        this.b = str;
    }
}
