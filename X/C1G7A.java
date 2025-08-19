package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.reparo.IReparoConfig;
import com.bytedance.reparo.core.common.event.Event;
import com.bytedance.reparo.core.exception.PatchException;
import com.bytedance.reparo.secondary.Logger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1G7A, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G7A {
    public static long LJIIJ = 5000;
    public static volatile C1G7A LJIIJJI;
    public volatile long LIZ;
    public final C2331271G7e LIZJ;
    public C1G8D LIZLLL;
    public Application LJ;
    public volatile boolean LJFF;
    public volatile boolean LJI;
    public volatile boolean LJIIIZ;
    public final boolean LJII = true;
    public final String LJIIIIZZ = "https://security.snssdk.com/api/plugin/config/v3/";
    public final C1G73 LIZIZ = C1G73.LIZJ();

    public static C1G7A LIZ() {
        if (LJIIJJI == null) {
            synchronized (C1G7A.class) {
                if (LJIIJJI == null) {
                    LJIIJJI = new C1G7A();
                }
            }
        }
        return LJIIJJI;
    }

    public final void LJ() {
        if (!this.LJFF) {
            return;
        }
        this.LIZIZ.LIZIZ().execute(new Runnable() { // from class: X.1G7E
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1G7A c1g7a = this.a;
                if (c1g7a.LJFF) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("now = ");
                    sb.append(jCurrentTimeMillis);
                    sb.append(", last = ");
                    sb.append(c1g7a.LIZ);
                    sb.append(" inter = ");
                    sb.append(C1G7A.LJIIJ);
                    StringBuilderCache.release(sb);
                    Logger.LIZJ();
                    if (jCurrentTimeMillis - c1g7a.LIZ > C1G7A.LJIIJ) {
                        c1g7a.LIZ = jCurrentTimeMillis;
                        final C1G73 c1g73 = c1g7a.LIZIZ;
                        if (c1g73.f && c1g73.e) {
                            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                                c1g73.LIZIZ().execute(new Runnable() { // from class: X.1G7z
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        c1g73.LJII();
                                    }
                                });
                                return;
                            } else {
                                c1g73.LJII();
                                return;
                            }
                        }
                        return;
                    }
                    Logger.LIZJ();
                }
            }
        });
    }

    public C1G7A() {
        if (C2331271G7e.LIZLLL == null) {
            synchronized (C2331271G7e.class) {
                if (C2331271G7e.LIZLLL == null) {
                    C2331271G7e.LIZLLL = new C2331271G7e();
                }
            }
        }
        this.LIZJ = C2331271G7e.LIZLLL;
    }

    public final synchronized void LIZJ(final IReparoConfig iReparoConfig) {
        if (this.LJI) {
            return;
        }
        final C2331271G7e c2331271G7e = this.LIZJ;
        Application application = iReparoConfig.getApplication();
        c2331271G7e.getClass();
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.1G7d
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                C2331271G7e c2331271G7e2 = c2331271G7e;
                if (!c2331271G7e2.LIZJ) {
                    return;
                }
                int i = c2331271G7e2.LIZ - 1;
                c2331271G7e2.LIZ = i;
                if (i == 0) {
                    c2331271G7e2.getClass();
                    Iterator it = ((ArrayList) c2331271G7e.LIZIZ).iterator();
                    while (it.hasNext()) {
                        ((C1G85) it.next()).LIZJ();
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                C2331271G7e c2331271G7e2 = c2331271G7e;
                if (c2331271G7e2.LIZ == 0) {
                    c2331271G7e2.getClass();
                    C2331271G7e c2331271G7e3 = c2331271G7e;
                    if (!c2331271G7e3.LIZJ) {
                        Iterator it = ((ArrayList) c2331271G7e3.LIZIZ).iterator();
                        while (it.hasNext()) {
                            ((C1G85) it.next()).LIZIZ();
                        }
                        c2331271G7e.LIZJ = true;
                    }
                    Iterator it2 = ((ArrayList) c2331271G7e.LIZIZ).iterator();
                    while (it2.hasNext()) {
                        ((C1G85) it2.next()).LIZ();
                    }
                }
                c2331271G7e.LIZ++;
            }
        });
        C2331271G7e c2331271G7e2 = this.LIZJ;
        ((ArrayList) c2331271G7e2.LIZIZ).add(new C1G85() { // from class: X.1G7c
            @Override // X.C1G85
            public final void LIZIZ() {
            }

            @Override // X.C1G85
            public final void LIZJ() {
                this.LIZIZ.LJIIIZ = true;
            }

            @Override // X.C1G85
            public final void LIZ() {
                if (this.LIZIZ.LJIIIZ) {
                    if (!this.LIZIZ.LJFF) {
                        this.LIZIZ.LIZIZ(iReparoConfig);
                    }
                    this.LIZIZ.LJ();
                    this.LIZIZ.LJIIIZ = false;
                }
            }
        });
        this.LJI = true;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1G8D] */
    public final synchronized void LIZLLL(C0IH3 c0ih3) {
        if (c0ih3.getApplication() != null) {
            if (c0ih3.getUpdateVersionCode() != null) {
                Application application = c0ih3.getApplication();
                this.LJ = application;
                C1G7D.LIZ(application, c0ih3, this.LIZIZ.LIZIZ());
                C1G73 c1g73 = this.LIZIZ;
                Application application2 = this.LJ;
                boolean zIsMainProcess = c0ih3.isMainProcess();
                String updateVersionCode = c0ih3.getUpdateVersionCode();
                if (this.LIZLLL == null) {
                    this.LIZLLL = new Object() { // from class: X.1G8D
                    };
                }
                c1g73.LJ(application2, c0ih3, zIsMainProcess, updateVersionCode, this.LIZLLL);
            } else {
                throw new IllegalArgumentException("IFrankieConfig.getUpdateVersionCode() can not be null!");
            }
        } else {
            throw new IllegalArgumentException("IFrankieConfig.getApplication() can not be null!");
        }
    }

    public final synchronized void LIZIZ(IReparoConfig iReparoConfig) {
        if (iReparoConfig.autoFetchPatch()) {
            LIZJ(iReparoConfig);
        }
        if (!iReparoConfig.enable()) {
            return;
        }
        if (iReparoConfig.autoFailThenSyncMode()) {
            C2331281G7f.LJI = true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C0IH3 c0ih3 = new C0IH3(iReparoConfig);
        if (!c0ih3.isMainProcess() && !this.LJII) {
            return;
        }
        if (this.LJFF) {
            return;
        }
        try {
            LIZLLL(c0ih3);
            this.LJFF = true;
            Event eventLIZIZ = C1G7J.LIZIZ(true);
            eventLIZIZ.LIZLLL = jElapsedRealtime;
            eventLIZIZ.LJFF = true;
            eventLIZIZ.LJIIIZ();
            this.LIZIZ.LIZIZ().execute(new Runnable() { // from class: X.1G7P
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C21750519xc.LIZ(-1, false);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.reparo.secondary.AppMonitorService", "reportLocalPatchList", "java/lang/Throwable", ProfileManager.VERSION);
                        Logger.LIZIZ("AppMonitorService", "report local patch list failed. ", th);
                    }
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.reparo.Reparo", "in", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("Reparo", "init failed. ", th);
            PatchException patchException = new PatchException("init failed. ", th, 0);
            Event eventLIZIZ2 = C1G7J.LIZIZ(false);
            eventLIZIZ2.LIZLLL = jElapsedRealtime;
            eventLIZIZ2.LJ(patchException);
            eventLIZIZ2.LJIIIZ();
        }
    }
}
