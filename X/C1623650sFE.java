package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;

/* renamed from: X.0sFE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1623650sFE {
    public static C052M LIZ() {
        C052M c052m;
        InterfaceC1702506eq interfaceC1702506eq;
        Object obj;
        C052M c052m2;
        Object objLJFF = C183P.LJFF("DraggableWindowContext");
        if (objLJFF instanceof C052M) {
            c052m = (C052M) objLJFF;
            if (c052m == null) {
            }
            return c052m;
        }
        c052m = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702506eq = (InterfaceC1702506eq) roomContextLIZLLL.W5.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[172])) != null && (obj = (ViewModel) interfaceC1702506eq.getValue()) != null && (obj instanceof C052M) && (c052m2 = (C052M) obj) != null) {
            return c052m2;
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("DraggableWindowContext");
            cardAlogParamsBuilder.LIZJ("the draggable window context is null");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
            return c052m;
        }
        return c052m;
    }
}
