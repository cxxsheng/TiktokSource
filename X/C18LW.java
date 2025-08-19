package X;

import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.18LW, reason: invalid class name */
/* loaded from: classes40.dex */
public class C18LW implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ IBridgeContext b;
    public final /* synthetic */ InterfaceC21308518Ki c;
    public final /* synthetic */ C18LR d;

    @Override // java.lang.Runnable
    public final void run() {
        final C18LK c18lk;
        try {
            if (TextUtils.isEmpty(this.a)) {
                C1160410gC4.LIZJ("LuckyCatBridge3", "host:title is null");
                C21311018Lh.LJIIJ("check", true);
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LuckyCatCalendarBridge$3_run");
                transmitHandler.post(new Runnable() { // from class: X.18LZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C18LW c18lw = this.a;
                        IBridgeContext iBridgeContext = c18lw.b;
                        C18LR c18lr = c18lw.d;
                        C18LK c18lk2 = new C18LK(-1, "msg_param_error");
                        c18lr.getClass();
                        iBridgeContext.callback(C1151830fyE.LIZ(0, C18LR.LIZ(c18lk2), "failed"));
                    }
                });
                return;
            }
            if (this.c.LJ(this.a).size() > 0) {
                c18lk = new C18LK(0, "");
            } else {
                C1160410gC4.LIZJ("LuckyCatBridge3", "host:get calendar null");
                c18lk = new C18LK(-8, "msg_calendar_remind_not_exist");
            }
            C21311018Lh.LJIIJ("check", true);
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "LuckyCatCalendarBridge$3_run");
            transmitHandler2.post(new Runnable() { // from class: X.18Ld
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C18LW c18lw = this.b;
                    IBridgeContext iBridgeContext = c18lw.b;
                    C18LR c18lr = c18lw.d;
                    C18LK c18lk2 = c18lk;
                    c18lr.getClass();
                    iBridgeContext.callback(C1151830fyE.LIZ(1, C18LR.LIZ(c18lk2), "success"));
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCalendarBridge$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("luckycatCheckCalendarEvent error:");
            sb.append(th.getMessage());
            C1160410gC4.LIZIZ("LuckyCatBridge3", StringBuilderCache.release(sb));
            final String stackTraceString = Log.getStackTraceString(th);
            C21311018Lh.LJIIJ("check", true);
            TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler3, "LuckyCatCalendarBridge$3_run");
            transmitHandler3.post(new Runnable() { // from class: X.18La
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C18LW c18lw = this.b;
                    IBridgeContext iBridgeContext = c18lw.b;
                    C18LR c18lr = c18lw.d;
                    C18LK c18lk2 = new C18LK(-100, stackTraceString);
                    c18lr.getClass();
                    iBridgeContext.callback(C1151830fyE.LIZ(0, C18LR.LIZ(c18lk2), "failed"));
                }
            });
        }
    }

    public C18LW(C18LR c18lr, String str, IBridgeContext iBridgeContext, InterfaceC21308518Ki interfaceC21308518Ki) {
        this.d = c18lr;
        this.a = str;
        this.b = iBridgeContext;
        this.c = interfaceC21308518Ki;
    }
}
