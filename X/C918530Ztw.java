package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;

/* renamed from: X.0Ztw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C918530Ztw extends AbstractC918880ZuV {
    public final void LIZIZ(C918600Zu3 c918600Zu3) {
        if (RoomContext.vo1() != null && RoomContext.vo1().getRoom().getValue() != null) {
            long roomId = RoomContext.vo1().getRoom().getValue().getRoomId();
            c918600Zu3.LJI(roomId);
            c918600Zu3.LIZJ(roomId);
            c918600Zu3.LJII(RoomContext.vo1().getRoom().getValue().getStreamId());
        }
    }

    public final void LIZ(C918600Zu3 c918600Zu3, long j, long j2) {
        C918540Ztx c918540ZtxLIZIZ = c918600Zu3.LIZIZ();
        if (c918540ZtxLIZIZ == null) {
            c918540ZtxLIZIZ = new C918540Ztx();
        }
        c918540ZtxLIZIZ.LIZLLL(j);
        c918540ZtxLIZIZ.LIZJ(j2);
        if (RoomContext.vo1() != null && RoomContext.vo1().getRoom().getValue() != null) {
            long jLIZ = C667850Q1k.LIZ() - (RoomContext.vo1().getRoom().getValue().getCreateTime() * 1000);
            c918540ZtxLIZIZ.LJFF(jLIZ);
            c918540ZtxLIZIZ.LJ(jLIZ + (j2 - j));
        }
        c918540ZtxLIZIZ.LJII();
        c918540ZtxLIZIZ.LJIIIZ();
        c918600Zu3.LJFF(c918540ZtxLIZIZ);
    }
}
