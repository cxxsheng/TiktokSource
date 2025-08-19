package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.item;

import X.C04YG;
import X.C1621400sBb;
import X.InterfaceC1162204Zt;
import X.InterfaceC1621200sBH;
import X.InterfaceC1621410sBc;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DiggItem {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC1621410sBc LIZ(InterfaceC1621200sBH panelContext) {
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room;
        Room value;
        RoomAuthStatus roomAuthStatus;
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        DataCenter dataCenter = panelContext.getDataCenter();
        if (dataCenter == null || DataCenterExtensionsKt.isAnchor(dataCenter, false) || !DataCenterExtensionsKt.isPortrait(dataCenter, true) || (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || (roomAuthStatus = value.getRoomAuthStatus()) == null || !roomAuthStatus.enableDigg) {
            return null;
        }
        C1621400sBb c1621400sBb = InterfaceC1621410sBc.LIZ;
        ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(panelContext, 107);
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(panelContext, 229);
        c1621400sBb.getClass();
        return C1621400sBb.LIZ(aLambdaS863S0100000_32, aLambdaS916S0100000_32);
    }
}
