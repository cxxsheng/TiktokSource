package X;

import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.latch.internal.perf.LatchPerfMetricCollector;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pzn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537200pzn {
    public final InterfaceC1527580pkH LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final InterfaceC1537310pzy LIZLLL;
    public final LatchPerfMetricCollector LJ;
    public final C1537380q05 LJFF;
    public final C1537400q07 LJI;
    public final Function1<C1537480q0F, Unit> LJII;
    public final Function0<String> LJIIIIZZ;
    public final long LJIIIZ;

    public final void LIZIZ() {
        LatchPerfMetricCollector.LIZ(this.LJ, LatchPerfMetricCollector.PerfPoints.FILES_LOADED, null, null, 0L, 14);
        LJII(103);
        LJI(new C1537080pzb("filesLoaded", 0, 6));
    }

    public final void LIZJ() {
        LatchPerfMetricCollector.LIZ(this.LJ, LatchPerfMetricCollector.PerfPoints.EVALUATE_PREFETCH_START, null, null, 0L, 14);
        LJII(2);
        LJI(new C1537080pzb("initJsFinished", 0, 6));
    }

    public final void LJIIIIZZ() {
        LatchPerfMetricCollector.LIZ(this.LJ, LatchPerfMetricCollector.PerfPoints.EVALUATE_PREFETCH_END, null, null, 0L, 14);
        LJII(3);
        LJI(new C1537080pzb("prefetchJsReturned", 0, 6));
    }

    public final void LJI(C1537080pzb logModel) {
        Intrinsics.checkNotNullParameter(logModel, "logModel");
        C1537400q07 c1537400q07 = this.LJI;
        if (c1537400q07 != null) {
            c1537400q07.LIZJ(this.LIZ, logModel);
        }
    }

    public final void LJII(int i) {
        this.LIZLLL.LIZ(i, SystemClock.elapsedRealtime() - this.LJIIIZ, this.LIZIZ);
    }

    public final void LIZ(JSONObject endAttachJson) {
        Intrinsics.checkNotNullParameter(endAttachJson, "endAttachJson");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("endAttach: ");
        sb.append(endAttachJson);
        LJI(new C1537080pzb(StringBuilderCache.release(sb), 0, 6));
        LatchPerfMetricCollector.LIZ(this.LJ, LatchPerfMetricCollector.PerfPoints.ATTACH_CALLBACK_START, null, null, 0L, 14);
    }

    public final void LJIIIZ(String callbackId) {
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendJsEvent; callbackId: ");
        sb.append(callbackId);
        LJI(new C1537080pzb(StringBuilderCache.release(sb), 0, 6));
        LatchPerfMetricCollector.LIZ(this.LJ, LatchPerfMetricCollector.PerfPoints.SEND_JS_EVENT, callbackId, null, 0L, 12);
    }

    public final void LJIIJ(JSONObject attachJson) {
        Intrinsics.checkNotNullParameter(attachJson, "attachJson");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startAttach: ");
        sb.append(attachJson);
        LJI(new C1537080pzb(StringBuilderCache.release(sb), 0, 6));
        LatchPerfMetricCollector.LIZ(this.LJ, LatchPerfMetricCollector.PerfPoints.ATTACH_START, null, null, 0L, 14);
    }

    public final void LJ(final String callbackId, String methodName) {
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jsbEnd; methodName: ");
        sb.append(methodName);
        sb.append(", callbackId: ");
        sb.append(callbackId);
        LJI(new C1537080pzb(StringBuilderCache.release(sb), 0, 6));
        LatchPerfMetricCollector.LIZ(this.LJ, LatchPerfMetricCollector.PerfPoints.JSB_END, callbackId, methodName, 0L, 8);
        final C1537380q05 c1537380q05 = this.LJFF;
        c1537380q05.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C607202Ih.LIZ.post(new Runnable() { // from class: X.0pzu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1537380q05.LIZ(callbackId).LIZJ = jCurrentTimeMillis;
                }
            });
        } else {
            c1537380q05.LIZ(callbackId).LIZJ = jCurrentTimeMillis;
        }
    }

    public final void LJFF(final String callbackId, final String methodName) {
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jsbStart; methodName: ");
        sb.append(methodName);
        sb.append(", callbackId: ");
        sb.append(callbackId);
        LJI(new C1537080pzb(StringBuilderCache.release(sb), 0, 6));
        LatchPerfMetricCollector.LIZ(this.LJ, LatchPerfMetricCollector.PerfPoints.JSB_INIT, callbackId, methodName, 0L, 8);
        final C1537380q05 c1537380q05 = this.LJFF;
        c1537380q05.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C607202Ih.LIZ.post(new Runnable() { // from class: X.0pzs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1537290pzw c1537290pzwLIZ = c1537380q05.LIZ(callbackId);
                    String str = methodName;
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    c1537290pzwLIZ.LIZ = str;
                    c1537290pzwLIZ.LIZIZ = jCurrentTimeMillis;
                }
            });
            return;
        }
        C1537290pzw c1537290pzwLIZ = c1537380q05.LIZ(callbackId);
        c1537290pzwLIZ.LIZ = methodName;
        c1537290pzwLIZ.LIZIZ = jCurrentTimeMillis;
    }

    public final void LIZLLL(final int i, final String message, Map<String, ? extends Object> extra) {
        String str;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZLLL.LIZIZ(i, this.LIZIZ, message, extra);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Error occurred: ");
        sb.append(message);
        sb.append(", occasion: ");
        sb.append(i);
        sb.append(", pageUrl: ");
        sb.append(this.LIZIZ);
        sb.append(", extra: ");
        sb.append(extra);
        LJI(new C1537080pzb(StringBuilderCache.release(sb), 3, 4));
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C607202Ih.LIZ.post(new Runnable() { // from class: X.0pzq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str2;
                    C1537200pzn c1537200pzn = this.a;
                    C1537400q07 c1537400q07 = c1537200pzn.LJI;
                    if (c1537400q07 != null) {
                        InterfaceC1527580pkH interfaceC1527580pkH = c1537200pzn.LIZ;
                        int i2 = i;
                        if (i2 != 1) {
                            if (i2 != 2) {
                                str2 = "unknown";
                            } else {
                                str2 = "prefetch.js";
                            }
                        } else {
                            str2 = "latch.init.js";
                        }
                        c1537400q07.LIZ(interfaceC1527580pkH, new C1537280pzv(str2, message));
                    }
                }
            });
            return;
        }
        C1537400q07 c1537400q07 = this.LJI;
        if (c1537400q07 == null) {
            return;
        }
        InterfaceC1527580pkH interfaceC1527580pkH = this.LIZ;
        if (i != 1) {
            if (i != 2) {
                str = "unknown";
            } else {
                str = "prefetch.js";
            }
        } else {
            str = "latch.init.js";
        }
        c1537400q07.LIZ(interfaceC1527580pkH, new C1537280pzv(str, message));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1537200pzn(InterfaceC1527580pkH process, String pageUrl, String engineType, InterfaceC1537310pzy monitor, LatchPerfMetricCollector perfMetric, C1537380q05 jsbPromiseMetric, C1537400q07 c1537400q07, Function1<? super C1537480q0F, Unit> latchResultAction, Function0<String> customMessage) {
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        Intrinsics.checkNotNullParameter(perfMetric, "perfMetric");
        Intrinsics.checkNotNullParameter(jsbPromiseMetric, "jsbPromiseMetric");
        Intrinsics.checkNotNullParameter(latchResultAction, "latchResultAction");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        this.LIZ = process;
        this.LIZIZ = pageUrl;
        this.LIZJ = engineType;
        this.LIZLLL = monitor;
        this.LJ = perfMetric;
        this.LJFF = jsbPromiseMetric;
        this.LJI = c1537400q07;
        this.LJII = latchResultAction;
        this.LJIIIIZZ = customMessage;
        this.LJIIIZ = SystemClock.elapsedRealtime();
    }
}
