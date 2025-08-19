package X;

import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.absettings.SearchVHPreloadOptExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.LinkedList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hWI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211390hWI {
    public static final TransmitHandler LIZ;
    public static final LinkedList<C1211410hWK> LIZIZ;
    public static boolean LIZJ;
    public static InterfaceC1211420hWL LIZLLL;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchVHPreloadTaskManager_<clinit>_mainHandler");
        LIZ = transmitHandler;
        LIZIZ = new LinkedList<>();
    }

    @JvmStatic
    public static final void LIZIZ() {
        if (LIZJ) {
            CachalotALog.LJII("SearchVHPreloadTaskMgr", "start, but task is running now!!!", null);
            return;
        }
        CachalotALog.LJ("SearchVHPreloadTaskMgr", "post runTask");
        LIZJ = true;
        LIZ.post(new Runnable() { // from class: X.0hWJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strValueOf;
                TransmitHandler transmitHandler = C1211390hWI.LIZ;
                long jUptimeMillis = SystemClock.uptimeMillis();
                InterfaceC1211420hWL interfaceC1211420hWL = C1211390hWI.LIZLLL;
                if (interfaceC1211420hWL != null) {
                    interfaceC1211420hWL.LIZIZ();
                }
                try {
                    CachalotALog.LJ("SearchVHPreloadTaskMgr", "start runTask");
                    for (C1211410hWK c1211410hWKPoll = C1211390hWI.LIZIZ.poll(); c1211410hWKPoll != null; c1211410hWKPoll = C1211390hWI.LIZIZ.poll()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("runTask type: ");
                        Runnable runnable = c1211410hWKPoll.LIZ;
                        boolean z = runnable instanceof C0ZEQ;
                        String strValueOf2 = GeckoXAdapter.INVALID_BUCKET_ID;
                        if (!z) {
                            if (runnable instanceof C0Z7L) {
                                strValueOf = ((C0Z7L) runnable).c;
                            } else {
                                strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
                            }
                        } else {
                            strValueOf = String.valueOf(((C0ZEQ) runnable).c);
                        }
                        sb.append(strValueOf);
                        sb.append(", start preload");
                        CachalotALog.LJ("SearchVHPreloadTaskMgr", StringBuilderCache.release(sb));
                        long jUptimeMillis2 = SystemClock.uptimeMillis();
                        c1211410hWKPoll.LIZ.run();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("runTask type: ");
                        Runnable runnable2 = c1211410hWKPoll.LIZ;
                        if (runnable2 instanceof C0ZEQ) {
                            strValueOf2 = String.valueOf(((C0ZEQ) runnable2).c);
                        } else if (runnable2 instanceof C0Z7L) {
                            strValueOf2 = ((C0Z7L) runnable2).c;
                        }
                        sb2.append(strValueOf2);
                        sb2.append(", after preload, cost: ");
                        sb2.append(SystemClock.uptimeMillis() - jUptimeMillis2);
                        CachalotALog.LJ("SearchVHPreloadTaskMgr", StringBuilderCache.release(sb2));
                        InterfaceC1211430hWM interfaceC1211430hWM = c1211410hWKPoll.LIZIZ;
                        if (interfaceC1211430hWM != null) {
                            interfaceC1211430hWM.onComplete();
                        }
                        if (!C1211390hWI.LIZJ) {
                            CachalotALog.LJII("SearchVHPreloadTaskMgr", "post runTask, but task is stop now!!!", null);
                            C1211390hWI.LIZIZ.clear();
                            return;
                        }
                    }
                    C1211390hWI.LIZJ = false;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.pe.sea108", "ruta", "java/lang/Exception", ProfileManager.VERSION);
                    C1211390hWI.LIZJ = false;
                    CachalotALog.LIZJ("SearchVHPreloadTaskMgr", "runTask error", e);
                }
                C1211390hWI.LIZIZ.clear();
                InterfaceC1211420hWL interfaceC1211420hWL2 = C1211390hWI.LIZLLL;
                if (interfaceC1211420hWL2 != null) {
                    interfaceC1211420hWL2.LIZ(SystemClock.uptimeMillis() - jUptimeMillis);
                }
                C1211390hWI.LIZLLL = null;
            }
        });
    }

    @JvmStatic
    public static final void LIZJ(String str) {
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop task, reason: ");
            sb.append(str);
            CachalotALog.LJ("SearchVHPreloadTaskMgr", StringBuilderCache.release(sb));
        } else {
            CachalotALog.LIZJ("SearchVHPreloadTaskMgr", "stop task, unknown reason", new Throwable());
        }
        LIZJ = false;
        TransmitHandler transmitHandler = LIZ;
        QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        if (((Boolean) SearchVHPreloadOptExperiment.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(Looper.myLooper(), transmitHandler.getLooper())) {
            LIZIZ.clear();
        }
    }

    @JvmStatic
    public static final void LIZ(Runnable task, InterfaceC1211430hWM interfaceC1211430hWM) {
        Intrinsics.checkNotNullParameter(task, "task");
        try {
            LIZIZ.offer(new C1211410hWK(task, interfaceC1211430hWM));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.pe.sea108", "ata", "java/lang/Exception", ProfileManager.VERSION);
            CachalotALog.LIZJ("SearchVHPreloadTaskMgr", "addTask error", e);
        }
    }
}
