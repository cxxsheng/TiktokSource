package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0HyP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC462660HyP implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ long a;
    public final /* synthetic */ InterfaceC462700HyT b;
    public final /* synthetic */ C462490Hy8 c;

    @Override // java.lang.Runnable
    public final void run() {
        C462510HyA c462510HyA = C462600HyJ.LIZ;
        final String strValueOf = String.valueOf(this.a);
        final C462680HyR c462680HyR = new C462680HyR(this);
        Runnable runnable = new Runnable(strValueOf, c462680HyR) { // from class: X.0HyO
            public CallbackRunnable _d_p;
            public final String a;
            public final InterfaceC462690HyS b;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                final int i = -1;
                try {
                    new HashMap().put("uid", this.a);
                    C462510HyA c462510HyA2 = C462600HyJ.LIZ;
                    InterfaceC462550HyE interfaceC462550HyE = c462510HyA2.LIZ;
                    if (interfaceC462550HyE != null) {
                        interfaceC462550HyE.getHost();
                        str = "https://praisewindow.ugsdk.cn";
                    } else {
                        str = null;
                    }
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append("/zebra/praise");
                    c462510HyA2.getClass();
                    if (TextUtils.isEmpty(null)) {
                        final String str2 = "http response is null";
                        RunnableC462660HyP runnableC462660HyP = ((C462680HyR) this.b).LIZ;
                        C462490Hy8 c462490Hy8 = runnableC462660HyP.c;
                        final InterfaceC462700HyT interfaceC462700HyT = runnableC462660HyP.b;
                        c462490Hy8.LIZ.post(new Runnable() { // from class: X.0HyQ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                interfaceC462700HyT.LIZ(i, str2);
                            }
                        });
                        return;
                    }
                    JSONObject jSONObject = new JSONObject((String) null);
                    final int iOptInt = jSONObject.optInt("errCode");
                    jSONObject.optString("message");
                    final String strOptString = jSONObject.optString("data");
                    if (jSONObject.optInt("dialogShow", -1) == 0) {
                        RunnableC462660HyP runnableC462660HyP2 = ((C462680HyR) this.b).LIZ;
                        C462490Hy8 c462490Hy82 = runnableC462660HyP2.c;
                        final InterfaceC462700HyT interfaceC462700HyT2 = runnableC462660HyP2.b;
                        TransmitHandler transmitHandler = c462490Hy82.LIZ;
                        final int i2 = 100;
                        transmitHandler.post(new Runnable() { // from class: X.0HyQ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                interfaceC462700HyT2.LIZ(i2, strOptString);
                            }
                        });
                        return;
                    }
                    RunnableC462660HyP runnableC462660HyP3 = ((C462680HyR) this.b).LIZ;
                    C462490Hy8 c462490Hy83 = runnableC462660HyP3.c;
                    final InterfaceC462700HyT interfaceC462700HyT3 = runnableC462660HyP3.b;
                    c462490Hy83.LIZ.post(new Runnable() { // from class: X.0HyQ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            interfaceC462700HyT3.LIZ(iOptInt, strOptString);
                        }
                    });
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.praisedialoglib.req1.GetDialogEnableThread", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    RunnableC462660HyP runnableC462660HyP4 = ((C462680HyR) this.b).LIZ;
                    C462490Hy8 c462490Hy84 = runnableC462660HyP4.c;
                    final InterfaceC462700HyT interfaceC462700HyT4 = runnableC462660HyP4.b;
                    TransmitHandler transmitHandler2 = c462490Hy84.LIZ;
                    final String str3 = "meet exception";
                    transmitHandler2.post(new Runnable() { // from class: X.0HyQ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            interfaceC462700HyT4.LIZ(i, str3);
                        }
                    });
                }
            }

            {
                this.a = strValueOf;
                this.b = c462680HyR;
            }
        };
        c462510HyA.getClass();
        C436180Gwn.LIZ.submit(runnable);
    }

    public RunnableC462660HyP(C462490Hy8 c462490Hy8, long j, C1142570fjI c1142570fjI) {
        this.c = c462490Hy8;
        this.a = j;
        this.b = c1142570fjI;
    }
}
