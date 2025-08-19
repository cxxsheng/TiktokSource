package com.bytedance.android.livesdk.chatroom.room.log;

import java.util.HashMap;

/* loaded from: classes16.dex */
public interface IAppBehaviorLogManager {
    void addParam(HashMap<String, String> map);

    IAppBehaviorLogManager getInstance();

    long getUpdatePreviewTime();

    boolean isFromLiveForPreviewOrVideoHead(boolean z, boolean z2, long j);

    void notifyPauseOrResumeDuration(boolean z, long j);

    void notifyPreviewOrVideoHeadSelected(boolean z, long j);

    void onAppBackground(boolean z);

    void onEnterRoom(long j, String str, String str2, String str3);

    void onExitRoom(long j);
}
