package X;

import android.os.Handler;
import android.os.SystemClock;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;

/* renamed from: X.14Sz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20311814Sz implements C14ZF {
    public final /* synthetic */ C14T1 a;
    public final /* synthetic */ C20311714Sy b;

    @Override // X.C14ZF
    public final void LJJIIZI(boolean z) {
        synchronized (this) {
            C20311714Sy c20311714Sy = this.b;
            long j = c20311714Sy.a;
            if (z && j > 0) {
                c20311714Sy.a = 0L;
                this.a.LJLJI(this);
                TransmitHandler transmitHandler = new TransmitHandler(((C14T0) C0HKM.LIZ(C14T0.class)).get(), (Handler.Callback) null);
                QmiHandler.setName2(transmitHandler, "WsMonitor$1_onWsStatusChanged_handler");
                final long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
                transmitHandler.post(new Runnable() { // from class: X.14Sx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        this.b.b.LIZ(jElapsedRealtime);
                    }
                });
                this.b.LIZIZ(new Runnable() { // from class: X.14Sw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            ProcessLifecycleOwner.get().getLifecycle().removeObserver(this.a.b);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.sy.v4.mon.WsMonitor$1$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            C20332614aP.LIZIZ("there is something wrong when remove life cycle Observer,maybe someone add addObserver in work thread");
                        }
                    }
                });
            }
        }
    }

    public C20311814Sz(C20311714Sy c20311714Sy, C14T1 c14t1) {
        this.b = c20311714Sy;
        this.a = c14t1;
    }
}
