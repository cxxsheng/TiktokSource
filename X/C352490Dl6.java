package X;

import com.bytedance.android.shopping.skubuy.constant.ErrorMonitorType;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dl6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352490Dl6 {
    public static final void LIZ(C0CXD c0cxd, ErrorMonitorType type, String desc) {
        Intrinsics.checkNotNullParameter(c0cxd, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(desc, "desc");
        c0cxd.LIZ("buynow_error_monitor", MapsKt__MapsKt.mapOf(TuplesKt.to("type", type.getValue()), TuplesKt.to("desc", desc)));
    }
}
