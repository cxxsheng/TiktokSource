package com.bytedance.android.livesdk.chatroom.detail;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes16.dex */
public interface IEnterRoomController {

    public interface EnterListener {
        void onEnterFailed(int i, String str, String str2, String str3);

        void onEnterRoomInfo(Object obj);

        void onEnterSucceed(Object obj);

        void onSplitEnterRoom(Room room);
    }

    void LIZ();

    boolean LIZIZ();

    void enterRoomInfo(long j);

    void enterRoomInfoForPlayMode(long j, Function1<Object, Unit> function1);

    void finishRoomAbnormal();

    void firePendingMsgsAndStopCollecting();

    Object getResult();

    Object getRoomExtra();

    long getRoomId();

    boolean isEntering();

    void setEnableBackend(boolean z);

    void setEnableSplit(boolean z);

    void start(boolean z);

    void stop();
}
