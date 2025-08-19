package X;

import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckycat.api.depend.SDKEventRecord;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Calendar;
import java.util.List;

/* renamed from: X.18LV, reason: invalid class name */
/* loaded from: classes40.dex */
public class C18LV implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C816680Vu3 a;
    public final /* synthetic */ InterfaceC21308518Ki b;
    public final /* synthetic */ IBridgeContext c;
    public final /* synthetic */ Activity d;
    public final /* synthetic */ C18LR e;

    @Override // java.lang.Runnable
    public final void run() {
        List<SDKEventRecord> listLJ;
        try {
            SDKEventRecord sDKEventRecord = new SDKEventRecord();
            C816680Vu3 c816680Vu3 = this.a;
            if (!c816680Vu3.LJII && (listLJ = this.b.LJ(c816680Vu3.LIZ)) != null && listLJ.size() > 0) {
                final C18LK c18lk = new C18LK(-3, "msg_remind_title_repeated");
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LuckyCatCalendarBridge$1_run");
                transmitHandler.post(new Runnable() { // from class: X.18Lb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C18LV c18lv = this.b;
                        IBridgeContext iBridgeContext = c18lv.c;
                        C18LR c18lr = c18lv.e;
                        C18LK c18lk2 = c18lk;
                        c18lr.getClass();
                        iBridgeContext.callback(C1151830fyE.LIZ(1, C18LR.LIZ(c18lk2), "success"));
                    }
                });
                return;
            }
            sDKEventRecord.LJJIII(this.a.LIZ);
            if (this.a.LJFF > System.currentTimeMillis()) {
                sDKEventRecord.LJJII(this.a.LJFF);
            } else {
                C816680Vu3 c816680Vu32 = this.a;
                if (c816680Vu32.LIZIZ >= 0 && c816680Vu32.LIZJ >= 0) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.set(11, this.a.LIZIZ);
                    calendar.set(12, this.a.LIZJ);
                    if (System.currentTimeMillis() >= calendar.getTimeInMillis()) {
                        calendar.set(5, calendar.get(5) + 1);
                    }
                    sDKEventRecord.LJJII(calendar.getTime().getTime());
                }
            }
            sDKEventRecord.LJIJ(this.a.LJFF + (r0.LJ * 60000));
            sDKEventRecord.LJIJJLI(true);
            sDKEventRecord.LJIL(Integer.valueOf(this.a.LIZLLL));
            sDKEventRecord.LJJ("DAILY");
            sDKEventRecord.LJIIZILJ(this.a.LJIIIIZZ);
            if (!TextUtils.isEmpty(this.a.LIZ)) {
                C816680Vu3 c816680Vu33 = this.a;
                if (c816680Vu33.LIZJ >= 0) {
                    if (!c816680Vu33.LJI && !this.b.LJFF(this.d)) {
                        C1160410gC4.LIZJ("LuckyCatBridge3", "host:no permission");
                        C21311018Lh.LJIIJ("add", false);
                        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler2, "LuckyCatCalendarBridge$1_run");
                        transmitHandler2.post(new Runnable() { // from class: X.18Lf
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.c.callback(C1151830fyE.LIZ(0, null, "failed"));
                            }
                        });
                        return;
                    }
                    this.b.LIZIZ(this.d, sDKEventRecord, new C18LX(this));
                    return;
                }
            }
            C1160410gC4.LIZJ("LuckyCatBridge3", "host:params not right");
            C21311018Lh.LJIIJ("add", true);
            final C18LK c18lk2 = new C18LK(-1, "msg_param_error");
            TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler3, "LuckyCatCalendarBridge$1_run");
            transmitHandler3.post(new Runnable() { // from class: X.18Lc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C18LV c18lv = this.b;
                    IBridgeContext iBridgeContext = c18lv.c;
                    C18LR c18lr = c18lv.e;
                    C18LK c18lk3 = c18lk2;
                    c18lr.getClass();
                    iBridgeContext.callback(C1151830fyE.LIZ(1, C18LR.LIZ(c18lk3), "success"));
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCalendarBridge$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("luckycatAddCalendarEvent error:");
            sb.append(th.getMessage());
            C1160410gC4.LIZIZ("LuckyCatBridge3", StringBuilderCache.release(sb));
            C21311018Lh.LJIIJ("add", false);
            TransmitHandler transmitHandler4 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler4, "LuckyCatCalendarBridge$1_run");
            transmitHandler4.post(new Runnable() { // from class: X.18Lg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c.callback(C1151830fyE.LIZ(0, null, "failed"));
                }
            });
        }
    }

    public C18LV(C18LR c18lr, C816680Vu3 c816680Vu3, InterfaceC21308518Ki interfaceC21308518Ki, IBridgeContext iBridgeContext, Activity activity) {
        this.e = c18lr;
        this.a = c816680Vu3;
        this.b = interfaceC21308518Ki;
        this.c = iBridgeContext;
        this.d = activity;
    }
}
