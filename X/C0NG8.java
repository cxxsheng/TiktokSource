package X;

import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchGrowMarketingService;

/* renamed from: X.0NG8, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NG8 implements InterfaceC589320MxD {
    @Override // X.InterfaceC589320MxD
    public final int E() {
        return 4;
    }

    @Override // X.InterfaceC589320MxD
    public final int LLLLILI() {
        return 1;
    }

    @Override // X.InterfaceC589320MxD
    public final boolean isAsync() {
        return true;
    }

    @Override // X.InterfaceC589320MxD
    public final void run() {
        IECSearchGrowMarketingService.LIZ.getClass();
        IECSearchGrowMarketingService iECSearchGrowMarketingService = (IECSearchGrowMarketingService) ServiceManagerExt.getOrNull(IECSearchGrowMarketingService.class);
        if (iECSearchGrowMarketingService != null) {
            iECSearchGrowMarketingService.LIZ("shopping_mall");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(InterfaceC589320MxD interfaceC589320MxD) {
        return C589330MxE.LIZ(this, interfaceC589320MxD);
    }
}
