package com.bytedance.android.live.room;

/* loaded from: classes16.dex */
public interface IRoomUtils {
    boolean disableEnter(String str);

    boolean isInLive();

    boolean isUpperHarmony4();

    void onEnterRoom(long j, String str, String str2, String str3);

    void onExitRoom(long j, Object obj);
}
