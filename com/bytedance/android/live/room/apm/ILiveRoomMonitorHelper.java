package com.bytedance.android.live.room.apm;

import com.bytedance.android.livesdk.room.data.EndReason;

/* loaded from: classes23.dex */
public interface ILiveRoomMonitorHelper {
    String getEnterRoomErrorCode(EndReason endReason);

    boolean isUserExit(EndReason endReason);

    void monitorStartRoomError();
}
