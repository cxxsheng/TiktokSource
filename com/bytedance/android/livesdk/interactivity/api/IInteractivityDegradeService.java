package com.bytedance.android.livesdk.interactivity.api;

import X.InterfaceC1602690rhQ;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.RoomContext;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.InteractivityDegradeService")
/* loaded from: classes27.dex */
public interface IInteractivityDegradeService extends IService {
    InterfaceC1602690rhQ createDegradeManager(RoomContext roomContext);
}
