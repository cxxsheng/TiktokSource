package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zxr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920960Zxr extends AbsLiveRoomLoggerEvent {
    public long LIZLLL;
    public long LJ;
    public boolean LJFF;
    public boolean LJI;

    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
    public final void LJIIJJI() {
        this.LJ = -1L;
        this.LIZLLL = -1L;
        this.LJFF = false;
        this.LJI = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C920960Zxr(C920930Zxo liveRoomLoggerV2, RoomSession session) {
        super(liveRoomLoggerV2, session);
        Intrinsics.checkNotNullParameter(liveRoomLoggerV2, "liveRoomLoggerV2");
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZLLL = -1L;
        this.LJ = -1L;
    }

    public final void LJIILIIL(Room room, long j, long j2) {
        if (!this.LJI && !C07NN.LIZLLL(this.LIZIZ.LJI).Ag() && ServiceManager.getService(IInteractService.class) != null) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && !iInteractService.isMultiLinkScene(room)) {
                return;
            }
            IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService2 != null) {
                iInteractService2.onAudienceEnterRoomWithPreload(room, j, j2);
            }
            this.LJI = true;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
    public final void LJFF(boolean z, boolean z2, boolean z3) {
        IInteractService iInteractService;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        if (z && this.LIZLLL == -1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.LIZLLL = jCurrentTimeMillis;
            IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService2 != null) {
                iInteractService2.onFirstFrame(jCurrentTimeMillis);
            }
        }
        C920930Zxo c920930Zxo = this.LIZ;
        if (c920930Zxo.LJII && c920930Zxo.LJI && !z3) {
            Room room = c920930Zxo.LJ;
            if (room != null && (roomSpecificSceneTypeInfo = room.sceneTypeInfo) != null && roomSpecificSceneTypeInfo.isUnionLiveRoom()) {
                HashMap map = new HashMap();
                map.put("position", "live");
                map.put("position_page", "live_together");
                map.put("resource_scene", "live_together");
                C2359291HGy.LIZLLL().sendLog("noLivePrefixactivity_ad_show", map, C274780Aj3.class, Room.class);
            }
            Room room2 = this.LIZ.LJ;
            if (!this.LJFF && !C07NN.LIZLLL(this.LIZIZ.LJI).Ag() && ServiceManager.getService(IInteractService.class) != null && ((iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) == null || iInteractService.isMultiLinkScene(room2))) {
                IInteractService iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService3 != null) {
                    iInteractService3.onAudienceEnterRoom(room2);
                }
                this.LJFF = true;
            }
            long j = this.LJ;
            if (j != -1) {
                LJIILIIL(this.LIZ.LJ, j, this.LIZLLL);
            }
        }
    }
}
