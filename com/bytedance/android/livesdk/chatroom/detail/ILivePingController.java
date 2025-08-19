package com.bytedance.android.livesdk.chatroom.detail;

/* loaded from: classes23.dex */
public interface ILivePingController {

    /* loaded from: classes16.dex */
    public interface PingListener {
        void onIllegal(long j, long j2);

        boolean onPingCheck();

        void onPingError(int i);

        void onRoomFinished();

        void onUserNotInRoom();
    }

    void start();

    void stop();
}
