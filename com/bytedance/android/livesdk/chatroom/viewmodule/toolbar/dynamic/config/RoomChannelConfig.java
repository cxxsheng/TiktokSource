package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.config;

import X.AbstractC1941107cE;
import X.C04YG;
import X.C078W;
import X.C18543077y;
import X.C1888507Lc;
import X.C1940907cC;
import X.InterfaceC1579000r5D;
import X.InterfaceC1702406ep;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RoomChannelConfig extends AbstractC1941107cE {
    public final DataCenter LJFF;

    @Override // X.AbstractC1941107cE
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // X.AbstractC1941107cE
    public final NewToolbarButtonConstants LJIIJ() {
        return C18543077y.LJ;
    }

    @Override // X.AbstractC1941107cE
    public final C1940907cC LJIIIZ() {
        ToolbarButton toolbarButton = ToolbarButton.ROOM_CHANNEL;
        return new C1940907cC(toolbarButton, toolbarButton, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomChannelConfig(Context context, DataCenter dataCenter) {
        super(null, null, 7);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LJFF = dataCenter;
        Lazy lazy = ToolbarComponentCheckManager.LIZ;
        ToolbarComponentCheckManager.LJ(dataCenter, C18543077y.LJ, new ToolbarComponentCheckInterface() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.config.RoomChannelConfig.1
            @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface
            public final boolean LIZ(ToolbarMatchInterface model, Function0<Unit> loadButton, Function1<? super String, Unit> stopLoadCallback) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(loadButton, "loadButton");
                Intrinsics.checkNotNullParameter(stopLoadCallback, "stopLoadCallback");
                ALogger.i("NewToolbarLog", "load room channel callback.");
                InterfaceC1702406ep<InterfaceC1579000r5D> interfaceC1702406epLJIILL = ChatChannelUtils.LJIILL(C04YG.LIZLLL(RoomContext.R9, RoomChannelConfig.this.LJFF, 0L, 2));
                if (interfaceC1702406epLJIILL != null) {
                    interfaceC1702406epLJIILL.LIZ(new ALambdaS887S0100000_3(loadButton, (Function0<Unit>) 620));
                    return true;
                }
                return true;
            }
        });
    }

    @Override // X.AbstractC1941107cE
    public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ;
        Intrinsics.checkNotNullParameter(button, "button");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LJFF, 0L, 2);
        if (roomContextLIZLLL == null || (interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(roomContextLIZLLL)) == null) {
            return null;
        }
        return interfaceC1579000r5DLIZIZ.Yd().LIZ(z);
    }
}
