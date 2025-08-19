package X;

import com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService;
import com.bytedance.android.live.openplatform.api.IOpenPlatformService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mkU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1412390mkU extends AbstractC1410030mgg<C1412400mkV, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        boolean zBooleanValue;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        C1412400mkV params = (C1412400mkV) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null) {
            zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
        } else {
            zBooleanValue = true;
        }
        String str = "";
        if (zBooleanValue) {
            IOpenPlatformService iOpenPlatformService = (IOpenPlatformService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class);
            String strLIZIZ = params.LIZIZ();
            if (strLIZIZ != null) {
                str = strLIZIZ;
            }
            iOpenPlatformService.openLiveMicroApp(str, params.LIZ());
        } else {
            IOpenPlatformService iOpenPlatformService2 = (IOpenPlatformService) ServiceManager.LJIIJ(IOpenPlatformAudienceService.class);
            String strLIZIZ2 = params.LIZIZ();
            if (strLIZIZ2 != null) {
                str = strLIZIZ2;
            }
            iOpenPlatformService2.openLiveMicroApp(str, params.LIZ());
        }
        finishWithSuccess();
    }
}
