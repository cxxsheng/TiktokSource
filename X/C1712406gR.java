package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabManagerImpl;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06gR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1712406gR {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(RoomContext roomContext) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        return LIZIZ(roomContext, roomContext.getRoom().getValue());
    }

    @JvmStatic
    public static final boolean LIZJ(RoomContext roomContext) {
        Room value;
        InterfaceC1162204Zt<Room> room;
        InterfaceC1754706nG interfaceC1754706nGLJIILJJIL = C1756906nc.LJIILJJIL();
        boolean zLLJJIJIIJIL = false;
        if (interfaceC1754706nGLJIILJJIL == null) {
            return false;
        }
        interfaceC1754706nGLJIILJJIL.LIZ();
        MultiTabManagerImpl multiTabManagerImpl = MultiTabManagerImpl.LIZ;
        if (roomContext != null && (room = roomContext.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
            if (roomContext != null) {
            }
            return multiTabManagerImpl.LJIIIIZZ(value, zLLJJIJIIJIL);
        }
        zLLJJIJIIJIL = roomContext.LLJJIJIIJIL();
        return multiTabManagerImpl.LJIIIIZZ(value, zLLJJIJIIJIL);
    }

    @JvmStatic
    public static final boolean LIZIZ(RoomContext roomContext, InterfaceC1712306gQ interfaceC1712306gQ) {
        if (interfaceC1712306gQ == null) {
            return false;
        }
        boolean z = C636650OrM.LIZ;
        if (!C636650OrM.LIZ) {
            return false;
        }
        RoomAuthStatus roomAuthStatus = interfaceC1712306gQ.getRoomAuthStatus();
        if (roomAuthStatus != null && !roomAuthStatus.enableChat) {
            return false;
        }
        RoomAuthStatus roomAuthStatus2 = interfaceC1712306gQ.getRoomAuthStatus();
        if (roomAuthStatus2 != null && !roomAuthStatus2.isEnableRoomChannel()) {
            return false;
        }
        RoomAuthStatus roomAuthStatus3 = interfaceC1712306gQ.getRoomAuthStatus();
        if ((roomAuthStatus3 != null && !roomAuthStatus3.isEnableRoomChannelByAnchor()) || LIZJ(roomContext)) {
            return false;
        }
        return true;
    }
}
