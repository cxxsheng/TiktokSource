package com.bytedance.android.latch.internal;

import X.AbstractC1517550pU6;
import X.AbstractC1537010pzU;
import X.C1536940pzN;
import X.C1537040pzX;
import X.C1537200pzn;
import X.C1537380q05;
import X.C1537400q07;
import X.C1537480q0F;
import X.InterfaceC1527470pk6;
import X.InterfaceC1527580pkH;
import X.InterfaceC1536930pzM;
import X.InterfaceC1537310pzy;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.android.latch.LatchProcessOptions;
import com.bytedance.android.latch.internal.perf.LatchPerfMetricCollector;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class AbsLatchProcess extends AbstractC1537010pzU implements InterfaceC1527580pkH {
    public static final AtomicInteger i = new AtomicInteger(0);
    public final LatchOptions b;
    public final String c;
    public final AbstractC1517550pU6 d;
    public final LatchProcessOptions e;
    public final Map<String, Object> f;
    public final C1537200pzn g;
    public final Lazy<C1537040pzX> h;

    @Override // X.InterfaceC1527580pkH
    public List<InterfaceC1527470pk6> LLJJIII() {
        return CollectionsKt__CollectionsJVMKt.listOf(this.h.getValue());
    }

    public AbsLatchProcess(LatchOptions options, String pageUrl, String engineType, LatchPerfMetricCollector perfMetric, AbstractC1517550pU6 methodListenerStore, LatchProcessOptions processOptions) {
        C1537400q07 c1537400q07LIZ;
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        Intrinsics.checkNotNullParameter(perfMetric, "perfMetric");
        Intrinsics.checkNotNullParameter(methodListenerStore, "methodListenerStore");
        Intrinsics.checkNotNullParameter(processOptions, "processOptions");
        this.b = options;
        this.c = pageUrl;
        this.d = methodListenerStore;
        this.e = processOptions;
        i.incrementAndGet();
        this.f = new LinkedHashMap();
        InterfaceC1537310pzy interfaceC1537310pzy = options.LIZIZ;
        C1537380q05 c1537380q05 = new C1537380q05();
        InterfaceC1536930pzM.LIZ.getClass();
        InterfaceC1536930pzM interfaceC1536930pzM = C1536940pzN.LIZIZ;
        C1537200pzn c1537200pzn = new C1537200pzn(this, pageUrl, engineType, interfaceC1537310pzy, perfMetric, c1537380q05, (interfaceC1536930pzM == null || (c1537400q07LIZ = interfaceC1536930pzM.LIZ()) == null) ? processOptions.LIZLLL : c1537400q07LIZ, new Function1<C1537480q0F, Unit>() { // from class: com.bytedance.android.latch.internal.AbsLatchProcess$monitorWrapper$1
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1537480q0F c1537480q0F) {
                C1537480q0F $receiver = c1537480q0F;
                Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
                for (Map.Entry entry : ((LinkedHashMap) this.this$0.f).entrySet()) {
                    $receiver.LJI.put(entry.getKey(), entry.getValue());
                }
                return Unit.INSTANCE;
            }
        }, new ALambdaS862S0100000_31(this, 62));
        methodListenerStore.LIZ = c1537200pzn;
        this.g = c1537200pzn;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 61));
    }
}
