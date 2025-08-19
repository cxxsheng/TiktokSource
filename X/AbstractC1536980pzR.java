package X;

import com.bytedance.android.latch.LatchProcessOptions;
import com.bytedance.android.latch.internal.AbsLatchProcess;
import com.bytedance.android.latch.internal.perf.LatchPerfMetricCollector;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pzR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1536980pzR extends AbsLatchProcess {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1536980pzR(C1536900pzJ options, LatchProcessOptions processOptions) {
        super(options, "", "vmsdk", new LatchPerfMetricCollector(), new AbstractC1517550pU6() { // from class: X.0pUB
        }, processOptions);
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(processOptions, "processOptions");
    }
}
