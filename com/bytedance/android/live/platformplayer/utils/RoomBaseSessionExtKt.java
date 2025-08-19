package com.bytedance.android.live.platformplayer.utils;

import X.AbstractC904960ZVj;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RoomBaseSessionExtKt {
    public static final void createPlayer(AbstractC904960ZVj abstractC904960ZVj) {
        Intrinsics.checkNotNullParameter(abstractC904960ZVj, "<this>");
        long j = abstractC904960ZVj.LJIILIIL;
        if (j == 0) {
            j = abstractC904960ZVj.LJIIL;
        }
        LivePlatformPlayerManager.curRoomPlayer(j, abstractC904960ZVj.LJJLIIIIJ).LJJLIIIJJIZ(abstractC904960ZVj.LJIJJLI);
    }

    public static final boolean getHasSharePlayer(AbstractC904960ZVj abstractC904960ZVj) {
        Intrinsics.checkNotNullParameter(abstractC904960ZVj, "<this>");
        return LivePlatformPlayerManager.curRoomPlayer(abstractC904960ZVj.LJIIL, false).LJJZZI();
    }

    public static final ILivePlayerClient getPlayerClient(AbstractC904960ZVj abstractC904960ZVj) {
        Intrinsics.checkNotNullParameter(abstractC904960ZVj, "<this>");
        return LivePlatformPlayerManager.curRoomPlayer(abstractC904960ZVj.LJIIL, abstractC904960ZVj.LJJLIIIIJ).player();
    }

    public static final IRoomEventHub getPlayerEventHub(AbstractC904960ZVj abstractC904960ZVj) {
        Intrinsics.checkNotNullParameter(abstractC904960ZVj, "<this>");
        ILivePlayerClient playerClient = getPlayerClient(abstractC904960ZVj);
        if (playerClient != null) {
            return playerClient.getEventHub();
        }
        return null;
    }
}
