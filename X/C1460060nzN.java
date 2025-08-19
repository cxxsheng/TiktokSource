package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livehostapi.business.depend.livead.IMiddlewareLiveMiniAppService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nzN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1460060nzN {
    public final InterfaceC267380ATd LIZ;

    public final boolean LIZ() {
        return ((C300370BjE) this.LIZ).LIZJ();
    }

    public final boolean LIZIZ() {
        IMiddlewareLiveMiniAppService iMiddlewareLiveMiniAppService;
        if (!C639230OvW.LIZ.getValue().LIZIZ() || (iMiddlewareLiveMiniAppService = (IMiddlewareLiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class)) == null || !iMiddlewareLiveMiniAppService.getMiniAppActivityState()) {
            return false;
        }
        return true;
    }

    public C1460060nzN(InterfaceC267380ATd service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZ = service;
    }
}
