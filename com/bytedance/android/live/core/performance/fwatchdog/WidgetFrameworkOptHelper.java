package com.bytedance.android.live.core.performance.fwatchdog;

import X.C02QC;
import X.C1H0Q;
import X.C1ID1;
import X.C1ID2;
import X.C1ID3;
import X.C1ID4;
import X.C1ID6;
import X.C1ID7;
import X.C2383711ICw;
import X.C2383731ICy;
import X.C2383741ICz;
import X.C442650HHg;
import X.C623502Oo;
import X.C631302Ro;
import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes49.dex */
public class WidgetFrameworkOptHelper {
    public static final C1ID1 LIZ = LiveInfraSettingKeys.LIVE_WIDGET_FRAMEWORK_OPT.getValue();
    public static int LIZIZ = -1;

    public static boolean LIZ() {
        C1ID1 c1id1 = LIZ;
        if (c1id1.LIZ && c1id1.LJIIL) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        C1ID1 c1id1 = LIZ;
        if (c1id1.LIZ && c1id1.LJIILIIL) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        C1ID1 c1id1 = LIZ;
        if (c1id1.LIZ && c1id1.LJIIJ) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        C1ID1 c1id1 = LIZ;
        if (c1id1.LIZ && c1id1.LJIILJJIL) {
            return true;
        }
        return false;
    }

    public static boolean LJ() {
        C1ID1 c1id1 = LIZ;
        if (c1id1.LIZ && c1id1.LJIIIZ) {
            return true;
        }
        return false;
    }

    public static int getStrategy() {
        C1ID1 c1id1 = LIZ;
        if (c1id1.LIZ) {
            return c1id1.LJIIZILJ;
        }
        return -1;
    }

    public static void stopFWatchDog() {
        C2383741ICz.LJ().LJIIIIZZ(LIZIZ);
    }

    public static void stopFrameBoost() {
        C1ID2 c1id2 = C1ID7.LIZ;
        c1id2.getClass();
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            if (c1id2.LIZ) {
                c1id2.LIZ = false;
                Field field = c1id2.LIZIZ;
                if (field != null && c1id2.LIZLLL != null) {
                    try {
                        C631302Ro.LIZLLL(Choreographer.getInstance(), C631302Ro.LIZJ(field), c1id2.LIZLLL);
                        c1id2.LJ = null;
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.fw.FrameBoost", "stopHook", "java/lang/Throwable", ProfileManager.VERSION);
                        HashMap map = new HashMap();
                        map.put("exception_reason", "3");
                        c1id2.LJFF.LIZIZ.LIZ(map);
                        return;
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalThreadStateException("FrameBoost must stop from mainThread!");
    }

    public static void startFrameBoost() {
        C1ID4 c1id4 = new C1ID4() { // from class: X.1GKJ
            @Override // X.C1ID4
            public final void w() {
                ALogger.w("FWatchDog", "FWatchDog is running!Config failed!");
            }

            @Override // X.C1ID4
            public final void e(String str) {
                ALogger.e("FWatchDog", str);
            }

            @Override // X.C1ID4
            public final void v(String str) {
                ALogger.v("FWatchDog", str);
            }

            @Override // X.C1ID4
            public final void LIZ(Map<String, String> map) {
                if (ServiceManager.getService(IHostLog.class) != null) {
                    ((IHostLog) ServiceManager.getService(IHostLog.class)).logV3("livesdk_fwatch_dog_exception", map);
                }
            }

            @Override // X.C1ID4
            public final void d(String str, String str2) {
                ALogger.d(str, str2);
            }
        };
        final C1ID2 c1id2 = C1ID7.LIZ;
        boolean z = LIZ.LJII;
        C1ID3 c1id3 = c1id2.LJFF;
        c1id3.LIZ = z;
        c1id3.LIZIZ = c1id4;
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            if (c1id2.LIZ) {
                c1id2.LJFF.LIZ("FrameBoost", "frame boost has started");
                return;
            }
            c1id2.LIZ = true;
            try {
                c1id2.LIZIZ = Reflect.on(Choreographer.getInstance()).exactField("mHandler", new Class[0]);
                c1id2.LIZLLL = (Handler) Reflect.on(Choreographer.getInstance()).get("mHandler", new Class[0]);
                Object obj = Reflect.on(Choreographer.getInstance()).get("mDisplayEventReceiver", new Class[0]);
                c1id2.LIZJ = obj;
                Field field = c1id2.LIZIZ;
                if (field != null && c1id2.LIZLLL != null && obj != null) {
                    long jLIZJ = C631302Ro.LIZJ(field);
                    TransmitHandler transmitHandler = new TransmitHandler() { // from class: X.1H0Q
                        @Override // android.os.Handler
                        public final void handleMessage(Message message) {
                            try {
                                StackCarrier.replay(message);
                                c1id2.LIZLLL.handleMessage(message);
                            } finally {
                                StackCarrier.restore();
                            }
                        }

                        @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
                        public final boolean sendMessageAtTime(Message message, long j) {
                            if (message.getCallback() == c1id2.LIZJ) {
                                return sendMessageAtFrontOfQueue(message);
                            }
                            return super.sendMessageAtTime(message, j);
                        }
                    };
                    QmiHandler.setName2(transmitHandler, "FrameBoost_startHook_proxyHandler");
                    c1id2.LJ = (C1H0Q) transmitHandler;
                    C631302Ro.LIZLLL(Choreographer.getInstance(), jLIZJ, c1id2.LJ);
                    return;
                }
                HashMap map = new HashMap();
                map.put("exception_reason", ProfileManager.VERSION);
                c1id2.LJFF.LIZIZ.LIZ(map);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fw.FrameBoost", "startHook", "java/lang/Throwable", ProfileManager.VERSION);
                HashMap map2 = new HashMap();
                map2.put("exception_reason", "2");
                c1id2.LJFF.LIZIZ.LIZ(map2);
                return;
            }
        }
        throw new IllegalThreadStateException("FrameBoost must start from mainThread!");
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [X.1F16, java.lang.Thread] */
    public static int LJFF() {
        Display defaultDisplay;
        float f;
        boolean zBooleanValue;
        C1ID1 c1id1 = LIZ;
        if (c1id1.LIZ && c1id1.LJIIJJI) {
            C1ID4 c1id4 = new C1ID4() { // from class: X.1GKK
                @Override // X.C1ID4
                public final void LIZ(Map<String, String> map) {
                }

                @Override // X.C1ID4
                public final void w() {
                    ALogger.w("FWatchDog", "FWatchDog is running!Config failed!");
                }

                @Override // X.C1ID4
                public final void e(String str) {
                    ALogger.e("FWatchDog", str);
                }

                @Override // X.C1ID4
                public final void v(String str) {
                    ALogger.v("FWatchDog", str);
                }

                @Override // X.C1ID4
                public final void d(String str, String str2) {
                    ALogger.d(str, str2);
                }
            };
            C2383741ICz c2383741ICzLJ = C2383741ICz.LJ();
            Application applicationLIZ = C442650HHg.LIZ();
            double d = c1id1.LIZLLL;
            float f2 = c1id1.LJ;
            long j = c1id1.LJFF;
            long j2 = c1id1.LJI;
            boolean z = c1id1.LJIJ;
            boolean z2 = c1id1.LJII;
            boolean z3 = c1id1.LJIJI;
            if (c2383741ICzLJ.LJ) {
                C1ID3 c1id3 = c2383741ICzLJ.LJJI;
                if (c1id3.LIZJ()) {
                    c1id3.LIZIZ.w();
                }
            } else {
                if (d > 0.0d) {
                    c2383741ICzLJ.LJIILL = d;
                }
                if (f2 > 0.0f) {
                    c2383741ICzLJ.LJIILLIIL = f2;
                }
                if (j >= 0) {
                    c2383741ICzLJ.LJIIL = j;
                }
                if (j2 > 0) {
                    c2383741ICzLJ.LJIIZILJ = j2 * 1000000;
                }
                if (applicationLIZ == null) {
                    C1ID6.LIZJ = 60;
                } else {
                    WindowManager windowManager = (WindowManager) applicationLIZ.getSystemService("window");
                    if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                        C1ID6.LIZJ = defaultDisplay.getRefreshRate();
                    } else {
                        C1ID6.LIZJ = 60;
                    }
                    if (C1ID6.LIZJ <= 0.0f) {
                        C1ID6.LIZJ = 60;
                    }
                }
                C1ID6.LIZLLL = 1000 / C1ID6.LIZJ;
                C1ID6.LJ = true;
                if (C1ID6.LIZ < 0) {
                    C1ID6.LIZ = (long) Math.ceil(r3 * 1000000.0f);
                }
                c2383741ICzLJ.LJJIIJ = C1ID6.LIZ;
                if (C1ID6.LIZIZ < 0) {
                    if (C1ID6.LJ) {
                        f = C1ID6.LIZLLL;
                    } else {
                        f = 16.666668f;
                    }
                    C1ID6.LIZIZ = (long) Math.ceil(f);
                }
                c2383741ICzLJ.LJJIIJZLJL = C1ID6.LIZIZ;
                C1ID3 c1id32 = c2383741ICzLJ.LJJI;
                c1id32.LIZIZ = c1id4;
                c1id32.LIZ = z2;
                c2383741ICzLJ.LJIJI = z;
                c2383741ICzLJ.LJIJ = z3;
            }
            C2383741ICz c2383741ICzLJ2 = C2383741ICz.LJ();
            c2383741ICzLJ2.getClass();
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                try {
                    zBooleanValue = ((Boolean) new C623502Oo(Choreographer.getInstance()).LIZLLL("USE_VSYNC", new Class[0]).LIZ).booleanValue();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.fw.fwa", "usevsy", "java/lang/Exception", ProfileManager.VERSION);
                    try {
                        C02QC c02qc = c2383741ICzLJ2.LIZ;
                        if (c02qc.LJI == null) {
                            c02qc.LJI = c02qc.LIZIZ(Choreographer.class, Boolean.class, "USE_VSYNC");
                        }
                        Field field = c02qc.LJI;
                        if (field != null) {
                            zBooleanValue = field.getBoolean(Choreographer.getInstance());
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.fw.fwa", "usevsy", "java/lang/Exception", ProfileManager.VERSION);
                        c2383741ICzLJ2.LJJI.LIZIZ("read vsync field error!");
                    }
                }
                if (zBooleanValue) {
                    if (c2383741ICzLJ2.LJ) {
                        c2383741ICzLJ2.LJJI.LIZIZ("FWatchDog has started!");
                        return -3;
                    }
                    c2383741ICzLJ2.LJ = true;
                    int iAddAndGet = C2383741ICz.LJJIJLIJ.addAndGet(1);
                    if (!c2383741ICzLJ2.LJJIIZ) {
                        c2383741ICzLJ2.LIZLLL = iAddAndGet;
                    }
                    c2383741ICzLJ2.LJJI.LIZ("FWatchDog", "startWatchDog");
                    c2383741ICzLJ2.LJIIJJI = (long) (c2383741ICzLJ2.LJJIIJ * c2383741ICzLJ2.LJIILL);
                    c2383741ICzLJ2.LJIIJ = c2383741ICzLJ2.LJIIJJI + c2383741ICzLJ2.LJIILJJIL;
                    Choreographer.getInstance().removeFrameCallback(c2383741ICzLJ2.LJJIIZI);
                    Choreographer.getInstance().postFrameCallback(c2383741ICzLJ2.LJJIIZI);
                    if (c2383741ICzLJ2.LJIJ) {
                        if (c2383741ICzLJ2.LJI != null) {
                            c2383741ICzLJ2.LJIIIZ();
                        }
                        ?? r1 = new TransmitHandlerThread() { // from class: X.1F16
                            public CallbackRunnable _d_p;
                        };
                        c2383741ICzLJ2.LJI = r1;
                        ThreadMethodProxy.setPriority(r1, 5);
                        ThreadMethodProxy.start(c2383741ICzLJ2.LJI);
                        c2383741ICzLJ2.LJII = true;
                        TransmitHandler transmitHandler = new TransmitHandler(c2383741ICzLJ2.LJI.getLooper());
                        QmiHandler.setName2(transmitHandler, "FWatchDog_start_mWorkHandler");
                        c2383741ICzLJ2.LJIIIIZZ = transmitHandler;
                        QmiHandler.removeCallbacks2(c2383741ICzLJ2.LJIIIIZZ, c2383741ICzLJ2.LJJIJIL);
                        TransmitHandler transmitHandler2 = c2383741ICzLJ2.LJIIIIZZ;
                        C2383731ICy c2383731ICy = c2383741ICzLJ2.LJJIJIL;
                        transmitHandler2.postDelayed(c2383731ICy, c2383731ICy.a);
                    } else {
                        if (c2383741ICzLJ2.LJFF != null) {
                            c2383741ICzLJ2.LJIIJ();
                        } else {
                            c2383741ICzLJ2.LJFF = new C2383711ICw(c2383741ICzLJ2, c2383741ICzLJ2.LJIILL, c2383741ICzLJ2.LJIILLIIL);
                        }
                        ThreadMethodProxy.start(c2383741ICzLJ2.LJFF);
                    }
                    if (iAddAndGet > 0) {
                        LIZIZ = iAddAndGet;
                        return iAddAndGet;
                    }
                    return iAddAndGet;
                }
                c2383741ICzLJ2.LJJI.LIZIZ("not use vsync!");
                return -2;
            }
            throw new IllegalThreadStateException("FWatchDog must start from mainThread!");
        }
        return -1;
    }

    public static void LJI(int i) {
        C2383741ICz.LJ().LJIIIIZZ(i);
    }

    public static void LJII(float f) {
        C2383741ICz c2383741ICzLJ = C2383741ICz.LJ();
        if (f > 0.0f) {
            c2383741ICzLJ.LJIILLIIL = f;
            if (c2383741ICzLJ.LJIJ) {
                C2383731ICy c2383731ICy = c2383741ICzLJ.LJJIJIL;
                if (c2383731ICy != null) {
                    c2383731ICy.a = Math.max((long) (c2383731ICy.c.LJJIIJZLJL * c2383731ICy.b * f), 1L);
                    C1ID3 c1id3 = c2383731ICy.c.LJJI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateCheckInterval:");
                    sb.append(c2383731ICy.a);
                    sb.append("  mDropFrameCheckTime:");
                    sb.append(f);
                    c1id3.LIZ("FWatchDog", StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            C2383711ICw c2383711ICw = c2383741ICzLJ.LJFF;
            if (c2383711ICw == null) {
                return;
            }
            double d = f;
            c2383711ICw.v = d;
            c2383711ICw.w = Math.max((long) (c2383711ICw.y.LJJIIJZLJL * c2383711ICw.u * d), 1L);
            C1ID3 c1id32 = c2383711ICw.y.LJJI;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateCheckInterval:");
            sb2.append(c2383711ICw.w);
            sb2.append("  dropFrameCheckTime:");
            sb2.append(f);
            c1id32.LIZ("FWatchDog", StringBuilderCache.release(sb2));
            return;
        }
        c2383741ICzLJ.getClass();
    }
}
