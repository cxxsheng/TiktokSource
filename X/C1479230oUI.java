package X;

import com.bytedance.ies.sdk.widgets.perf.WidgetCostModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oUI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1479230oUI {
    public final String LIZ;
    public final int LIZIZ;

    public C1479230oUI(String name, WidgetCostModule cost) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(cost, "cost");
        this.LIZ = name;
        long total = cost.getTotal();
        this.LIZIZ = (int) (cost.isAsync ? total - cost.getInflateDuration() : total);
    }
}
