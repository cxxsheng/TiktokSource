package X;

import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IExternalFunctionInjector;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0np0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453630np0 implements C07VH, InterfaceC1449930nj2 {
    public final C1453840npL a;
    public final C1453810npI b;
    public final InterfaceC1453780npF c;
    public Room d;
    public boolean e;
    public final PropertyOwner<Boolean> f;
    public final PropertyOwner<LiveMode> g;

    @Override // X.InterfaceC1449930nj2
    public final Room getRoom() {
        return this.d;
    }

    @Override // X.InterfaceC1449930nj2
    public final LiveMode getLiveMode() {
        return this.g.c;
    }

    @Override // X.InterfaceC1449930nj2
    public final void h4() {
        this.c.LJI(C1453420nof.LIZ);
    }

    @Override // X.InterfaceC1449930nj2
    public final boolean LLJILLL() {
        return this.f.c.booleanValue();
    }

    @Override // X.C07VH
    public final void onStop() {
        IExternalFunctionInjector iExternalFunctionInjector;
        Room room = this.d;
        if (room != null && (iExternalFunctionInjector = (IExternalFunctionInjector) ServiceManager.getService(IExternalFunctionInjector.class)) != null) {
            String idStr = room.getIdStr();
            Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
            iExternalFunctionInjector.clearLiveRoomController(idStr, 0);
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        Room currentRoom;
        ALogger.i("BroadcastInLiveInstanceScope", "BroadcastRoomStatusService start");
        InterfaceC1453780npF interfaceC1453780npF = this.c;
        interfaceC1453780npF.LIZJ(interfaceC1453780npF.getScope(), InterfaceC1449930nj2.class);
        this.e = this.a.LIZIZ().LJFF;
        int iLIZ = this.a.LIZIZ().LIZ();
        this.g.LIZJ(this.a.LIZIZ().LJIIIZ);
        if (iLIZ != 0) {
            this.e = false;
        } else {
            if (!this.e || (currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom()) == null) {
                return;
            }
            vS(currentRoom);
        }
    }

    @Override // X.InterfaceC1449930nj2
    public final void jg(boolean z) {
        this.f.LIZJ(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC1449930nj2
    public final void X4(boolean z) {
        if (z) {
            this.c.LJI(C1453540nor.LIZ);
        } else {
            this.c.LIZIZ(C1453540nor.LIZ);
        }
    }

    @Override // X.InterfaceC1449930nj2
    public final void vS(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.d = room;
        this.e = true;
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class);
        iLiveRoomService.setCurrentRoom(this.d);
        iLiveRoomService.setStreamerRoom(this.d);
        this.c.LJI(C1453440noh.LIZ);
        C1453810npI c1453810npI = this.b;
        c1453810npI.getClass();
        ALogger.i("BroadcastInLiveInstanceScope", "BroadcastShellRoomStateService onRoomReady");
        c1453810npI.b.LIZ(room);
    }

    public C1453630np0(C1453840npL env, C1453810npI roomDispatcher, InterfaceC1453780npF instance) {
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(roomDispatcher, "roomDispatcher");
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.a = env;
        this.b = roomDispatcher;
        this.c = instance;
        this.f = new PropertyOwner<>(Boolean.FALSE);
        this.g = new PropertyOwner<>(LiveMode.UNDEFINED);
    }
}
