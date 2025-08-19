package X;

import com.bytedance.android.ec.model.sku.SkuParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0De5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348140De5 {
    public int LIZ;

    public C348140De5(SkuParams skuParams) {
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
    }

    public final void LIZ(boolean z) {
        this.LIZ++;
        if (z) {
            C338520D8t.LIZ.getClass();
            C338520D8t.LJFF(null, "ec_perf_duration_sku_panel", "request_end");
            C338520D8t.LJFF(null, "ec_perf_duration_sku_panel", "render_start");
        }
    }
}
