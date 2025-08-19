package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.bigredpacket.model.RedPacketModel;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0fwp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1150960fwp implements Runnable {
    public CallbackRunnable _d_p;
    public final boolean a;
    public final HashMap<String, String> b;
    public final InterfaceC1150950fwo c;

    @Override // java.lang.Runnable
    public final void run() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BigRedPacketRequest_run_handler");
        try {
            StringBuilder sb = new StringBuilder(LuckyCatConfigManager.getInstance().addCommonParams(LuckyCatConfigManager.getInstance().getRedPacketUrl(), true));
            if (this.a) {
                sb.append("&invite_status=1");
            }
            HashMap<String, String> map = this.b;
            if (map != null && map.size() > 0) {
                for (String str : this.b.keySet()) {
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.b.get(str))) {
                        sb.append("&");
                        sb.append(str);
                        sb.append("=");
                        sb.append(this.b.get(str));
                    }
                }
            }
            LuckyCatConfigManager.getInstance().getAppExtraConfig();
            String strExecuteGet = LuckyCatConfigManager.getInstance().executeGet(20480, sb.toString());
            if (TextUtils.isEmpty(strExecuteGet)) {
                transmitHandler.post(new Runnable() { // from class: X.0fwt
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1150950fwo interfaceC1150950fwo = this.a.c;
                        if (interfaceC1150950fwo != null) {
                            interfaceC1150950fwo.onFailed(90001, "");
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObject = new JSONObject(strExecuteGet);
            if (!C1142800fjf.LIZ(jSONObject)) {
                transmitHandler.post(new Runnable() { // from class: X.0fwq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iOptInt = jSONObject.optInt("err_no");
                        String strOptString = jSONObject.optString("err_tips");
                        InterfaceC1150950fwo interfaceC1150950fwo = this.b.c;
                        if (interfaceC1150950fwo != null) {
                            interfaceC1150950fwo.onFailed(iOptInt, strOptString);
                        }
                    }
                });
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                C1150310fvm.LIZ().LJI("key_big_red_packet_data", "");
                final RedPacketModel redPacketModelExtract = RedPacketModel.extract(jSONObjectOptJSONObject);
                transmitHandler.post(new Runnable() { // from class: X.0fws
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1150950fwo interfaceC1150950fwo = this.b.c;
                        if (interfaceC1150950fwo != null) {
                            interfaceC1150950fwo.LIZ(redPacketModelExtract);
                        }
                    }
                });
                return;
            }
            transmitHandler.post(new Runnable() { // from class: X.0fwu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1150950fwo interfaceC1150950fwo = this.a.c;
                    if (interfaceC1150950fwo != null) {
                        interfaceC1150950fwo.onFailed(90002, "data null");
                    }
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.n.req1.BigRedPacketRequest", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            transmitHandler.post(new Runnable() { // from class: X.0fwr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1150950fwo interfaceC1150950fwo = this.b.c;
                    if (interfaceC1150950fwo != null) {
                        interfaceC1150950fwo.onFailed(90003, th.toString());
                    }
                }
            });
        }
    }

    public RunnableC1150960fwp(boolean z, HashMap<String, String> map, InterfaceC1150950fwo interfaceC1150950fwo) {
        this.c = interfaceC1150950fwo;
        this.a = z;
        if (map != null && map.size() > 0) {
            HashMap<String, String> map2 = new HashMap<>();
            this.b = map2;
            map2.putAll(map);
        }
    }
}
