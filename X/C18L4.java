package X;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.api.depend.SDKEventRecord;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.18L4, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18L4 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ C1151110fx4 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ InterfaceC21308518Ki d;
    public final /* synthetic */ Activity e;

    public C18L4(String str, C1151110fx4 c1151110fx4, boolean z, InterfaceC21308518Ki interfaceC21308518Ki, Activity activity) {
        this.a = str;
        this.b = c1151110fx4;
        this.c = z;
        this.d = interfaceC21308518Ki;
        this.e = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<SDKEventRecord> listLIZLLL;
        try {
            if (TextUtils.isEmpty(this.a)) {
                C1160410gC4.LIZJ("LuckyCatBridge3", "host:title is empty");
                C21311018Lh.LJIIJ("delete", true);
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LuckyCatDeleteCalendarEventMethod$handle$2_run");
                transmitHandler.post(new Runnable() { // from class: X.18L8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.b.LIZ(1, C18LJ.LIZ(new C18LK(-1, "msg_param_error")), "success");
                    }
                });
                return;
            }
            if (this.c) {
                listLIZLLL = this.d.LJ(this.a);
            } else {
                listLIZLLL = this.d.LIZLLL(this.a);
            }
            if (listLIZLLL != null && !listLIZLLL.isEmpty()) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = null;
                for (SDKEventRecord sDKEventRecord : listLIZLLL) {
                    this.d.LIZJ(this.e, sDKEventRecord.LJFF(), new C18LG(this, objectRef, listLIZLLL, sDKEventRecord));
                }
                return;
            }
            C1160410gC4.LIZJ("LuckyCatBridge3", "host:can not find event");
            C21311018Lh.LJIIJ("delete", true);
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "LuckyCatDeleteCalendarEventMethod$handle$2_run");
            transmitHandler2.post(new Runnable() { // from class: X.18L7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b.LIZ(1, C18LJ.LIZ(new C18LK(-100, "")), "success");
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.LuckyCatDeleteCalendarEventMethod$handle$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            String stackTraceString = Log.getStackTraceString(th);
            Intrinsics.checkExpressionValueIsNotNull(stackTraceString, "Log.getStackTraceString(throwable)");
            th.getMessage();
            C1160410gC4.LIZJ("LuckyCatStorageBridge", th.getMessage());
            final C18LK c18lk = new C18LK(-100, stackTraceString);
            C21311018Lh.LJIIJ("delete", false);
            TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler3, "LuckyCatDeleteCalendarEventMethod$handle$2_run");
            transmitHandler3.post(new Runnable() { // from class: X.18L9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b.LIZ(1, C18LJ.LIZ(c18lk), "success");
                }
            });
        }
    }
}
