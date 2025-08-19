package X;

import O.O;
import android.os.IBinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kite_device.worker.loader.utils.MiDetectHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.security.xsof.IMiSafetyDetectServer;

/* renamed from: X.0I6B, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0I6B implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ IBinder a;
    public final /* synthetic */ C0I6A b;

    @Override // java.lang.Runnable
    public final void run() {
        C0HQY.LIZLLL("MiDetectHelper# ", O.C("onServiceConnected# ", ThreadMethodProxy.currentThread().getName()));
        try {
            try {
                MiDetectHelper.LJII = IMiSafetyDetectServer.Stub.asInterface(this.a);
                if (MiDetectHelper.LJII != null) {
                    this.a.linkToDeath(new IBinder.DeathRecipient() { // from class: X.0I6E
                        @Override // android.os.IBinder.DeathRecipient
                        public final void binderDied() {
                            getClass();
                            MiDetectHelper.LJI = false;
                            MiDetectHelper.LJFF = false;
                            MiDetectHelper.LJII = null;
                        }
                    }, 0);
                    MiDetectHelper.LJI = true;
                    MiDetectHelper.LJFF = false;
                    Object obj = MiDetectHelper.LJ;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                    return;
                }
                throw new RuntimeException("service is null");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.loa.ut.MiDetectHelper$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                C0HQY.LIZJ("MiDetectHelper# ", e);
                MiDetectHelper.LJI = true;
                MiDetectHelper.LJFF = false;
                Object obj2 = MiDetectHelper.LJ;
                synchronized (obj2) {
                    obj2.notifyAll();
                }
            }
        } catch (Throwable th) {
            MiDetectHelper.LJI = true;
            MiDetectHelper.LJFF = false;
            Object obj3 = MiDetectHelper.LJ;
            synchronized (obj3) {
                obj3.notifyAll();
                throw th;
            }
        }
    }

    public C0I6B(C0I6A c0i6a, IBinder iBinder) {
        this.b = c0i6a;
        this.a = iBinder;
    }
}
