package X;

import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.window.shop.product.utils.WindowBstReport;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nn8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC608550Nn8 implements IBstReporter {
    public final Map<String, Object> LIZ;

    public abstract void LIZ(String str, Map<String, ? extends Object> map);

    public AbstractC608550Nn8(Map<String, ? extends Object> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = extra;
    }

    @Override // com.bytedance.android.bst.api.IBstReporter
    public final void report(String eventName, Map<Object, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        LIZ(eventName, MapsKt__MapsKt.plus(MapsKt__MapsKt.plus(this.LIZ, WindowBstReport.LIZ(params)), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("use_bst_v2", Boolean.TRUE))));
    }
}
