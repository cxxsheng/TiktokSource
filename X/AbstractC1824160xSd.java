package X;

import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import com.ss.bytertc.engine.type.RTCRoomStats;

/* renamed from: X.0xSd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1824160xSd extends IRTCRoomEventHandler {
    public volatile boolean LIZ;

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public void onLeaveRoom(RTCRoomStats rTCRoomStats) {
        this.LIZ = false;
    }
}
