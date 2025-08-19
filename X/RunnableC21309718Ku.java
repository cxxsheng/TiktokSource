package X;

import android.content.Context;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.api.depend.SDKEventRecord;
import com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.calendar.model.CalendarErrorCode;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.18Ku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class RunnableC21309718Ku implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C21309118Ko a;
    public final /* synthetic */ InterfaceC21309418Kr b;
    public final /* synthetic */ InterfaceC21308518Ki c;
    public final /* synthetic */ Context d;

    public RunnableC21309718Ku(C21309118Ko c21309118Ko, C21309018Kn c21309018Kn, InterfaceC21308518Ki interfaceC21308518Ki, Context context) {
        this.a = c21309118Ko;
        this.b = c21309018Kn;
        this.c = interfaceC21308518Ki;
        this.d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<SDKEventRecord> listLIZLLL;
        if (this.a.LIZIZ) {
            C1160410gC4.LIZJ("LuckyCatDeleteCalendarEventMethod", "host:findByTitle");
            try {
                String str = this.a.LIZJ;
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    if (this.a.LIZLLL) {
                        listLIZLLL = this.c.LJ(str);
                    } else {
                        listLIZLLL = this.c.LIZLLL(str);
                    }
                    if (listLIZLLL.size() > 0) {
                        C1160410gC4.LIZJ("LuckyCatDeleteCalendarEventMethod", "host:find event");
                        for (SDKEventRecord sDKEventRecord : listLIZLLL) {
                            this.c.LIZJ(this.d, sDKEventRecord.LJFF(), new C21309818Kv(this, sDKEventRecord, listLIZLLL));
                        }
                        return;
                    }
                    C1160410gC4.LIZJ("LuckyCatDeleteCalendarEventMethod", "host:event not found");
                    C21311018Lh.LJIIJ("delete", false);
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "LuckyCatRemoveCalendarEventXBridge$handle$1_run");
                    transmitHandler.post(new Runnable() { // from class: X.18Kz
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.b.onFailure(CalendarErrorCode.Failed.getValue(), "delete failed.");
                        }
                    });
                    return;
                }
                C1160410gC4.LIZJ("LuckyCatDeleteCalendarEventMethod", "host:title is null");
                this.b.onFailure(CalendarErrorCode.Failed.getValue(), "delete failed.");
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.cal.LuckyCatRemoveCalendarEventXBridge$handle$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                C21311018Lh.LJIIJ("delete", false);
                Intrinsics.checkExpressionValueIsNotNull(Log.getStackTraceString(th), "Log.getStackTraceString(throwable)");
                C1160410gC4.LIZJ("LuckyCatStorageBridge", th.getMessage());
                TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler2, "LuckyCatRemoveCalendarEventXBridge$handle$1_run");
                transmitHandler2.post(new Runnable() { // from class: X.18L0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.b.onFailure(CalendarErrorCode.Failed.getValue(), "delete failed.");
                    }
                });
                return;
            }
        }
        C1160410gC4.LIZJ("LuckyCatDeleteCalendarEventMethod", "host:findById");
        try {
            String str2 = this.a.LIZ;
            if (str2 != null && str2.length() != 0) {
                this.c.LIZJ(this.d, str2, new C21310118Ky(this));
                return;
            }
            TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler3, "LuckyCatRemoveCalendarEventXBridge$handle$1_run");
            transmitHandler3.post(new Runnable() { // from class: X.18L1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b.onFailure(CalendarErrorCode.Failed.getValue(), "delete failed.");
                }
            });
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.con.js.xb.cal.LuckyCatRemoveCalendarEventXBridge$handle$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            C1160410gC4.LIZJ("LuckyCatStorageBridge", th2.getMessage());
            TransmitHandler transmitHandler4 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler4, "LuckyCatRemoveCalendarEventXBridge$handle$1_run");
            transmitHandler4.post(new Runnable() { // from class: X.18L2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b.onFailure(CalendarErrorCode.Failed.getValue(), "delete fail");
                }
            });
        }
    }
}
