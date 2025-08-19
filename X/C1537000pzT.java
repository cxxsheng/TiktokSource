package X;

import android.content.Context;
import com.bytedance.android.latch.LatchProcessOptions;
import com.bytedance.android.latch.internal.perf.LatchPerfMetricCollector;
import com.bytedance.android.latch.xbridge.internal.LatchProcessForXBridgeImpl;
import com.bytedance.android.latch.xbridge.internal.NativePrefetchProcessForXBridge;
import com.bytedance.vmsdk.worker.JsWorker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0pzT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537000pzT implements InterfaceC1536750pz4 {
    public static final C1536850pzE LJ = new Object() { // from class: X.0pzE
    };
    public final C1521510paU LIZLLL;

    @Override // X.InterfaceC1536750pz4
    public final C1536970pzQ LIZ(LatchProcessOptions processOptions) {
        Intrinsics.checkNotNullParameter(processOptions, "processOptions");
        return new C1536970pzQ(this.LIZLLL, processOptions);
    }

    public C1537000pzT(C1521510paU options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.LIZLLL = options;
        LatchPerfMetricCollector.LIZ(new LatchPerfMetricCollector(), LatchPerfMetricCollector.PerfPoints.LATCH_START, null, null, 0L, 14);
    }

    @Override // X.InterfaceC1536750pz4
    public final InterfaceC1527620pkL LIZJ(Context context, String pageUrl, InterfaceC618002Ml dataHolder, LatchProcessOptions processOptions) throws JSONException {
        int i;
        String str;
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
                    C1521510paU c1521510paU = this.LIZLLL;
                    latchPerfMetricCollector.LJ();
                    NativePrefetchProcessForXBridge nativePrefetchProcessForXBridge = new NativePrefetchProcessForXBridge(c02ltLIZ, context, c1521510paU, pageUrl, dataHolder, latchPerfMetricCollector, processOptions);
                    nativePrefetchProcessForXBridge.LJII();
                    return nativePrefetchProcessForXBridge;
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
        if (JsWorker.initialize()) {
            LatchProcessForXBridgeImpl latchProcessForXBridgeImpl = new LatchProcessForXBridgeImpl(context, this.LIZLLL, pageUrl, dataHolder, latchPerfMetricCollector, processOptions);
            if (processOptions.LJ == prefetchPartial2) {
                latchProcessForXBridgeImpl.f.put("prefetchStatusCode", Integer.valueOf(i));
                latchProcessForXBridgeImpl.f.put("prefetchErrMsg", str);
            }
            return latchProcessForXBridgeImpl;
        }
        return LIZ(processOptions);
    }
}
