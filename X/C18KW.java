package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.api.depend.SDKEventRecord;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.18KW, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18KW implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C18KT a;
    public final /* synthetic */ C21307718Ka b;
    public final /* synthetic */ InterfaceC21308518Ki c;
    public final /* synthetic */ InterfaceC21308118Ke d;

    public C18KW(C18KT c18kt, C21307718Ka c21307718Ka, InterfaceC21308518Ki interfaceC21308518Ki, C18KU c18ku) {
        this.a = c18kt;
        this.b = c21307718Ka;
        this.c = interfaceC21308518Ki;
        this.d = c18ku;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SDKEventRecord sDKEventRecordLIZ;
        List<SDKEventRecord> listLIZLLL;
        try {
            final ArrayList arrayList = new ArrayList();
            if (this.b.LIZIZ) {
                C1160410gC4.LIZJ("LuckyCatReadCalendarEventMethod", "host:findByTitle");
                String str = this.b.LIZJ;
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    C1160410gC4.LIZJ("LuckyCatReadCalendarEventMethod", "host:title not empty");
                    C21307718Ka c21307718Ka = this.b;
                    if (c21307718Ka.LIZLLL) {
                        listLIZLLL = this.c.LJ(c21307718Ka.LIZJ);
                    } else {
                        listLIZLLL = this.c.LIZLLL(c21307718Ka.LIZJ);
                    }
                    for (SDKEventRecord sDKEventRecord : listLIZLLL) {
                        this.a.getClass();
                        arrayList.add(C18KT.LJ(sDKEventRecord));
                    }
                }
            } else {
                C1160410gC4.LIZJ("LuckyCatReadCalendarEventMethod", "host:findBy id ");
                String str2 = this.b.LIZ;
                if (str2 != null && (sDKEventRecordLIZ = this.c.LIZ(str2)) != null) {
                    C1160410gC4.LIZJ("LuckyCatReadCalendarEventMethod", "host:find event");
                    this.a.getClass();
                    arrayList.add(C18KT.LJ(sDKEventRecordLIZ));
                }
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LuckyCatReadCalendarEventXBridge$handle$1_run");
            transmitHandler.post(new Runnable() { // from class: X.18KZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List list = arrayList;
                    if (list != null && Integer.valueOf(list.size()).intValue() >= 1) {
                        this.a.d.LIZ((C18KX) arrayList.get(0));
                    } else {
                        this.a.d.onFailure(0, "read calendar but got a null.");
                    }
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.cal.LuckyCatReadCalendarEventXBridge$handle$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            C1160410gC4.LIZ("LuckyCatStorageBridge", th.getMessage());
            C1160410gC4.LIZJ("LuckyCatStorageBridge", th.getMessage());
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "LuckyCatReadCalendarEventXBridge$handle$1_run");
            transmitHandler2.post(new Runnable() { // from class: X.18Kd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d.onFailure(0, "read exception.");
                }
            });
        }
    }
}
