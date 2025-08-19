package com.bytedance.android.latch.xbridge.internal;

import X.AbstractC1517550pU6;
import X.C1512300pLd;
import X.C1517560pU7;
import X.C1521510paU;
import X.InterfaceC1512310pLe;
import X.InterfaceC1527620pkL;
import X.InterfaceC1537020pzV;
import X.InterfaceC617402Mf;
import X.InterfaceC618002Ml;
import android.content.Context;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.android.latch.LatchProcessOptions;
import com.bytedance.android.latch.internal.perf.LatchPerfMetricCollector;
import com.bytedance.android.latch.prefetch.internal.NativePrefetchProcess;
import com.lynx.tasm.LynxView;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class NativePrefetchProcessForXBridge extends NativePrefetchProcess implements InterfaceC1527620pkL {
    @Override // com.bytedance.android.latch.prefetch.internal.NativePrefetchProcess
    public final InterfaceC617402Mf LJFF() {
        Context context = this.k;
        LatchOptions latchOptions = this.b;
        Intrinsics.checkNotNull(latchOptions, "null cannot be cast to non-null type com.bytedance.android.latch.xbridge.LatchOptionsForXBridge");
        InterfaceC1512310pLe interfaceC1512310pLeInvoke = ((C1521510paU) latchOptions).LJFF.invoke(context, this.c, this.e);
        AbstractC1517550pU6 abstractC1517550pU6 = this.d;
        Intrinsics.checkNotNull(abstractC1517550pU6, "null cannot be cast to non-null type com.bytedance.android.latch.xbridge.internal.MethodListenerStoreForXBridgeImpl");
        return new C1512300pLd(interfaceC1512310pLeInvoke, (C1517560pU7) abstractC1517550pU6);
    }

    @Override // X.InterfaceC1527620pkL
    public final void VC0(LynxView lynxView) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        LJ(new ALambdaS915S0100000_31(lynxView, 42));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativePrefetchProcessForXBridge(InterfaceC1537020pzV process, Context context, C1521510paU options, String pageUrl, InterfaceC618002Ml dataHolder, LatchPerfMetricCollector perfMetric, LatchProcessOptions processOptions) {
        super(process, context, options, pageUrl, dataHolder, perfMetric, processOptions, new C1517560pU7());
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(perfMetric, "perfMetric");
        Intrinsics.checkNotNullParameter(processOptions, "processOptions");
    }
}
