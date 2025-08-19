package X;

import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17wq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21236117wq extends BaseStatefulMethod<C21236217wr, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C21236217wr c21236217wr, CallContext context) {
        C21236217wr params = c21236217wr;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZIZ = params.LIZIZ();
        int iLIZ = params.LIZ();
        if ("set".equals(strLIZIZ)) {
            ((IGiftService) ServiceManager.LJIIJ(IGiftService.class)).updateGiftTrayPosition(new C1647850ssG(C1621630sBy.LIZJ(iLIZ), true));
        } else {
            if (!"reset".equals(strLIZIZ)) {
                return;
            }
            ((IGiftService) ServiceManager.LJIIJ(IGiftService.class)).updateGiftTrayPosition(new C1647850ssG(C1621630sBy.LIZJ(iLIZ), false));
        }
    }
}
