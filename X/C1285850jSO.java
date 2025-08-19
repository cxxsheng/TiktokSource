package X;

import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Printer;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.LooperPrinterUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.experiment.HFreqPrinterOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jSO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1285850jSO {
    public static volatile boolean LIZ;
    public static C1285930jSW LIZIZ;
    public static C1285990jSc LIZJ;
    public static AbstractC1285950jSY LJ;
    public static AbstractC1285950jSY LJFF;
    public static volatile InterfaceC1284520jQF LJI;
    public static boolean LJIIJ;
    public static boolean LJIIJJI;
    public static Printer LJIIL;
    public static final CopyOnWriteArrayList<AbstractC1285950jSY> LIZLLL = new CopyOnWriteArrayList<>();
    public static volatile boolean LJII = false;
    public static long LJIIIIZZ = 0;
    public static int LJIIIZ = 0;

    public static boolean LJFF() {
        if (C1276860jDt.LIZIZ && C1285860jSP.LIZIZ() && !C1285860jSP.LIZIZ) {
            return true;
        }
        return false;
    }

    public static void LIZJ() throws NoSuchFieldException, SecurityException {
        if (LIZ && !LJIIJ) {
            MainThreadMonitor mainThreadMonitor = MainThreadMonitor.LJJII;
            if (!mainThreadMonitor.LJIJ) {
                return;
            }
            int iLJFF = mainThreadMonitor.LJFF();
            if (LIZLLL.isEmpty() && iLJFF == 0 && LJFF == null) {
                LIZ();
            }
        }
    }

    public static void LJII() {
        CopyOnWriteArrayList<AbstractC1285950jSY> copyOnWriteArrayList = LIZLLL;
        if (copyOnWriteArrayList.size() == 0) {
            return;
        }
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[copyOnWriteArrayList.size() + 1];
        int i = 0;
        while (true) {
            CopyOnWriteArrayList<AbstractC1285950jSY> copyOnWriteArrayList2 = LIZLLL;
            if (i < copyOnWriteArrayList2.size()) {
                stackTraceElementArr[i] = new StackTraceElement(copyOnWriteArrayList2.get(i).getClass().getName(), "registerListener", "activity", 0);
                i++;
            } else {
                EnsureManager.ensureNotReachHere(new MainThreadMonitor.LooperThrowable("Looper Opt", stackTraceElementArr), "Looper Opt");
                return;
            }
        }
    }

    public static void LJIIIIZZ() {
        if (LIZ && LJIIJ) {
            LJIIIZ(false);
            if (LJFF()) {
                ApmContext.isDebugMode();
                C1285990jSc c1285990jSc = LIZJ;
                C1285900jST c1285900jST = C1285860jSP.LJII;
                if (c1285900jST != null) {
                    c1285900jST.addMessageObserver(c1285990jSc);
                }
            } else {
                LooperPrinterUtils.init();
                LooperPrinterUtils.addMessageLogging(LIZIZ);
            }
            LJIIJ = false;
        }
    }

    public static void LIZ() throws NoSuchFieldException, SecurityException {
        if (LIZ && !LJIIJ && LJFF == null) {
            if (!C1285970jSa.LIZJ("block_monitor") && Build.VERSION.SDK_INT >= 24) {
                LIZIZ();
                if (LJFF()) {
                    ApmContext.isDebugMode();
                    C1285860jSP.LJ(LIZJ);
                } else {
                    LooperPrinterUtils.removeMessageLogging(LIZIZ);
                }
                LJIIJ = true;
                return;
            }
            return;
        }
        if (LJIIJ && !LJIIJJI) {
            LIZIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0jSW] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0jSc] */
    public static void LJ() {
        if (!MainThreadMonitor.LJJII.LJJIFFI) {
            C1276860jDt.LIZIZ = HFreqPrinterOptAB.LIZIZ();
        }
        if (!C1276860jDt.LIZ && !LIZ) {
            LIZ = true;
            LIZIZ = new Printer() { // from class: X.0jSW
                @Override // android.util.Printer
                public final void println(String str) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    if (str.charAt(0) == '>') {
                        if (C1276860jDt.LIZIZ) {
                            C1285900jST c1285900jST = C1285860jSP.LJII;
                            if (c1285900jST != null) {
                                c1285900jST.messageDispatchStarting(str);
                                return;
                            }
                            return;
                        }
                        C1285850jSO.LIZLLL(true, str, null);
                        return;
                    }
                    if (str.charAt(0) != '<') {
                        return;
                    }
                    if (C1276860jDt.LIZIZ) {
                        C1285900jST c1285900jST2 = C1285860jSP.LJII;
                        if (c1285900jST2 == null) {
                            return;
                        }
                        c1285900jST2.messageDispatched(str, null);
                        return;
                    }
                    C1285850jSO.LIZLLL(false, str, null);
                }
            };
            LIZJ = new InterfaceC1286250jT2() { // from class: X.0jSc
                @Override // X.InterfaceC1286250jT2
                public final void LIZIZ(String str) {
                    C1285850jSO.LIZLLL(true, str, null);
                }

                @Override // X.InterfaceC1286250jT2
                public final void LIZ(String str, Message message) {
                    C1285850jSO.LIZLLL(false, str, message);
                }
            };
            if (C1276860jDt.LIZIZ && C1285860jSP.LIZIZ()) {
                ApmContext.isDebugMode();
                if (C1285860jSP.LIZIZ) {
                    LooperPrinterUtils.init();
                    LooperPrinterUtils.addMessageLogging(LIZIZ);
                }
                C1285990jSc c1285990jSc = LIZJ;
                C1285900jST c1285900jST = C1285860jSP.LJII;
                if (c1285900jST != null) {
                    c1285900jST.addMessageObserver(c1285990jSc);
                    return;
                }
                return;
            }
            LooperPrinterUtils.init();
            LooperPrinterUtils.addMessageLogging(LIZIZ);
        }
    }

    public static void LIZIZ() throws NoSuchFieldException, SecurityException {
        Printer printer;
        if (LIZ && !LJIIJJI && C1276860jDt.LIZJ) {
            if (LJFF()) {
                List<InterfaceC1286250jT2> listLIZ = C1285860jSP.LIZ();
                if (listLIZ != null && listLIZ.size() == 1 && listLIZ.get(0) == LIZJ) {
                    if (C1285860jSP.LIZ && C1285860jSP.LJII != null) {
                        try {
                            Method methodLIZJ = C1285860jSP.LIZJ(Looper.class, "setObserver", GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Looper$Observer"));
                            Object obj = C1285860jSP.LIZJ;
                            if (obj == null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLIZJ, null, new Object[]{null});
                            } else {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLIZJ, null, new Object[]{obj});
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.apm.blo.LooperObserverMonitor", "removeMessageObserverWrapper", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                    LJIIJJI = true;
                }
            } else {
                List<Printer> printers = LooperPrinterUtils.getPrinters();
                if (printers != null && printers.size() == 1 && printers.get(0) == LIZIZ) {
                    try {
                        Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Looper").getDeclaredField("mLogging");
                        declaredField.setAccessible(true);
                        printer = (Printer) declaredField.get(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.mon.collector.loo3", "gcupri6", "java/lang/Exception", ProfileManager.VERSION);
                        printer = null;
                    }
                    LJIIL = printer;
                    if (printer != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().setMessageLogging(null);
                        LJIIJJI = true;
                    }
                }
            }
            ApmContext.isDebugMode();
        }
    }

    public static void LJI(AbstractC1285950jSY abstractC1285950jSY) {
        CopyOnWriteArrayList<AbstractC1285950jSY> copyOnWriteArrayList = LIZLLL;
        synchronized (copyOnWriteArrayList) {
            if (abstractC1285950jSY != null) {
                if (!copyOnWriteArrayList.contains(abstractC1285950jSY)) {
                    copyOnWriteArrayList.add(abstractC1285950jSY);
                    if (MainThreadMonitor.LJJII.LJIJ) {
                        LJIIIIZZ();
                    }
                }
            }
        }
    }

    public static void LJIIJ(C1286110jSo c1286110jSo) {
        if (c1286110jSo == null) {
            return;
        }
        CopyOnWriteArrayList<AbstractC1285950jSY> copyOnWriteArrayList = LIZLLL;
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.remove(c1286110jSo);
            MainThreadMonitor mainThreadMonitor = MainThreadMonitor.LJJII;
            if (mainThreadMonitor.LJIJ && copyOnWriteArrayList.isEmpty() && mainThreadMonitor.LJFF() == 0 && LJFF == null) {
                LIZ();
            }
        }
    }

    public static void LJIIIZ(boolean z) {
        if (LIZ && LJIIJJI && C1276860jDt.LIZJ) {
            if (LJFF() && z) {
                return;
            }
            if (LJFF()) {
                if (C1285860jSP.LIZ && C1285860jSP.LJII != null) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C1285860jSP.LIZJ(Looper.class, "setObserver", GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Looper$Observer")), null, new Object[]{C1285860jSP.LJII});
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.apm.blo.LooperObserverMonitor", "addMessageObserverWrapper", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            } else if (LJIIL != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().setMessageLogging(LJIIL);
            }
            ApmContext.isDebugMode();
            LJIIJJI = false;
        }
    }

    public static void LIZLLL(boolean z, String str, Message message) {
        long jNanoTime = System.nanoTime();
        AbstractC1285950jSY.LIZIZ = jNanoTime / 1000000;
        AbstractC1285950jSY.LIZJ = SystemClock.currentThreadTimeMillis();
        if (z) {
            AbstractC1285950jSY abstractC1285950jSY = LJFF;
            if (abstractC1285950jSY != null && abstractC1285950jSY.LIZJ()) {
                LJFF.LIZIZ(str);
            }
            AbstractC1285950jSY abstractC1285950jSY2 = LJ;
            if (abstractC1285950jSY2 != null && abstractC1285950jSY2.LIZJ()) {
                LJ.LIZIZ(str);
            }
        }
        CopyOnWriteArrayList<AbstractC1285950jSY> copyOnWriteArrayList = LIZLLL;
        for (int i = 0; i < copyOnWriteArrayList.size(); i++) {
            AbstractC1285950jSY abstractC1285950jSY3 = copyOnWriteArrayList.get(i);
            if (abstractC1285950jSY3 != null && abstractC1285950jSY3.LIZJ()) {
                if (z) {
                    if (!abstractC1285950jSY3.LIZ) {
                        abstractC1285950jSY3.LIZIZ(str);
                    }
                } else if (abstractC1285950jSY3.LIZ) {
                    abstractC1285950jSY3.LIZ(message);
                }
            } else if (!z && abstractC1285950jSY3.LIZ) {
                abstractC1285950jSY3.LIZ(null);
            }
        }
        if (!z) {
            AbstractC1285950jSY abstractC1285950jSY4 = LJ;
            if (abstractC1285950jSY4 != null && abstractC1285950jSY4.LIZJ()) {
                LJ.LIZ(null);
            }
            AbstractC1285950jSY abstractC1285950jSY5 = LJFF;
            if (abstractC1285950jSY5 != null && abstractC1285950jSY5.LIZJ()) {
                LJFF.LIZ(message);
            }
        }
        if (LJII) {
            LJIIIIZZ += System.nanoTime() - jNanoTime;
            int i2 = LJIIIZ;
            LJIIIZ = i2 + 1;
            if (i2 >= 1000) {
                if (LJI != null) {
                    InterfaceC1284520jQF interfaceC1284520jQF = LJI;
                    final long j = LJIIIIZZ;
                    final C1284490jQC c1284490jQC = (C1284490jQC) interfaceC1284520jQF;
                    c1284490jQC.getClass();
                    AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jQ8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("looper_monitor", j);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("is_main_process", c1284490jQC.LIZ.q);
                                ApmAgent.monitorEvent("apm_cost", jSONObject2, jSONObject, null);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.apm.con1.SlardarConfigFetcher$3$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                            }
                        }
                    });
                }
                LJIIIZ = 0;
                LJIIIIZZ = 0L;
                LJII = false;
            }
        }
    }
}
