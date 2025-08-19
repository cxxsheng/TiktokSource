package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0g36, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1154850g36 implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final InterfaceC1154940g3F b;

    @Override // java.lang.Runnable
    public final void run() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BigRedPacketConfirmRequest_run_handler");
        try {
            String strExecutePost = LuckyCatConfigManager.getInstance().executePost(20480, LuckyCatConfigManager.getInstance().addCommonParams(this.a, true), new JSONObject());
            if (TextUtils.isEmpty(strExecutePost)) {
                transmitHandler.post(new Runnable() { // from class: X.0g39
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1154940g3F interfaceC1154940g3F = this.a.b;
                        if (interfaceC1154940g3F != null) {
                            ((C1154830g34) interfaceC1154940g3F).LIZ(90001, "response_empty", null);
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObject = new JSONObject(strExecutePost);
            if (!C1142800fjf.LIZ(jSONObject)) {
                transmitHandler.post(new Runnable() { // from class: X.0g37
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        int iOptInt = jSONObject.optInt("err_no");
                        String strOptString = jSONObject.optString("err_tips");
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        if (this.b.b != null) {
                            if (jSONObjectOptJSONObject != null) {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                            } else {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                            }
                            ((C1154830g34) this.b.b).LIZ(iOptInt, strOptString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                transmitHandler.post(new Runnable() { // from class: X.0g35
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1154940g3F interfaceC1154940g3F;
                        if (jSONObjectOptJSONObject == null && (interfaceC1154940g3F = this.b.b) != null) {
                            ((C1154830g34) interfaceC1154940g3F).LIZ(-1, "", null);
                        }
                        C1144150flq c1144150flqLIZIZ = LuckyCatUtils.LIZIZ(jSONObjectOptJSONObject);
                        InterfaceC1154940g3F interfaceC1154940g3F2 = this.b.b;
                        if (interfaceC1154940g3F2 != null) {
                            C1154830g34 c1154830g34 = (C1154830g34) interfaceC1154940g3F2;
                            try {
                                new JSONObject();
                                c1144150flqLIZIZ.getClass();
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.LuckyCatManager$9$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            InterfaceC1154820g33 interfaceC1154820g33 = c1154830g34.LIZ.LIZ;
                            if (interfaceC1154820g33 != null) {
                                interfaceC1154820g33.S0(c1144150flqLIZIZ);
                            }
                        }
                    }
                });
            } else {
                transmitHandler.post(new Runnable() { // from class: X.0g3A
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1154940g3F interfaceC1154940g3F = this.a.b;
                        if (interfaceC1154940g3F != null) {
                            ((C1154830g34) interfaceC1154940g3F).LIZ(90002, "data_empty", null);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.n.req1.BigRedPacketConfirmRequest", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            transmitHandler.post(new Runnable() { // from class: X.0g38
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1154940g3F interfaceC1154940g3F = this.b.b;
                    if (interfaceC1154940g3F != null) {
                        ((C1154830g34) interfaceC1154940g3F).LIZ(90003, th.toString(), null);
                    }
                }
            });
        }
    }

    public RunnableC1154850g36(String str, C1154830g34 c1154830g34) {
        this.b = c1154830g34;
        this.a = str;
    }
}
