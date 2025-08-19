package X;

import androidx.activity.result.ActivityResultCaller;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dwj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359700Dwj {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(OrderListFragment fragment) {
        InterfaceC359690Dwi interfaceC359690Dwi;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Object context = fragment.getContext();
        if (!(context instanceof InterfaceC359690Dwi) || (interfaceC359690Dwi = (InterfaceC359690Dwi) context) == null) {
            ActivityResultCaller parentFragment = fragment.getParentFragment();
            if (!(parentFragment instanceof InterfaceC359690Dwi) || (interfaceC359690Dwi = (InterfaceC359690Dwi) parentFragment) == null) {
                OrderCommonErrorMonitorKt.LIZ(fragment.zV().c, "MINOR_BUSINESS_ERROR", "context and parentFragment is not IOrderListPageContainer", MapsKt__MapsKt.emptyMap());
                return;
            }
        }
        interfaceC359690Dwi.close();
    }
}
