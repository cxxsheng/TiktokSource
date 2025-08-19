package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.room.LiveRoomCacheManager;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.room.api.IRoomEngine;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;

/* renamed from: X.04IQ, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04IQ implements C04KX {
    public IRoomEngine a;

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.C04KX
    public final IRoomEngine IN0() {
        return this.a;
    }

    @Override // X.C04KX
    public final void uW0(C1116204Ib c1116204Ib, long j) {
        try {
            RoomSession roomSession = ((C04IW) c1116204Ib.LIZIZ("RoomDataConst_live_room_common_context")).LIZLLL;
            if (ServiceManager.getService(IRoomModuleService.class) != null && roomSession != null) {
                roomSession.LJIJ = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getPreEnterRoomManager().getCurPreEnterRoomController(j);
                roomSession.LJIJJ = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getPreEnterRoomManager().LIZ(j);
                Lazy<LiveRoomCacheManager> lazy = LiveRoomCacheManager.LIZLLL;
                roomSession.LJIILIIL(C04KM.LIZ().LIZIZ(j));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.boo2.r.se.roo28", "updateRoomSession", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
