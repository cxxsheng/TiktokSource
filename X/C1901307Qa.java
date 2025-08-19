package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Qa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1901307Qa implements InterfaceC1603630riw {
    public final DataCenter LIZ;
    public final long LIZIZ;
    public final RoomContext LIZJ;

    @Override // X.InterfaceC1603630riw
    public final InterfaceC1702406ep<InterfaceC956410at2> Ia() {
        RoomContext roomContextLIZ = this.LIZJ;
        if (roomContextLIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZ == null) {
                return null;
            }
        }
        return roomContextLIZ.Bl1();
    }

    @Override // X.InterfaceC1603630riw
    public final InterfaceC1702406ep<C06MW> l5() {
        RoomContext roomContextLIZ = this.LIZJ;
        if (roomContextLIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZ == null) {
                return null;
            }
        }
        return roomContextLIZ.eo1();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1901307Qa(C1627510sLS dataContext) {
        this(0L, null);
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.LIZJ = (RoomContext) dataContext;
    }

    public C1901307Qa(long j, DataCenter dataCenter) {
        this.LIZ = dataCenter;
        this.LIZIZ = j;
    }

    @Override // X.InterfaceC1603630riw
    public final void LIZ(long j, DataCenter dataCenter, Class cls, Function0 function0, Function3 function3, CompositeDisposable compositeDisposable) {
        ILiveRoomBackendUtils liveRoomBackendUtils;
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null && (liveRoomBackendUtils = iRoomModuleService.getLiveRoomBackendUtils()) != null) {
            ILiveRoomBackendUtils.DefaultImpls.runBackend$default(liveRoomBackendUtils, j, C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2), cls, function0, null, function3, null, null, compositeDisposable, true, false, false, 3152, null);
        }
    }
}
