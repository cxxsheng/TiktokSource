package X;

import O.O;
import android.os.SystemClock;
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

/* renamed from: X.0gB1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1159760gB1 implements Runnable {
    public CallbackRunnable _d_p;
    public final InterfaceC1159980gBN a;

    @Override // java.lang.Runnable
    public final void run() {
        String urlPrefix;
        String strExecuteGet;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PedometerInitRequest_run_handler");
        try {
            C1158720g9L c1158720g9L = C1159550gAg.LIZ;
            if (c1158720g9L.LIZ != null) {
                urlPrefix = LuckyCatConfigManager.getInstance().getUrlPrefix();
            } else {
                urlPrefix = "";
            }
            String strC = O.C(urlPrefix, "task/walk/get_init_status");
            if (c1158720g9L.LIZ != null) {
                strExecuteGet = LuckyCatConfigManager.getInstance().executeGet(20480, strC);
            } else {
                strExecuteGet = null;
            }
            if (TextUtils.isEmpty(strExecuteGet)) {
                transmitHandler.post(new Runnable() { // from class: X.0gB3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1159980gBN interfaceC1159980gBN = this.a.a;
                        if (interfaceC1159980gBN != null) {
                            ((C1159770gB2) interfaceC1159980gBN).LIZ();
                        }
                    }
                });
                return;
            }
            JSONObject jSONObject = new JSONObject(strExecuteGet);
            final int iOptInt = jSONObject.optInt("err_no");
            jSONObject.optString("err_tips");
            if (iOptInt != 0) {
                transmitHandler.post(new Runnable(iOptInt) { // from class: X.0gB4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1159980gBN interfaceC1159980gBN = this.a.a;
                        if (interfaceC1159980gBN != null) {
                            ((C1159770gB2) interfaceC1159980gBN).LIZ();
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler2, "PedometerInitRequest_run");
                transmitHandler2.post(new Runnable() { // from class: X.0gB0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        long jOptLong = jSONObjectOptJSONObject.optLong("cur_unix_t");
                        InterfaceC1159980gBN interfaceC1159980gBN = this.b.a;
                        if (interfaceC1159980gBN != null) {
                            C1159770gB2 c1159770gB2 = (C1159770gB2) interfaceC1159980gBN;
                            c1159770gB2.getClass();
                            C1159200gA7.LIZ("LuckyCatPedometerSystemPedometer", "init_start_modify_time_inner_success");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("current time:");
                            sb.append(jOptLong);
                            StringBuilderCache.release(sb);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("current time:");
                            sb2.append(jOptLong);
                            C1159200gA7.LIZ("Pedometer: ", StringBuilderCache.release(sb2));
                            C1159740gAz c1159740gAz = c1159770gB2.LIZIZ;
                            c1159740gAz.LIZ = true;
                            c1159740gAz.LIZJ = jOptLong;
                            c1159740gAz.LIZIZ = SystemClock.elapsedRealtime();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("mResponseTimeStamp time:");
                            sb3.append(c1159770gB2.LIZIZ.LIZIZ);
                            StringBuilderCache.release(sb3);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("mResponseTimeStamp time:");
                            sb4.append(c1159770gB2.LIZIZ.LIZIZ);
                            C1159200gA7.LIZ("Pedometer: ", StringBuilderCache.release(sb4));
                            InterfaceC1160290gBs interfaceC1160290gBs = c1159770gB2.LIZ;
                            if (interfaceC1160290gBs != null) {
                                ((C1160600gCN) interfaceC1160290gBs).LIZ();
                            }
                        }
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.pedometer.im.n.req1.PedometerInitRequest", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            transmitHandler.post(new Runnable() { // from class: X.0gB5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1159980gBN interfaceC1159980gBN = this.a.a;
                    if (interfaceC1159980gBN != null) {
                        ((C1159770gB2) interfaceC1159980gBN).LIZ();
                    }
                }
            });
        }
    }

    public RunnableC1159760gB1(C1159770gB2 c1159770gB2) {
        this.a = c1159770gB2;
    }
}
