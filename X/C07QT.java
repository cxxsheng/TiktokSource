package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import java.util.ArrayList;

/* renamed from: X.07QT, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07QT implements C0CIP {
    public final DataCenter LIZ;
    public final long LIZIZ;
    public final RoomContext LIZJ;

    @Override // X.C0CIP
    public final InterfaceC1702406ep<WRDSManager> Ga() {
        RoomContext roomContext = this.LIZJ;
        if (roomContext != null) {
            return roomContext.tn1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null) {
            return roomContextLIZ.tn1();
        }
        return null;
    }

    @Override // X.C0CIP
    public final InterfaceC1162704Zy<ArrayList<Integer>> LIZIZ() {
        RoomContext roomContext = this.LIZJ;
        if (roomContext != null) {
            return roomContext.Jl1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null) {
            return roomContextLIZ.Jl1();
        }
        return null;
    }

    @Override // X.C0CIP
    public final InterfaceC1162204Zt<Boolean> LIZJ() {
        RoomContext roomContext = this.LIZJ;
        if (roomContext != null) {
            return roomContext.yn1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null) {
            return roomContextLIZ.yn1();
        }
        return null;
    }

    @Override // X.C0CIP
    public final InterfaceC1702406ep<IMessageManager> LJIIL() {
        RoomContext roomContext = this.LIZJ;
        if (roomContext != null) {
            return roomContext.LJIIL();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null) {
            return roomContextLIZ.LJIIL();
        }
        return null;
    }

    @Override // X.C0CIP
    public final InterfaceC1162204Zt<Boolean> isCasting() {
        RoomContext roomContext = this.LIZJ;
        if (roomContext != null) {
            return roomContext.isCasting();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null) {
            return roomContextLIZ.isCasting();
        }
        return null;
    }

    @Override // X.C0CIP
    public final ViewModel LIZLLL() {
        InterfaceC1702406ep<ViewModel> interfaceC1702406epGm1;
        RoomContext roomContext = this.LIZJ;
        if (roomContext != null) {
            InterfaceC1702406ep<ViewModel> interfaceC1702406epGm12 = roomContext.gm1();
            if (interfaceC1702406epGm12 == null) {
                return null;
            }
            return interfaceC1702406epGm12.getValue();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null || (interfaceC1702406epGm1 = roomContextLIZ.gm1()) == null) {
            return null;
        }
        return interfaceC1702406epGm1.getValue();
    }

    @Override // X.C0CIP
    public final InterfaceC1162204Zt<Object> LJ() {
        RoomContext roomContext = this.LIZJ;
        if (roomContext != null) {
            return (InterfaceC1162204Zt) roomContext.U6.LIZ(roomContext, MiddlewareRoomContext.z8[222]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null) {
            return (InterfaceC1162204Zt) roomContextLIZ.U6.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[222]);
        }
        return null;
    }

    public C07QT(C1627510sLS c1627510sLS) {
        this(0L, null);
        this.LIZJ = c1627510sLS instanceof RoomContext ? (RoomContext) c1627510sLS : null;
    }

    public C07QT(long j, DataCenter dataCenter) {
        this.LIZ = dataCenter;
        this.LIZIZ = j;
    }
}
