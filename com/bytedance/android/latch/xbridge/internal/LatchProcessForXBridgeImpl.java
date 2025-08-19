package com.bytedance.android.latch.xbridge.internal;

import X.AbstractC1517550pU6;
import X.C1516940pT7;
import X.C1517560pU7;
import X.C1521510paU;
import X.InterfaceC1512310pLe;
import X.InterfaceC1527620pkL;
import X.InterfaceC618002Ml;
import android.content.Context;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.android.latch.LatchProcessOptions;
import com.bytedance.android.latch.internal.BaseLatchProcess;
import com.bytedance.android.latch.internal.perf.LatchPerfMetricCollector;
import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import com.lynx.tasm.LynxView;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LatchProcessForXBridgeImpl extends BaseLatchProcess implements InterfaceC1527620pkL {
    public InterfaceC1512310pLe r;

    @Override // com.bytedance.android.latch.internal.BaseLatchProcess, X.AbstractC1537010pzU
    public final void LIZLLL() {
        super.LIZLLL();
        InterfaceC1512310pLe interfaceC1512310pLe = this.r;
        if (interfaceC1512310pLe == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsBridgeCallHandler");
            interfaceC1512310pLe = null;
        }
        interfaceC1512310pLe.release();
    }

    @Override // X.InterfaceC1527620pkL
    public final void VC0(LynxView lynxView) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        LJ(new ALambdaS915S0100000_31(lynxView, 41));
    }

    @Override // com.bytedance.android.latch.internal.BaseLatchProcess
    public final void LJI(JSModuleManager jSModuleManager) {
        Intrinsics.checkNotNullParameter(jSModuleManager, "<this>");
        Context context = this.j;
        LatchOptions latchOptions = this.b;
        Intrinsics.checkNotNull(latchOptions, "null cannot be cast to non-null type com.bytedance.android.latch.xbridge.LatchOptionsForXBridge");
        InterfaceC1512310pLe interfaceC1512310pLeInvoke = ((C1521510paU) latchOptions).LJFF.invoke(context, this.c, this.e);
        this.r = interfaceC1512310pLeInvoke;
        if (interfaceC1512310pLeInvoke == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsBridgeCallHandler");
            interfaceC1512310pLeInvoke = null;
        }
        AbstractC1517550pU6 abstractC1517550pU6 = this.d;
        Intrinsics.checkNotNull(abstractC1517550pU6, "null cannot be cast to non-null type com.bytedance.android.latch.xbridge.internal.MethodListenerStoreForXBridgeImpl");
        jSModuleManager.registerModule("bridge", WorkerBridgeModuleForXBridgeImpl.class, new C1516940pT7(interfaceC1512310pLeInvoke, (C1517560pU7) abstractC1517550pU6));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LatchProcessForXBridgeImpl(Context context, C1521510paU options, String pageUrl, InterfaceC618002Ml dataHolder, LatchPerfMetricCollector perfMetric, LatchProcessOptions processOptions) {
        super(context, options, pageUrl, dataHolder, perfMetric, processOptions, new C1517560pU7());
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(perfMetric, "perfMetric");
        Intrinsics.checkNotNullParameter(processOptions, "processOptions");
    }
}
