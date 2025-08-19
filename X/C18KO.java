package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.api.depend.SDKEventRecord;
import com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.calendar.model.CalendarErrorCode;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.18KO, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18KO implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C18KF a;
    public final /* synthetic */ C18KG b;
    public final /* synthetic */ InterfaceC21308518Ki c;
    public final /* synthetic */ Context d;

    public C18KO(C18KF c18kf, C18KL c18kl, InterfaceC21308518Ki interfaceC21308518Ki, Context context) {
        this.a = c18kf;
        this.b = c18kl;
        this.c = interfaceC21308518Ki;
        this.d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            String str = this.a.LIZ;
            if (str != null && str.length() != 0) {
                SDKEventRecord sDKEventRecord = new SDKEventRecord();
                sDKEventRecord.LJJII(this.a.LJ);
                sDKEventRecord.LJIJ(this.a.LJFF);
                sDKEventRecord.LJJIII(this.a.LJI);
                Long l = this.a.LJIIIZ;
                if (l != null) {
                    sDKEventRecord.LJIILJJIL(Integer.valueOf((int) (l.longValue() / 60000)));
                }
                sDKEventRecord.LJIIZILJ(this.a.LJII);
                String str2 = this.a.LIZ;
                if (str2 == null) {
                    str2 = "";
                }
                sDKEventRecord.LJIJI(str2);
                sDKEventRecord.LJIILL(this.a.LJIIIIZZ);
                sDKEventRecord.LJIJJ(this.a.LJIIJ);
                sDKEventRecord.LJIILLIIL(this.a.LJIIJJI);
                sDKEventRecord.LJIJJLI(this.a.LJIIL);
                C18KF c18kf = this.a;
                if (c18kf.LJIIL) {
                    sDKEventRecord.LJJ(c18kf.LIZIZ);
                    sDKEventRecord.LJJI(this.a.LIZJ);
                    sDKEventRecord.LJIL(this.a.LIZLLL);
                }
                this.c.LIZIZ(this.d, sDKEventRecord, new C18KN(this));
                return;
            }
            C1160410gC4.LIZJ("LuckyCatAddCalendarEventMethod", "host:id is null");
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LuckyCatAddCalendarEventXBridge$handle$1_run");
            transmitHandler.post(new Runnable() { // from class: X.18KR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b.onFailure(CalendarErrorCode.InvalidParameter.getValue(), "create calendar failed!");
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.cal.LuckyCatAddCalendarEventXBridge$handle$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            C1160410gC4.LIZJ("LuckyCatStorageBridge", th.getMessage());
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "LuckyCatAddCalendarEventXBridge$handle$1_run");
            transmitHandler2.post(new Runnable() { // from class: X.18KS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b.onFailure(CalendarErrorCode.Failed.getValue(), "create calendar failed!");
                }
            });
        }
    }
}
