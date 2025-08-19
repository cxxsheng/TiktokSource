package X;

import com.bytedance.apm.MonitorCoreExceptionManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.monitor.util.thread.AsyncTaskType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0jQr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284900jQr implements InterfaceC1286530jTU {
    public static final Object LJFF = new Object();
    public volatile C460230HuU LIZ;
    public volatile C460230HuU LIZIZ;
    public volatile C460230HuU LIZJ;
    public final Map<AsyncTaskType, Long> LIZLLL = new ConcurrentHashMap(3);
    public InterfaceC1286600jTb LJ;

    public final C460230HuU LIZJ() {
        if (this.LIZ == null) {
            synchronized (LJFF) {
                if (this.LIZ == null) {
                    LJ();
                }
            }
        }
        return this.LIZ;
    }

    public final C460230HuU LIZLLL() {
        if (this.LIZJ == null) {
            synchronized (LJFF) {
                if (this.LIZJ == null) {
                    LJI();
                }
            }
        }
        return this.LIZJ;
    }

    public final void LJ() {
        synchronized (LJFF) {
            if (this.LIZ == null) {
                ThreadFactoryC1285020jR3 threadFactoryC1285020jR3 = new ThreadFactoryC1285020jR3("io-task");
                threadFactoryC1285020jR3.b = new InterfaceC1286320jT9() { // from class: X.0jRQ
                    @Override // X.InterfaceC1286320jT9
                    public final void LIZ(long j) {
                        ((ConcurrentHashMap) this.LIZ.LIZLLL).put(AsyncTaskType.IO, Long.valueOf(j));
                    }
                };
                this.LIZ = new C460230HuU(threadFactoryC1285020jR3);
            }
        }
    }

    public final void LJFF() {
        synchronized (LJFF) {
            if (this.LIZIZ == null) {
                ThreadFactoryC1285020jR3 threadFactoryC1285020jR3 = new ThreadFactoryC1285020jR3("light-weight-task");
                threadFactoryC1285020jR3.b = new InterfaceC1286320jT9() { // from class: X.0jRR
                    @Override // X.InterfaceC1286320jT9
                    public final void LIZ(long j) {
                        ((ConcurrentHashMap) this.LIZ.LIZLLL).put(AsyncTaskType.LIGHT_WEIGHT, Long.valueOf(j));
                    }
                };
                this.LIZIZ = new C460230HuU(threadFactoryC1285020jR3);
            }
        }
    }

    public final void LJI() {
        synchronized (LJFF) {
            if (this.LIZJ == null) {
                ThreadFactoryC1285020jR3 threadFactoryC1285020jR3 = new ThreadFactoryC1285020jR3("time-sensitive-task");
                threadFactoryC1285020jR3.b = new InterfaceC1286320jT9() { // from class: X.0jRS
                    @Override // X.InterfaceC1286320jT9
                    public final void LIZ(long j) {
                        ((ConcurrentHashMap) this.LIZ.LIZLLL).put(AsyncTaskType.TIME_SENSITIVE, Long.valueOf(j));
                    }
                };
                this.LIZJ = new C460230HuU(threadFactoryC1285020jR3);
            }
        }
    }

    public final void LJII(InterfaceRunnableC1286260jT3 interfaceRunnableC1286260jT3) {
        if (interfaceRunnableC1286260jT3 == null) {
            return;
        }
        try {
            LIZIZ(interfaceRunnableC1286260jT3).submit(interfaceRunnableC1286260jT3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.uti.thr2.AsyncTaskManager", "po", "java/lang/Throwable", ProfileManager.VERSION);
            LIZ(th, "Apm-Async-task-post");
        }
    }

    public final C460230HuU LIZIZ(InterfaceRunnableC1286260jT3 interfaceRunnableC1286260jT3) {
        AsyncTaskType taskType = interfaceRunnableC1286260jT3.getTaskType();
        if (taskType == AsyncTaskType.IO) {
            return LIZJ();
        }
        if (taskType == AsyncTaskType.TIME_SENSITIVE) {
            return LIZLLL();
        }
        if (this.LIZIZ == null) {
            synchronized (LJFF) {
                if (this.LIZIZ == null) {
                    LJFF();
                }
            }
        }
        return this.LIZIZ;
    }

    public final void LJIIIZ(InterfaceRunnableC1286260jT3 interfaceRunnableC1286260jT3) {
        if (interfaceRunnableC1286260jT3 == null) {
            return;
        }
        try {
            C460230HuU c460230HuULIZIZ = LIZIZ(interfaceRunnableC1286260jT3);
            ThreadPoolExecutor threadPoolExecutor = c460230HuULIZIZ.d;
            if (threadPoolExecutor != null) {
                threadPoolExecutor.remove(interfaceRunnableC1286260jT3);
            }
            c460230HuULIZIZ.LIZ(interfaceRunnableC1286260jT3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.uti.thr2.AsyncTaskManager", "remta", "java/lang/Throwable", ProfileManager.VERSION);
            LIZ(th, "Apm-Async-task-removeTask");
        }
    }

    public final void LIZ(Throwable th, String str) {
        MonitorCoreExceptionManager.ExceptionCallBack exceptionCallBack;
        InterfaceC1286600jTb interfaceC1286600jTb = this.LJ;
        if (interfaceC1286600jTb != null && (exceptionCallBack = ((C1286010jSe) interfaceC1286600jTb).LIZ.mExceptionCallBack) != null) {
            exceptionCallBack.directReportError(th, str);
        }
    }

    public final void LJIIIIZZ(InterfaceRunnableC1286260jT3 interfaceRunnableC1286260jT3, long j) {
        if (interfaceRunnableC1286260jT3 == null) {
            return;
        }
        try {
            C460230HuU c460230HuULIZIZ = LIZIZ(interfaceRunnableC1286260jT3);
            c460230HuULIZIZ.getClass();
            c460230HuULIZIZ.LIZJ(c460230HuULIZIZ.schedule(interfaceRunnableC1286260jT3, j, TimeUnit.MILLISECONDS), interfaceRunnableC1286260jT3.hashCode(), false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.uti.thr2.AsyncTaskManager", "postDelayed", "java/lang/Throwable", ProfileManager.VERSION);
            LIZ(th, "Apm-Async-task-postDelayed");
        }
    }
}
