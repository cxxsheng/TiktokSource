package com.bytedance.android.livesdk.chatroom.replay_api.api;

import android.content.res.Configuration;
import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* loaded from: classes52.dex */
public interface IReplayRoomEventListener {

    /* loaded from: classes34.dex */
    public static final class DefaultImpls {
        public static void onEnterRoom(IReplayRoomEventListener iReplayRoomEventListener, IRoom iRoom) {
        }
    }

    void LIZ(long j);

    void LIZLLL(boolean z);

    void LJFF();

    void LJII();

    void LJIIIIZZ();

    void LJIIIZ(View view, View view2);

    void LJIIL(boolean z, View view, View view2, View view3);

    void onConfigurationChanged(Configuration configuration);

    void onEnterRoom(IRoom iRoom);
}
