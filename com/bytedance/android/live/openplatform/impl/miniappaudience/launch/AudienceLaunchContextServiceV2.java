package com.bytedance.android.live.openplatform.impl.miniappaudience.launch;

import X.C1469690oEu;
import X.C1469750oF0;
import X.C1469760oF1;
import X.C23532093v;
import X.InterfaceC1162704Zy;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappcommon.launch.CommonLaunchContextService;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AudienceLaunchContextServiceV2 extends CommonLaunchContextService {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceLaunchContextServiceV2(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.launch.CommonLaunchContextService
    public void appendCommonParams(C1469690oEu schemaInfoBuilder) {
        String str;
        InterfaceC1162704Zy<C23532093v> interfaceC1162704ZyAl1;
        C23532093v value;
        Map<String, String> mapLIZIZ;
        Intrinsics.checkNotNullParameter(schemaInfoBuilder, "schemaInfoBuilder");
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn()) {
            str = "guest";
        } else {
            str = "audience";
        }
        schemaInfoBuilder.LIZIZ("projection_user_type", str);
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ != null && (interfaceC1162704ZyAl1 = c1469760oF1LIZ.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null && (mapLIZIZ = value.LIZIZ()) != null) {
            for (Map.Entry<String, String> entry : mapLIZIZ.entrySet()) {
                schemaInfoBuilder.LIZIZ(entry.getKey(), entry.getValue());
            }
        }
    }
}
