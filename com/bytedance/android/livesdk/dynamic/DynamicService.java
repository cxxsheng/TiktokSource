package com.bytedance.android.livesdk.dynamic;

import X.C1627510sLS;
import X.InterfaceC1702506eq;
import android.content.Context;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_SHORTTOUCH_TERM_STRATEGY;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.ALambdaS278S0300000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class DynamicService implements IDynamicService {
    @Override // com.bytedance.android.livesdk.dynamic.IDynamicService
    public void initRoomContext(Context context, C1627510sLS roomContext, DataCenter dataCenter, boolean z) {
        MiddlewareRoomContext middlewareRoomContext;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if ((roomContext instanceof MiddlewareRoomContext) && (middlewareRoomContext = (MiddlewareRoomContext) roomContext) != null && !z && LIVE_ENABLE_SHORTTOUCH_TERM_STRATEGY.INSTANCE.getValue().booleanValue()) {
            ((InterfaceC1702506eq) middlewareRoomContext.t8.LIZ(middlewareRoomContext, MiddlewareRoomContext.z8[302])).LIZJ(new ALambdaS278S0300000_3(context, middlewareRoomContext, dataCenter, 8));
        }
    }
}
