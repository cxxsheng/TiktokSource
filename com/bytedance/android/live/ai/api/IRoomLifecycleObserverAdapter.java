package com.bytedance.android.live.ai.api;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* loaded from: classes16.dex */
public interface IRoomLifecycleObserverAdapter {
    void LJL(IRoom iRoom);

    void onRoomBackground();

    void onRoomExit(long j, String str);
}
