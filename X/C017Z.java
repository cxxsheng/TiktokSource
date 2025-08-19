package X;

import com.bytedance.android.ec.core.sku.SkuPerformanceOpt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.017Z, reason: invalid class name */
/* loaded from: classes.dex */
public final class C017Z {
    public static final /* synthetic */ int LIZ = 0;

    static {
        Map mapLIZIZ = SkuPerformanceOpt.LIZIZ();
        if (mapLIZIZ != null) {
            Intrinsics.areEqual(mapLIZIZ.get("ec_sku_slice_enable_layout_dirty_opt"), (Object) 1);
        }
        Map mapLIZIZ2 = SkuPerformanceOpt.LIZIZ();
        if (mapLIZIZ2 != null) {
            Intrinsics.areEqual(mapLIZIZ2.get("ec_sku_slice_enable_layout_param_opt"), (Object) 1);
        }
        Map mapLIZIZ3 = SkuPerformanceOpt.LIZIZ();
        if (mapLIZIZ3 != null) {
            Intrinsics.areEqual(mapLIZIZ3.get("ec_sku_slice_enable_style_merge_opt"), (Object) 1);
        }
    }
}
