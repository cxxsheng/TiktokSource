package X;

import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.qmi.handler.base.QmiHandler;
import kotlin.jvm.internal.ALambdaS867S0100000_36;

/* renamed from: X.0xIj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1818020xIj {
    public static final C1818020xIj LIZIZ = new C1818020xIj();
    public final /* synthetic */ C1818250xJ6 LIZ = new C1818250xJ6();

    public final void LIZ(XrRoomInfo xrRoomInfo) {
        C1818250xJ6 c1818250xJ6 = this.LIZ;
        QmiHandler.removeCallbacks2(c1818250xJ6.LIZ, c1818250xJ6.LIZIZ);
        if (!xrRoomInfo.LJI.getCallerPreJoinRoom()) {
            C1822620xQ9.LJFF(500L, new ALambdaS867S0100000_36(xrRoomInfo, 135));
        }
    }

    public final void LIZIZ(XrRoomInfo xrRoomInfo) {
        String callId;
        ServerRoom serverRoom;
        C1818250xJ6 c1818250xJ6 = this.LIZ;
        c1818250xJ6.getClass();
        XRLiveCoreController xRLiveCoreController = XRLiveCoreController.a;
        if (xrRoomInfo == null || (serverRoom = xrRoomInfo.LIZJ) == null || (callId = serverRoom.getCallId()) == null) {
            callId = "";
        }
        xRLiveCoreController.LJIIIIZZ(callId, false);
        QmiHandler.removeCallbacks2(c1818250xJ6.LIZ, c1818250xJ6.LIZIZ);
    }
}
