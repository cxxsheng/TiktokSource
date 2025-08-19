package X;

import android.content.Context;
import com.bytedance.android.latch.LatchProcessOptions;
import com.bytedance.android.latch.internal.perf.LatchPerfMetricCollector;
import com.bytedance.android.latch.jsb2.internal.LatchProcessForJsb2Impl;
import com.bytedance.android.latch.jsb2.internal.NativePrefetchProcessForJsb2;
import com.bytedance.vmsdk.VmSdk;
import com.bytedance.vmsdk.worker.JsWorker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0pzS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1536990pzS implements InterfaceC1536740pz3 {
    public static final C1536840pzD LJ = new Object() { // from class: X.0pzD
    };
    public final C1521500paT LIZLLL;

    public C1536990pzS(C1521500paT c1521500paT) {
        this.LIZLLL = c1521500paT;
    }

    @Override // X.InterfaceC1536740pz3
    public final C1536960pzP LIZ(LatchProcessOptions processOptions) {
        Intrinsics.checkNotNullParameter(processOptions, "processOptions");
        return new C1536960pzP(this.LIZLLL, processOptions);
    }

    @Override // X.InterfaceC1536740pz3
    public final InterfaceC1536800pz9 LIZIZ(Context context, String pageUrl, C1429150nBW dataHolder, LatchProcessOptions processOptions) throws JSONException {
        int i;
        String str;
        boolean zInitialize;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(processOptions, "processOptions");
        LatchPerfMetricCollector latchPerfMetricCollector = new LatchPerfMetricCollector();
        LatchPerfMetricCollector.LIZ(latchPerfMetricCollector, LatchPerfMetricCollector.PerfPoints.LATCH_START, null, null, 0L, 14);
        LatchPerfMetricCollector.LIZ(latchPerfMetricCollector, LatchPerfMetricCollector.PerfPoints.HANDLE_SCHEME_INIT, null, null, processOptions.LIZIZ, 6);
        latchPerfMetricCollector.LIZLLL(processOptions.LIZJ);
        LatchProcessOptions.PrefetchPartial prefetchPartial = processOptions.LJ;
        LatchProcessOptions.PrefetchPartial prefetchPartial2 = LatchProcessOptions.PrefetchPartial.NATIVE;
        if (prefetchPartial == prefetchPartial2) {
            C02LW c02lwLJJZZI = this.LIZLLL.LJ.LJJZZI(pageUrl);
            if (c02lwLJJZZI != null) {
                C02LT c02ltLIZ = c02lwLJJZZI.LIZ(pageUrl, dataHolder);
                if (c02ltLIZ != null) {
                    C1521500paT c1521500paT = this.LIZLLL;
                    latchPerfMetricCollector.LJ();
                    NativePrefetchProcessForJsb2 nativePrefetchProcessForJsb2 = new NativePrefetchProcessForJsb2(c02ltLIZ, context, c1521500paT, pageUrl, dataHolder, latchPerfMetricCollector, processOptions);
                    nativePrefetchProcessForJsb2.LJII();
                    return nativePrefetchProcessForJsb2;
                }
                i = -2007;
                str = "prefetch: rule not matched.";
            } else {
                this.LIZLLL.LJ.LJJZ(pageUrl);
                i = -2002;
                str = "prefetch: latch.json not prepared.";
            }
        } else {
            i = 0;
            str = "";
        }
        if (this.LIZLLL.LIZLLL) {
            zInitialize = JsWorker.initializeWithPlugin2(VmSdk.getVmSdkPluginName());
        } else {
            zInitialize = JsWorker.initialize();
        }
        if (!zInitialize) {
            processOptions.LIZ = "error occurred when init latch";
            return LIZ(processOptions);
        }
        LatchProcessForJsb2Impl latchProcessForJsb2Impl = new LatchProcessForJsb2Impl(context, this.LIZLLL, pageUrl, dataHolder, latchPerfMetricCollector, processOptions);
        if (processOptions.LJ == prefetchPartial2) {
            latchProcessForJsb2Impl.f.put("prefetchStatusCode", Integer.valueOf(i));
            latchProcessForJsb2Impl.f.put("prefetchErrMsg", str);
        }
        return latchProcessForJsb2Impl;
    }
}
