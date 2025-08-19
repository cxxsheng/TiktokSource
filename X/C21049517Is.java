package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* renamed from: X.17Is, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21049517Is {
    public static final /* synthetic */ C21049517Is LIZ = new C21049517Is();

    public static C17JG LIZ() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        C20876316fu c20876316fu;
        InterfaceC1702506eq interfaceC1702506eq;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null) {
            return null;
        }
        if (value.isMediaRoom()) {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF("IMediaRoomService");
            if (!(c1627510sLSLJFF instanceof C0PPM)) {
                return null;
            }
            C0PPM c0ppm = (C0PPM) c1627510sLSLJFF;
            return (C17JG) ((InterfaceC1702506eq) c0ppm.b.LIZ(c0ppm, C0PPM.c[0])).getValue();
        }
        C20876316fu.c.getClass();
        C1627510sLS c1627510sLSLJFF2 = C183P.LJFF("RevMediaLinkInternalServiceContext");
        if (!(c1627510sLSLJFF2 instanceof C20876316fu) || (c20876316fu = (C20876316fu) c1627510sLSLJFF2) == null || (interfaceC1702506eq = (InterfaceC1702506eq) c20876316fu.b.LIZ(c20876316fu, C20876316fu.d[0])) == null) {
            return null;
        }
        return (C17JG) interfaceC1702506eq.getValue();
    }
}
