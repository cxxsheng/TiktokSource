package X;

import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0IAF, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IAF {
    public static final C466290IAe LIZ = new C466290IAe();
    public static final C466190I9u LIZIZ = new C466190I9u();

    public static C0IB7 LIZ() {
        return LIZIZ.LJI;
    }

    public static void LIZIZ() {
        long j;
        C466190I9u c466190I9u = LIZIZ;
        Integer numLIZLLL = c466190I9u.LIZLLL();
        C466030I9e c466030I9eLJFF = c466190I9u.LJFF();
        if (numLIZLLL != null) {
            if (c466030I9eLJFF == null || TextUtils.isEmpty(c466030I9eLJFF.a) || TextUtils.isEmpty(c466030I9eLJFF.b)) {
                C0IAG c0iag = c466190I9u.LIZLLL;
                if (c0iag.LIZLLL.get() == null) {
                    C0I9Q.LIZ("tryWaitingForInstallFinishWithOldWay");
                    synchronized (c0iag.LIZ) {
                        c0iag.LIZJ(numLIZLLL);
                        if (!c0iag.LJ) {
                            if (Looper.myLooper() == C442550HGw.LIZLLL(String.valueOf(numLIZLLL))) {
                                C0I9Q.LJ(new RuntimeException("did generate at this thread,you shouldn't block this thread"));
                            }
                            if (c0iag.LJFF) {
                                j = 4000;
                            } else {
                                j = 1500;
                            }
                            if (!c0iag.LIZIZ) {
                                try {
                                    c0iag.LIZ.wait(j);
                                } catch (InterruptedException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.bdinstall.InstallWaitingLock", "tryWaitingForInstallFinishInOldWay", "java/lang/InterruptedException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                            c0iag.LJ = true;
                            C0I9Q.LIZ("tryWaitingForInstallFinishWithOldWay finish");
                        }
                    }
                }
                c466190I9u.LJFF();
            }
        }
    }
}
