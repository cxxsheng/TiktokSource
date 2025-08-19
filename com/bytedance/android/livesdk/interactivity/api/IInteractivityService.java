package com.bytedance.android.livesdk.interactivity.api;

import X.InterfaceC1580710r7y;
import X.InterfaceC1587280rIZ;
import X.InterfaceC1593290rSG;
import X.InterfaceC1593430rSU;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.InteractivityService")
/* loaded from: classes34.dex */
public interface IInteractivityService extends IService {
    InterfaceC1580710r7y createInteractivityContext(Context context, RoomContext roomContext, DataCenter dataCenter);

    InterfaceC1580710r7y createInteractivityContextForPreview(Context context, RoomContext roomContext, DataCenter dataCenter);

    InterfaceC1587280rIZ createPublicScreenAdjuster(DataCenter dataCenter, RoomContext roomContext, InterfaceC1593430rSU interfaceC1593430rSU, InterfaceC1593290rSG interfaceC1593290rSG);

    void init();
}
