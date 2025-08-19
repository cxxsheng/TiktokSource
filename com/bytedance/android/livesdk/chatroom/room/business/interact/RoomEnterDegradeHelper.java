package com.bytedance.android.livesdk.chatroom.room.business.interact;

import X.C04YF;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class RoomEnterDegradeHelper implements IRoomEnterDegradeHelper {
    public final MiddlewareRoomContext LIZ;

    @Override // com.bytedance.android.livesdk.chatroom.room.business.interact.IRoomEnterDegradeHelper
    public final void trigger() {
        MiddlewareRoomContext.y8.getClass();
        C04YF.LIZ(0L, null);
        this.LIZ.Sl1().LIZ(new ALambdaS916S0100000_32(this, 181));
    }

    public RoomEnterDegradeHelper(MiddlewareRoomContext roomContext) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.LIZ = roomContext;
    }
}
