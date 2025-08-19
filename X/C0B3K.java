package X;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostFeed;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B3K, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B3K implements C07VH, InterfaceC1417430msc {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1417430msc
    public final Map<String, Object> getFeedTab(long j) {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IHostFeed.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        Map<String, Object> feedTab = ((IHostFeed) iServiceLJIIJ).getFeedTab(j);
        Intrinsics.checkNotNullExpressionValue(feedTab, "getFeedTab(...)");
        return feedTab;
    }
}
