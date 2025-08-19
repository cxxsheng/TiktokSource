package X;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mgU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1409910mgU extends AbstractC1409900mgT<C1409920mgV, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1409920mgV params = (C1409920mgV) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IHostBusiness.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        IHostBusiness iHostBusiness = (IHostBusiness) iServiceLJIIJ;
        Integer numLIZIZ = params.LIZIZ();
        if (numLIZIZ != null) {
            if (numLIZIZ.intValue() == 1) {
                iHostBusiness.requestPinWidget(context.getContext(), params.LIZ());
            } else {
                if (numLIZIZ.intValue() != 2) {
                    return;
                }
                iHostBusiness.updateAppWidget(context.getContext(), params.LIZ());
            }
        }
    }
}
