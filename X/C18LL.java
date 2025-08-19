package X;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckycat.api.depend.SDKEventRecord;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.18LL, reason: invalid class name */
/* loaded from: classes40.dex */
public class C18LL implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ IBridgeContext b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ InterfaceC21308518Ki d;
    public final /* synthetic */ Activity e;
    public final /* synthetic */ C18LR f;

    @Override // java.lang.Runnable
    public final void run() {
        List<SDKEventRecord> listLIZLLL;
        boolean z;
        try {
            if (TextUtils.isEmpty(this.a)) {
                C1160410gC4.LIZJ("LuckyCatBridge3", "host:title is null");
                C21311018Lh.LJIIJ("delete", false);
                final C18LK c18lk = new C18LK(-1, "msg_param_error");
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LuckyCatCalendarBridge$5_run");
                transmitHandler.post(new Runnable() { // from class: X.18LP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C18LL c18ll = this.b;
                        IBridgeContext iBridgeContext = c18ll.b;
                        C18LR c18lr = c18ll.f;
                        C18LK c18lk2 = c18lk;
                        c18lr.getClass();
                        iBridgeContext.callback(C1151830fyE.LIZ(1, C18LR.LIZ(c18lk2), "success"));
                    }
                });
                return;
            }
            new ArrayList();
            if (this.c) {
                listLIZLLL = this.d.LJ(this.a);
            } else {
                listLIZLLL = this.d.LIZLLL(this.a);
            }
            if (listLIZLLL.isEmpty()) {
                C1160410gC4.LIZJ("LuckyCatBridge3", "host:record is null");
                C21311018Lh.LJIIJ("delete", false);
                final C18LK c18lk2 = new C18LK(-9, "msg_calendar_remind_query_cursor_null");
                TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler2, "LuckyCatCalendarBridge$5_run");
                transmitHandler2.post(new Runnable() { // from class: X.18LQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C18LL c18ll = this.b;
                        IBridgeContext iBridgeContext = c18ll.b;
                        C18LR c18lr = c18ll.f;
                        C18LK c18lk3 = c18lk2;
                        c18lr.getClass();
                        iBridgeContext.callback(C1151830fyE.LIZ(1, C18LR.LIZ(c18lk3), "success"));
                    }
                });
                return;
            }
            C18LK[] c18lkArr = {null};
            for (int i = 0; i < listLIZLLL.size(); i++) {
                SDKEventRecord sDKEventRecord = listLIZLLL.get(i);
                if (i == listLIZLLL.size() - 1) {
                    z = true;
                } else {
                    z = false;
                }
                this.d.LIZJ(this.e, sDKEventRecord.LJFF(), new C18LM(this, sDKEventRecord, c18lkArr, z));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCalendarBridge$5", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("luckycatDeleteCalendarEvent error:");
            sb.append(th.getMessage());
            C1160410gC4.LIZIZ("LuckyCatBridge3", StringBuilderCache.release(sb));
            final String stackTraceString = Log.getStackTraceString(th);
            C21311018Lh.LJIIJ("delete", false);
            TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler3, "LuckyCatCalendarBridge$5_run");
            transmitHandler3.post(new Runnable() { // from class: X.18LO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C18LL c18ll = this.b;
                    IBridgeContext iBridgeContext = c18ll.b;
                    C18LR c18lr = c18ll.f;
                    C18LK c18lk3 = new C18LK(-100, stackTraceString);
                    c18lr.getClass();
                    iBridgeContext.callback(C1151830fyE.LIZ(0, C18LR.LIZ(c18lk3), "failed"));
                }
            });
        }
    }

    public C18LL(C18LR c18lr, String str, IBridgeContext iBridgeContext, boolean z, InterfaceC21308518Ki interfaceC21308518Ki, Activity activity) {
        this.f = c18lr;
        this.a = str;
        this.b = iBridgeContext;
        this.c = z;
        this.d = interfaceC21308518Ki;
        this.e = activity;
    }
}
