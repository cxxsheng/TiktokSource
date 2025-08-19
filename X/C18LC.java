package X;

import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18LC, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18LC implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ C1151110fx4 b;
    public final /* synthetic */ InterfaceC21308518Ki c;

    public C18LC(String str, C1151110fx4 c1151110fx4, InterfaceC21308518Ki interfaceC21308518Ki) {
        this.a = str;
        this.b = c1151110fx4;
        this.c = interfaceC21308518Ki;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final C18LK c18lk;
        try {
            C1160410gC4.LIZJ("LuckyCatBridge3", "using host ability");
            if (TextUtils.isEmpty(this.a)) {
                C1160410gC4.LIZJ("LuckyCatBridge3", "host:title is empty");
                C21311018Lh.LJIIJ("check", false);
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LuckyCatCheckCalendarEventMethod$handle$2_run");
                transmitHandler.post(new Runnable() { // from class: X.18LD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.b.LIZ(1, C18LJ.LIZ(new C18LK(-1, "msg_param_error")), "success");
                    }
                });
                return;
            }
            if (this.c.LJ(this.a).size() > 0) {
                C1160410gC4.LIZJ("LuckyCatBridge3", "host:find");
                c18lk = new C18LK(0, "");
            } else {
                C1160410gC4.LIZJ("LuckyCatBridge3", "host:not find");
                c18lk = new C18LK(-8, "msg_calendar_remind_not_exist");
            }
            C21311018Lh.LJIIJ("check", true);
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "LuckyCatCheckCalendarEventMethod$handle$2_run");
            transmitHandler2.post(new Runnable() { // from class: X.18LE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b.LIZ(1, C18LJ.LIZ(c18lk), "success");
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.LuckyCatCheckCalendarEventMethod$handle$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            C21311018Lh.LJIIJ("check", false);
            String stackTraceString = Log.getStackTraceString(th);
            Intrinsics.checkExpressionValueIsNotNull(stackTraceString, "Log.getStackTraceString(throwable)");
            th.getMessage();
            C1160410gC4.LIZJ("LuckyCatStorageBridge", th.getMessage());
            final C18LK c18lk2 = new C18LK(-100, stackTraceString);
            TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler3, "LuckyCatCheckCalendarEventMethod$handle$2_run");
            transmitHandler3.post(new Runnable() { // from class: X.18LI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b.LIZ(1, C18LJ.LIZ(c18lk2), "success");
                }
            });
        }
    }
}
