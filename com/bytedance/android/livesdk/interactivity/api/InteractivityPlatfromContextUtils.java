package com.bytedance.android.livesdk.interactivity.api;

import X.InterfaceC1583400rCJ;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class InteractivityPlatfromContextUtils {
    @JvmStatic
    public static final void LIZ(DataCenter dataCenter, Function1<? super InterfaceC1583400rCJ, Unit> action) {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epNa;
        Intrinsics.checkNotNullParameter(action, "action");
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(dataCenter, 0L)) != null && (interfaceC1702406epNa = roomDataContext.Na()) != null) {
            interfaceC1702406epNa.LIZ(new ALambdaS906S0100000_22(action, (Function1<? super String, Unit>) 231));
        }
    }
}
