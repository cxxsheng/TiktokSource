package com.bytedance.android.live.gift;

import X.InterfaceC1641440shv;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.gift.platform.core.download.RoomStateService")
/* loaded from: classes52.dex */
public interface IRoomStateService extends IService {
    void onEnterRoom(Context context);

    void onExitRoom();

    void registRoomStateListner(InterfaceC1641440shv interfaceC1641440shv);

    void unregistRoomStateListner(InterfaceC1641440shv interfaceC1641440shv);
}
