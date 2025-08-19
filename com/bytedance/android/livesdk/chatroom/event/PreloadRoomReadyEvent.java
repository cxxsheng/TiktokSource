package com.bytedance.android.livesdk.chatroom.event;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PreloadRoomReadyEvent {
    public final IRoom LIZ;

    public PreloadRoomReadyEvent(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZ = room;
    }
}
