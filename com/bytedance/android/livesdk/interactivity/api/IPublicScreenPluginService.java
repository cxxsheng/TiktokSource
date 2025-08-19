package com.bytedance.android.livesdk.interactivity.api;

import X.InterfaceC1585630rFu;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.PublicScreenPluginService")
/* loaded from: classes27.dex */
public interface IPublicScreenPluginService extends IService {
    void loadInPublicScreenContext(InterfaceC1585630rFu interfaceC1585630rFu, RoomContext roomContext, DataCenter dataCenter);
}
