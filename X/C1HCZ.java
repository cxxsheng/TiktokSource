package X;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Printer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.monitor.looper.SearchLooperMsgRecordExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1HCZ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HCZ {
    public static Looper LIZ;
    public static volatile boolean LIZJ;
    public static volatile boolean LIZLLL;
    public static Printer LJFF;
    public static long LJI;
    public static final Object LIZIZ = new Object();
    public static String LJ = "";
    public static final C2358011HCa LJII = new Printer() { // from class: X.1HCa
        @Override // android.util.Printer
        public final void println(String str) {
            Printer printer;
            TransmitHandler transmitHandler;
            TransmitHandler transmitHandler2;
            Looper looper;
            if (!TextUtils.isEmpty(str) && C1HCZ.LIZJ && !C1HCZ.LIZLLL) {
                Intrinsics.checkNotNull(str);
                if (StringsKt__StringsJVMKt.startsWith$default(str, ">>>>> Dispatching", false, 2, null)) {
                    C2358061HCf c2358061HCfLIZ = C2358071HCg.LIZ();
                    long j = C1HCZ.LJI;
                    String traceId = C1HCZ.LJ;
                    c2358061HCfLIZ.getClass();
                    Intrinsics.checkNotNullParameter(traceId, "traceId");
                    if (!c2358061HCfLIZ.LIZLLL) {
                        c2358061HCfLIZ.LIZLLL = true;
                        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("SearchLooperReporter");
                        c2358061HCfLIZ.LIZ = pthreadHandlerThreadV2;
                        ThreadMethodProxy.start(pthreadHandlerThreadV2);
                        PthreadHandlerThreadV2 pthreadHandlerThreadV22 = c2358061HCfLIZ.LIZ;
                        if (pthreadHandlerThreadV22 != null && (looper = pthreadHandlerThreadV22.getLooper()) != null) {
                            TransmitHandler transmitHandler3 = new TransmitHandler(looper);
                            QmiHandler.setName2(transmitHandler3, "SearchLooperReporter_start");
                            transmitHandler2 = transmitHandler3;
                        } else {
                            transmitHandler2 = null;
                        }
                        c2358061HCfLIZ.LIZIZ = transmitHandler2;
                    }
                    c2358061HCfLIZ.LJFF.a = j;
                    C2358051HCe c2358051HCe = new C2358051HCe(j);
                    c2358051HCe.LIZJ = System.currentTimeMillis();
                    c2358051HCe.LJIIIZ = str;
                    c2358051HCe.LJIIJ = traceId;
                    ((ConcurrentHashMap) c2358061HCfLIZ.LJI).put(Long.valueOf(j), c2358051HCe);
                    TransmitHandler transmitHandler4 = c2358061HCfLIZ.LIZIZ;
                    if (transmitHandler4 != null) {
                        transmitHandler4.postDelayed(c2358061HCfLIZ.LJFF, c2358061HCfLIZ.LIZJ);
                    }
                }
                if (StringsKt__StringsJVMKt.startsWith$default(str, "<<<<< Finished", false, 2, null)) {
                    final C2358061HCf c2358061HCfLIZ2 = C2358071HCg.LIZ();
                    long j2 = C1HCZ.LJI;
                    final C2358051HCe c2358051HCe2 = (C2358051HCe) ((ConcurrentHashMap) c2358061HCfLIZ2.LJI).get(Long.valueOf(j2));
                    if (c2358051HCe2 != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        c2358051HCe2.LJ = jCurrentTimeMillis;
                        if (jCurrentTimeMillis - c2358051HCe2.LIZJ >= ((Number) SearchLooperMsgRecordExperiment.LIZLLL.getValue()).longValue() && (transmitHandler = c2358061HCfLIZ2.LIZIZ) != null) {
                            transmitHandler.post(new Runnable() { // from class: X.1HCd
                                public CallbackRunnable _d_p;

                                /* JADX WARN: Removed duplicated region for block: B:101:0x01e0  */
                                /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
                                /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
                                /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
                                /* JADX WARN: Removed duplicated region for block: B:31:0x009c  */
                                /* JADX WARN: Removed duplicated region for block: B:36:0x00b3  */
                                /* JADX WARN: Removed duplicated region for block: B:41:0x00ca  */
                                /* JADX WARN: Removed duplicated region for block: B:46:0x00e1  */
                                /* JADX WARN: Removed duplicated region for block: B:51:0x00f8  */
                                /* JADX WARN: Removed duplicated region for block: B:56:0x010f  */
                                /* JADX WARN: Removed duplicated region for block: B:61:0x0126  */
                                /* JADX WARN: Removed duplicated region for block: B:66:0x013d  */
                                /* JADX WARN: Removed duplicated region for block: B:71:0x0156  */
                                /* JADX WARN: Removed duplicated region for block: B:76:0x016d  */
                                /* JADX WARN: Removed duplicated region for block: B:81:0x0184  */
                                /* JADX WARN: Removed duplicated region for block: B:86:0x019b  */
                                /* JADX WARN: Removed duplicated region for block: B:91:0x01b2  */
                                /* JADX WARN: Removed duplicated region for block: B:96:0x01c9  */
                                @Override // java.lang.Runnable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void run() {
                                    /*
                                        Method dump skipped, instructions count: 515
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2358041HCd.run():void");
                                }
                            });
                        }
                    }
                    TransmitHandler transmitHandler5 = c2358061HCfLIZ2.LIZIZ;
                    if (transmitHandler5 != null) {
                        QmiHandler.removeCallbacks2(transmitHandler5, c2358061HCfLIZ2.LJFF);
                    }
                    ((ConcurrentHashMap) c2358061HCfLIZ2.LJI).remove(Long.valueOf(j2));
                    C1HCZ.LJI++;
                }
                Printer printer2 = C1HCZ.LJFF;
                if (printer2 != null && !Intrinsics.areEqual(printer2, this) && (printer = C1HCZ.LJFF) != null) {
                    printer.println(str);
                }
            }
        }
    };

    public static Printer LIZ() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Looper").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(LIZ);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.util.Printer");
            return (Printer) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mon.loo5.sea433", "gcupri6", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LIZIZ() {
        Looper looper;
        if (((Boolean) SearchLooperMsgRecordExperiment.LIZJ.getValue()).booleanValue() && LIZJ && !LIZLLL) {
            LIZLLL = true;
            LIZJ = false;
            if (LIZ() == LJII && (looper = LIZ) != null) {
                looper.setMessageLogging(LJFF);
            }
            C2358061HCf c2358061HCfLIZ = C2358071HCg.LIZ();
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = c2358061HCfLIZ.LIZ;
            if (pthreadHandlerThreadV2 != null) {
                pthreadHandlerThreadV2.quitSafely();
            }
            c2358061HCfLIZ.LIZ = null;
            c2358061HCfLIZ.LIZLLL = false;
            C2358061HCf.LJII = null;
        }
    }
}
