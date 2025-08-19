package X;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0fvt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1150380fvt implements Runnable {
    public CallbackRunnable _d_p;
    public final InterfaceC1150350fvq a;

    @Override // java.lang.Runnable
    public final void run() {
        String strExecuteGet;
        try {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "InitSettingRequest_run_handler");
            TransmitHandler transmitHandler2 = transmitHandler;
            String strC = O.C(LuckyCatConfigManager.getInstance().addCommonParams(LuckyCatConfigManager.getInstance().getInitSettingUrl(), true), "&keys=next_req_interval,req_frequency_control_switch,next_refresh,max_get_inv_code_t,inv_code_patterns");
            if (C1150440fvz.LIZ()) {
                SsResponse ssResponseLIZIZ = C1150440fvz.LIZIZ(strC);
                if (ssResponseLIZIZ != null) {
                    strExecuteGet = (String) ssResponseLIZIZ.body();
                } else {
                    strExecuteGet = null;
                }
            } else {
                strExecuteGet = LuckyCatConfigManager.getInstance().executeGet(20480, strC);
            }
            if (TextUtils.isEmpty(strExecuteGet)) {
                transmitHandler2.post(new Runnable() { // from class: X.0fvv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1150350fvq interfaceC1150350fvq = this.a.a;
                        if (interfaceC1150350fvq != null) {
                            ((C1150340fvp) interfaceC1150350fvq).LIZ(90001, "response_empty");
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObject = new JSONObject(strExecuteGet);
            if (!C1142800fjf.LIZ(jSONObject)) {
                transmitHandler2.post(new Runnable() { // from class: X.0fvs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iOptInt = jSONObject.optInt("err_no");
                        String strOptString = jSONObject.optString("err_tips");
                        InterfaceC1150350fvq interfaceC1150350fvq = this.b.a;
                        if (interfaceC1150350fvq != null) {
                            ((C1150340fvp) interfaceC1150350fvq).LIZ(iOptInt, strOptString);
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                transmitHandler2.post(new Runnable() { // from class: X.0fvo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1150350fvq interfaceC1150350fvq = this.b.a;
                        if (interfaceC1150350fvq != null) {
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                            C1150340fvp c1150340fvp = (C1150340fvp) interfaceC1150350fvq;
                            c1150340fvp.getClass();
                            C1159330gAK.LIZIZ("update_setting");
                            c1150340fvp.LIZ.LIZIZ = true;
                            c1150340fvp.LIZ.LIZ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                            LuckyCatConfigManager.getInstance().onSettingUpdate(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            Context appContext = LuckyCatConfigManager.getInstance().getAppContext();
                            if (C1150320fvn.LIZ == null) {
                                synchronized (C1150320fvn.class) {
                                    if (C1150320fvn.LIZ == null) {
                                        C1150320fvn.LIZ = new C1150320fvn(appContext);
                                    }
                                }
                            }
                            C1150320fvn.LIZ.getClass();
                            C1150080fvP.f.LIZJ();
                            c1150340fvp.LIZ.LJ(true);
                        }
                    }
                });
                C1150310fvm.LIZ().LJI("init_settings", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
            } else {
                transmitHandler2.post(new Runnable() { // from class: X.0fvr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1150350fvq interfaceC1150350fvq = this.a.a;
                        if (interfaceC1150350fvq != null) {
                            ((C1150340fvp) interfaceC1150350fvq).LIZ(90002, "data_empty");
                        }
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.n.req1.InitSettingRequest", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler3, "InitSettingRequest_run");
            transmitHandler3.post(new Runnable() { // from class: X.0fvu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1150350fvq interfaceC1150350fvq = this.b.a;
                    if (interfaceC1150350fvq != null) {
                        ((C1150340fvp) interfaceC1150350fvq).LIZ(90003, th.toString());
                    }
                }
            });
        }
    }

    public RunnableC1150380fvt(C1150340fvp c1150340fvp) {
        this.a = c1150340fvp;
    }
}
