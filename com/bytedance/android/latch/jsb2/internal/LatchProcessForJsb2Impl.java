package com.bytedance.android.latch.jsb2.internal;

import X.AbstractC1517550pU6;
import X.C1429150nBW;
import X.C1516690pSi;
import X.C1516860pSz;
import X.C1517570pU8;
import X.C1517590pUA;
import X.C1521500paT;
import X.C1537080pzb;
import X.C1537200pzn;
import X.InterfaceC1521610pae;
import X.InterfaceC1536800pz9;
import android.content.Context;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.android.latch.LatchProcessOptions;
import com.bytedance.android.latch.internal.BaseLatchProcess;
import com.bytedance.android.latch.internal.perf.LatchPerfMetricCollector;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import com.bytedance.vmsdk.worker.JsWorker;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LatchProcessForJsb2Impl extends BaseLatchProcess implements InterfaceC1536800pz9 {
    public C1517570pU8 r;
    public InterfaceC1521610pae s;

    @Override // com.bytedance.android.latch.internal.BaseLatchProcess, X.AbstractC1537010pzU
    public final void LIZLLL() {
        super.LIZLLL();
        InterfaceC1521610pae interfaceC1521610pae = this.s;
        if (interfaceC1521610pae == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsBridgeHolder");
            interfaceC1521610pae = null;
        }
        interfaceC1521610pae.release();
    }

    @Override // com.bytedance.android.latch.internal.BaseLatchProcess
    public final void LJFF(JsWorker jsWorker) {
        Intrinsics.checkNotNullParameter(jsWorker, "<this>");
        C1517570pU8 c1517570pU8 = this.r;
        if (c1517570pU8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bridgeImpl");
            c1517570pU8 = null;
        }
        c1517570pU8.getClass();
        c1517570pU8.LJIJI = jsWorker;
    }

    @Override // X.InterfaceC1536800pz9
    public final void Wf(JsBridge2 jsBridge2) {
        Intrinsics.checkNotNullParameter(jsBridge2, "jsBridge2");
        jsBridge2.LJ("latchAttachComponent", new BaseStatefulMethod.Provider() { // from class: com.bytedance.android.latch.jsb2.internal.LatchProcessForJsb2Impl$attachToHybridComponent$1

            /* renamed from: com.bytedance.android.latch.jsb2.internal.LatchProcessForJsb2Impl$attachToHybridComponent$1$1, reason: invalid class name */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
                public AnonymousClass1(Object obj) {
                    super(0, obj, LatchProcessForJsb2Impl.class, "onJsbCall", "onJsbCall()V", 0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ((BaseLatchProcess) this.receiver).o.set(true);
                }
            }

            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1516690pSi(this.a.l, new AnonymousClass1(this.a));
            }
        });
        LJ(new ALambdaS914S0100000_30(jsBridge2, 6));
    }

    @Override // com.bytedance.android.latch.internal.BaseLatchProcess
    public final void LJI(JSModuleManager jSModuleManager) {
        Intrinsics.checkNotNullParameter(jSModuleManager, "<this>");
        Context context = this.j;
        LatchOptions latchOptions = this.b;
        String str = this.c;
        AbstractC1517550pU6 abstractC1517550pU6 = this.d;
        Intrinsics.checkNotNull(abstractC1517550pU6, "null cannot be cast to non-null type com.bytedance.android.latch.jsb2.internal.MethodListenerStoreForJsb2Impl");
        this.r = new C1517570pU8(context, latchOptions, str, (C1517590pUA) abstractC1517550pU6);
        LatchOptions latchOptions2 = this.b;
        Intrinsics.checkNotNull(latchOptions2, "null cannot be cast to non-null type com.bytedance.android.latch.jsb2.LatchOptionsForJsb2");
        C1521500paT c1521500paT = (C1521500paT) latchOptions2;
        Context context2 = this.j;
        C1517570pU8 c1517570pU8 = this.r;
        C1517570pU8 c1517570pU82 = null;
        if (c1517570pU8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bridgeImpl");
            c1517570pU8 = null;
        }
        this.s = c1521500paT.LJFF.invoke(context2, c1517570pU8, this.e);
        C1537200pzn c1537200pzn = this.g;
        c1537200pzn.LJII(101);
        c1537200pzn.LJI(new C1537080pzb("jsBridgeCreated", 0, 6));
        C1517570pU8 c1517570pU83 = this.r;
        if (c1517570pU83 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bridgeImpl");
        } else {
            c1517570pU82 = c1517570pU83;
        }
        jSModuleManager.registerModule("bridge", WorkerBridgeModuleForJsb2Impl.class, new C1516860pSz(c1517570pU82, this.l));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LatchProcessForJsb2Impl(Context context, C1521500paT options, String pageUrl, C1429150nBW dataHolder, LatchPerfMetricCollector perfMetric, LatchProcessOptions processOptions) {
        super(context, options, pageUrl, dataHolder, perfMetric, processOptions, new C1517590pUA());
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(perfMetric, "perfMetric");
        Intrinsics.checkNotNullParameter(processOptions, "processOptions");
    }
}
