package com.bytedance.android.live.platformplayer.room;

import X.AbstractC904960ZVj;
import com.bytedance.android.livesdk.room.api.IRoomEngine;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;

/* loaded from: classes23.dex */
public interface ILivePlatformPlayerRoomService {
    IPullStreamTask createPullStreamTask(AbstractC904960ZVj abstractC904960ZVj);

    IRoomLifecycleObserver createRoomPlayerObserver(IRoomEngine iRoomEngine, AbstractC904960ZVj abstractC904960ZVj);
}
