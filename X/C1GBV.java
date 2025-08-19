package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.api.resource.LoadFrom;
import com.bytedance.pia.core.worker.binding.WarmupModule;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import com.bytedance.vmsdk.worker.JsWorker;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1GBV, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GBV {
    public static volatile C1GBV LJIIJ;
    public final Uri LIZ;
    public final JsWorker LIZIZ;
    public final JSModuleManager LIZJ;
    public volatile boolean LIZLLL;
    public volatile Runnable LJ;
    public volatile Throwable LJFF;
    public final long LJI = System.currentTimeMillis();
    public long LJII;
    public final long LJIIIIZZ;
    public long LJIIIZ;

    public final boolean LIZ() {
        boolean z;
        synchronized (this) {
            z = this.LIZLLL;
        }
        return z;
    }

    public static synchronized void LIZIZ(Uri uri) {
        if (LJIIJ != null && LJIIJ.LIZ.equals(uri)) {
            LJIIJ.LIZIZ.terminate();
            LJIIJ = null;
        }
    }

    public static synchronized void LIZJ(C2332201GAt c2332201GAt) {
        C2332391GBm c2332391GBmLIZ = c2332201GAt.LIZ();
        if (c2332391GBmLIZ != null && c2332391GBmLIZ.LIZLLL.LJIIIZ()) {
            Uri uri = Uri.parse(c2332391GBmLIZ.LIZLLL.LIZLLL());
            if (LJIIJ != null && LJIIJ.LIZ.equals(uri)) {
                return;
            }
            if (LJIIJ != null) {
                LJIIJ.LIZIZ.terminate();
            }
            try {
                LJIIJ = new C1GBV(c2332391GBmLIZ.LJIIJ, uri);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pi.co.wo.war1", "war4", "java/lang/Throwable", ProfileManager.VERSION);
                C1GBK.LIZJ("[Worker] try warmup failed!", th);
            }
        }
    }

    public C1GBV(C1G1A c1g1a, Uri uri) {
        this.LIZ = uri;
        JsWorker.EngineType engineType = JsWorker.EngineType.QUICKJS;
        AtomicBoolean atomicBoolean = C1GBS.LIZ;
        JSModuleManager jSModuleManager = new JSModuleManager(C1GBB.LIZ);
        this.LIZJ = jSModuleManager;
        jSModuleManager.registerModule("WarmupModule", WarmupModule.class, this);
        this.LIZIZ = new JsWorker(jSModuleManager, engineType, null, false, "PIA");
        this.LJIIIIZZ = System.currentTimeMillis();
        LoadFrom loadFrom = LoadFrom.Auto;
        c1g1a.LIZIZ(new InterfaceC1508420pFN() { // from class: X.1GBW
            @Override // X.InterfaceC1508420pFN
            public final void accept(Object obj) {
                C1GBV c1gbv = this.LIZ;
                C0WAR c0war = (C0WAR) obj;
                c1gbv.getClass();
                c1gbv.LJIIIZ = System.currentTimeMillis();
                try {
                    c1gbv.LIZIZ.evaluateJavaScript(C0WAT.LIZ(c0war), c1gbv.LIZ.toString());
                    c1gbv.LIZIZ.evaluateJavaScript("NativeModules.get(\"WarmupModule\").finishWarmup();");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pi.co.wo.war1", "losu", "java/lang/Throwable", ProfileManager.VERSION);
                    c1gbv.LJIIIZ = System.currentTimeMillis();
                    c1gbv.LJFF = th;
                    c1gbv.LIZIZ.terminate();
                    synchronized (c1gbv) {
                        c1gbv.LJII = System.currentTimeMillis();
                        c1gbv.LIZLLL = true;
                        if (c1gbv.LJ != null) {
                            c1gbv.LJ.run();
                        }
                    }
                }
            }
        }, new InterfaceC1508420pFN() { // from class: X.1GBX
            @Override // X.InterfaceC1508420pFN
            public final void accept(Object obj) {
                C1GBV c1gbv = this.LIZ;
                c1gbv.getClass();
                c1gbv.LJIIIZ = System.currentTimeMillis();
                c1gbv.LJFF = (Throwable) obj;
                c1gbv.LIZIZ.terminate();
                synchronized (c1gbv) {
                    c1gbv.LJII = System.currentTimeMillis();
                    c1gbv.LIZLLL = true;
                    if (c1gbv.LJ != null) {
                        c1gbv.LJ.run();
                    }
                }
            }
        }, new C1GBH(uri), loadFrom);
    }
}
