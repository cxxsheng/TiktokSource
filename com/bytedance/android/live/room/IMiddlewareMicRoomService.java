package com.bytedance.android.live.room;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* loaded from: classes23.dex */
public interface IMiddlewareMicRoomService extends IService {
    boolean isLoyalAudience();

    boolean isMicRoom(IRoom iRoom);

    void setLoyalAudience(boolean z);
}
