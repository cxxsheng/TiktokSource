package X;

import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* renamed from: X.0ocw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484590ocw extends C1449260nhx<IMicRoomService> implements InterfaceC956620atN {
    public C1484590ocw() {
        super(ServiceManager.LJIIJ(IMicRoomService.class));
    }

    @Override // X.InterfaceC956620atN
    public final boolean isLoyalAudience() {
        return ((IMiddlewareMicRoomService) this.LIZ).isLoyalAudience();
    }

    @Override // X.InterfaceC956620atN
    public final boolean isMicRoom(IRoom iRoom) {
        return ((IMiddlewareMicRoomService) this.LIZ).isMicRoom(iRoom);
    }
}
