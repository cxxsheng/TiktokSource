package X;

import android.os.Build;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;

/* renamed from: X.0jSR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1285880jSR implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ MainThreadMonitor a;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0jSV] */
    @Override // java.lang.Runnable
    public final void run() throws NoSuchMethodException, SecurityException {
        Method declaredMethod;
        try {
            MainThreadMonitor mainThreadMonitor = this.a;
            mainThreadMonitor.LJIILJJIL = new Runnable() { // from class: X.0jSV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        MainThreadMonitor mainThreadMonitor2 = this.a.a;
                        mainThreadMonitor2.getClass();
                        try {
                            long[] jArr = mainThreadMonitor2.LJIIIZ;
                            if (jArr == null) {
                                mainThreadMonitor2.LJJ = AbstractC1285950jSY.LIZIZ;
                            } else {
                                mainThreadMonitor2.LJJ = jArr[1] / 1000000;
                            }
                            mainThreadMonitor2.LJFF = true;
                        } finally {
                            mainThreadMonitor2.LJIIL = false;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.apm.blo.tra2.MainThreadMonitor$3$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            };
            mainThreadMonitor.LJII = MainThreadMonitor.LJIIJ(mainThreadMonitor.LJIIJJI, "mLock");
            MainThreadMonitor mainThreadMonitor2 = this.a;
            if (mainThreadMonitor2.LJII == null) {
                mainThreadMonitor2.LJII = MainThreadMonitor.LJIIIZ(mainThreadMonitor2.LJIIJJI, "mLock");
            }
            MainThreadMonitor mainThreadMonitor3 = this.a;
            mainThreadMonitor3.LJIIIIZZ = (Object[]) MainThreadMonitor.LJIIJ(mainThreadMonitor3.LJIIJJI, "mCallbackQueues");
            MainThreadMonitor mainThreadMonitor4 = this.a;
            if (mainThreadMonitor4.LJIIIIZZ == null) {
                mainThreadMonitor4.LJIIIIZZ = (Object[]) MainThreadMonitor.LJIIIZ(mainThreadMonitor4.LJIIJJI, "mCallbackQueues");
            }
            int i = Build.VERSION.SDK_INT;
            if (i != 28) {
                if (i > 28) {
                    MainThreadMonitor mainThreadMonitor5 = this.a;
                    mainThreadMonitor5.LJIIIZ = (long[]) MainThreadMonitor.LJIIIZ(MainThreadMonitor.LJIIIZ(mainThreadMonitor5.LJIIJJI, "mFrameInfo"), "frameInfo");
                } else {
                    MainThreadMonitor mainThreadMonitor6 = this.a;
                    mainThreadMonitor6.LJIIIZ = (long[]) MainThreadMonitor.LJIIJ(MainThreadMonitor.LJIIJ(mainThreadMonitor6.LJIIJJI, "mFrameInfo"), "mFrameInfo");
                }
            } else {
                MainThreadMonitor mainThreadMonitor7 = this.a;
                mainThreadMonitor7.LJIIIZ = (long[]) MainThreadMonitor.LJIIIZ(MainThreadMonitor.LJIIIZ(mainThreadMonitor7.LJIIJJI, "mFrameInfo"), "mFrameInfo");
            }
            if (this.a.LJIIIZ == null) {
                EnsureManager.ensureNotReachHere("FrameInfoIsNull");
            }
            if (this.a.LJII == null) {
                EnsureManager.ensureNotReachHere("CallbackQueueLockIsNull");
            }
            if (this.a.LJIIIIZZ == null) {
                EnsureManager.ensureNotReachHere("callbackQueuesIsNull");
            }
            MainThreadMonitor mainThreadMonitor8 = this.a;
            try {
                declaredMethod = mainThreadMonitor8.LJIIIIZZ[0].getClass().getDeclaredMethod("addCallbackLocked", Long.TYPE, Object.class, Object.class);
                declaredMethod.setAccessible(true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.blo.tra2.MainThreadMonitor", "reflectChoreographerMethod", "java/lang/Exception", ProfileManager.VERSION);
                declaredMethod = null;
            }
            mainThreadMonitor8.LJIIJ = declaredMethod;
            MainThreadMonitor mainThreadMonitor9 = this.a;
            mainThreadMonitor9.LIZIZ(mainThreadMonitor9.LJIILJJIL);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.apm.blo.tra2.MainThreadMonitor$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e2, "MainThreadMonitor_fullFps");
        }
    }

    public RunnableC1285880jSR(MainThreadMonitor mainThreadMonitor) {
        this.a = mainThreadMonitor;
    }
}
