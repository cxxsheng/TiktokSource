package com.bytedance.android.livesdk.interactivity;

import X.AbstractC1586930rI0;
import X.C04YG;
import X.C1578470r4M;
import X.InterfaceC1578460r4L;
import X.InterfaceC1702306eo;
import android.content.Context;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreenpanel.api.IPSOperatePanelService;
import com.bytedance.android.livesdk.interactivity.utils.PSMessageTypeMap;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class PSOperatePanelService implements IPSOperatePanelService {
    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreenpanel.api.IPSOperatePanelService
    public void openOperatePanel(IBaseLiveMessage message, Context context, AbstractC1586930rI0 abstractC1586930rI0, InterfaceC1578460r4L interfaceC1578460r4L) {
        boolean z;
        IMiddlewareUserService iMiddlewareUserService;
        boolean z2;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IUserAttr userUserAttr;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean bool = PSMessageTypeMap.LIZ;
        String messageMethod = message.getMessageMethod();
        Intrinsics.checkNotNullExpressionValue(messageMethod, "getMessageMethod(...)");
        if (PSMessageTypeMap.LIZIZ(messageMethod) != null && (!r0.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if ((roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) || ((iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)) != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (userUserAttr = iMiddlewareUserCenterUser.getUserUserAttr()) != null && userUserAttr.isAdmin())) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isValidMessageType:");
        sb.append(z);
        sb.append(",isValidPermission:");
        sb.append(z2);
        ALogger.d("PSOperatePanel", StringBuilderCache.release(sb));
        if (z && z2) {
            ALogger.d("PSOperatePanel", "canOpenPSOperatePanel");
            RxBus rxBusLIZJ = RxBus.LIZJ();
            C1578470r4M c1578470r4M = new C1578470r4M(message, context, interfaceC1578460r4L);
            c1578470r4M.LIZLLL = abstractC1586930rI0;
            rxBusLIZJ.LIZ(c1578470r4M);
            return;
        }
        ALogger.d("PSOperatePanel", "can't OpenPSOperatePanel");
        if (interfaceC1578460r4L == null) {
            return;
        }
        interfaceC1578460r4L.onFailed();
    }
}
