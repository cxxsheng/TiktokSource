package X;

import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem;
import com.bytedance.android.livesdk.message.model.KtvHostConfig;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;

/* renamed from: X.07QS, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07QS extends C07QU {
    public final DataCenter LIZJ;
    public final long LIZLLL;
    public final RoomContext LJ;

    @Override // X.C0C62
    public final void LJJIFFI() {
        if (LJJIIZI() != null) {
            LJJIIZI();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        C04YG.LIZ(j, dataCenter);
    }

    public final RoomContext LJJIIZI() {
        RoomContext roomContext = this.LJ;
        if (roomContext == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZJ;
            long j = this.LIZLLL;
            c04yg.getClass();
            return C04YG.LIZ(j, dataCenter);
        }
        return roomContext;
    }

    @Override // X.C0C62
    public final InterfaceC1162204Zt<Boolean> Ka() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return roomContextLJJIIZI.jm1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.jm1();
    }

    @Override // X.C0C62
    public final InterfaceC1162704Zy<ArrayList<Integer>> LIZIZ() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return roomContextLJJIIZI.Jl1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.Jl1();
    }

    @Override // X.C0C62
    public final InterfaceC1162204Zt<Boolean> LIZJ() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return (InterfaceC1162204Zt) roomContextLJJIIZI.u.LIZ(roomContextLJJIIZI, MiddlewareRoomContext.z8[12]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162204Zt) roomContextLIZ.u.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[12]);
    }

    @Override // X.C0C62
    public final InterfaceC1162704Zy<List<ILinkmicInteractItem>> LIZLLL() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return (InterfaceC1162704Zy) roomContextLJJIIZI.l4.LIZ(roomContextLJJIIZI, MiddlewareRoomContext.z8[80]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162704Zy) roomContextLIZ.l4.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[80]);
    }

    @Override // X.C0C62
    public final InterfaceC1162204Zt<Boolean> LJ() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return (InterfaceC1162204Zt) roomContextLJJIIZI.C5.LIZ(roomContextLJJIIZI, MiddlewareRoomContext.z8[152]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162204Zt) roomContextLIZ.C5.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[152]);
    }

    @Override // X.C0C62
    public final InterfaceC1162204Zt<KtvHostConfig> LJFF() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return (InterfaceC1162204Zt) roomContextLJJIIZI.V3.LIZ(roomContextLJJIIZI, MiddlewareRoomContext.z8[77]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162204Zt) roomContextLIZ.V3.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[77]);
    }

    @Override // X.C0C62
    public final InterfaceC1162704Zy<List<Long>> LJI() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return (InterfaceC1162704Zy) roomContextLJJIIZI.q4.LIZ(roomContextLJJIIZI, MiddlewareRoomContext.z8[85]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162704Zy) roomContextLIZ.q4.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[85]);
    }

    @Override // X.C0C62
    public final InterfaceC1162704Zy<List<ILinkmicInteractItem>> LJII() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return (InterfaceC1162704Zy) roomContextLJJIIZI.p4.LIZ(roomContextLJJIIZI, MiddlewareRoomContext.z8[84]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162704Zy) roomContextLIZ.p4.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[84]);
    }

    @Override // X.C0C62
    public final InterfaceC1162704Zy<List<Integer>> LJIIIIZZ() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return (InterfaceC1162704Zy) roomContextLJJIIZI.o4.LIZ(roomContextLJJIIZI, MiddlewareRoomContext.z8[83]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162704Zy) roomContextLIZ.o4.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[83]);
    }

    @Override // X.C0C62
    public final InterfaceC1162704Zy<Object> LJIIJ() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return roomContextLJJIIZI.fm1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.fm1();
    }

    @Override // X.C0C62
    public final InterfaceC1162204Zt<Boolean> LJIIJJI() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return (InterfaceC1162204Zt) roomContextLJJIIZI.O5.LIZ(roomContextLJJIIZI, MiddlewareRoomContext.z8[164]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162204Zt) roomContextLIZ.O5.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[164]);
    }

    @Override // X.C0C62
    public final InterfaceC1162704Zy<List<C261320A5v>> LJIIL() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return (InterfaceC1162704Zy) roomContextLJJIIZI.n4.LIZ(roomContextLJJIIZI, MiddlewareRoomContext.z8[82]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162704Zy) roomContextLIZ.n4.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[82]);
    }

    @Override // X.C0C62
    public final InterfaceC1702406ep<C0PZH> LJIILL() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return (InterfaceC1702406ep) roomContextLJJIIZI.f6252t.LIZ(roomContextLJJIIZI, MiddlewareRoomContext.z8[11]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1702406ep) roomContextLIZ.f6252t.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[11]);
    }

    @Override // X.C0C62
    public final InterfaceC1702406ep<C0C73> LJIILLIIL() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return roomContextLJJIIZI.Vl1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.Vl1();
    }

    @Override // X.C0C62
    public final InterfaceC1162704Zy<Integer> LJIIZILJ() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return (InterfaceC1162704Zy) roomContextLJJIIZI.j6.LIZ(roomContextLJJIIZI, MiddlewareRoomContext.z8[186]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162704Zy) roomContextLIZ.j6.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[186]);
    }

    @Override // X.C0C62
    public final InterfaceC1702406ep<C310440BzT> LJIJ() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return roomContextLJJIIZI.xm1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.xm1();
    }

    @Override // X.C0C62
    public final InterfaceC1616790s4A<Unit> LJIJI() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return (InterfaceC1616790s4A) roomContextLJJIIZI.p1.LIZ(roomContextLJJIIZI, MiddlewareRoomContext.z8[48]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1616790s4A) roomContextLIZ.p1.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[48]);
    }

    @Override // X.C0C62
    public final InterfaceC1162204Zt<Boolean> LJIJJLI() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return (InterfaceC1162204Zt) roomContextLJJIIZI.s4.LIZ(roomContextLJJIIZI, MiddlewareRoomContext.z8[87]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162204Zt) roomContextLIZ.s4.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[87]);
    }

    @Override // X.C0C62
    public final InterfaceC1162204Zt<String> LJIL() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return roomContextLJJIIZI.vm1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.vm1();
    }

    @Override // X.C0C62
    public final InterfaceC1702406ep<InterfaceC312270C5u> LJJ() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return roomContextLJJIIZI.in1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.in1();
    }

    @Override // X.C0C62
    public final InterfaceC1162204Zt<Integer> LJJI() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return (InterfaceC1162204Zt) roomContextLJJIIZI.x6.LIZ(roomContextLJJIIZI, MiddlewareRoomContext.z8[199]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162204Zt) roomContextLIZ.x6.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[199]);
    }

    @Override // X.C0C62
    public final InterfaceC1162704Zy<List<Integer>> LJJIII() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return (InterfaceC1162704Zy) roomContextLJJIIZI.m4.LIZ(roomContextLJJIIZI, MiddlewareRoomContext.z8[81]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162704Zy) roomContextLIZ.m4.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[81]);
    }

    @Override // X.C0C62
    public final InterfaceC1162204Zt<Boolean> LJJIIJ() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return (InterfaceC1162204Zt) roomContextLJJIIZI.d8.LIZ(roomContextLJJIIZI, MiddlewareRoomContext.z8[284]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162204Zt) roomContextLIZ.d8.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[284]);
    }

    @Override // X.C0C62
    public final InterfaceC1702406ep<C0CCE> LLIIZ() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return roomContextLJJIIZI.hn1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.hn1();
    }

    @Override // X.C0C62
    public final InterfaceC1162704Zy<Object> getLinkmicReturnRoomParams() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return (InterfaceC1162704Zy) roomContextLJJIIZI.B7.LIZ(roomContextLJJIIZI, MiddlewareRoomContext.z8[252]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return (InterfaceC1162704Zy) roomContextLIZ.B7.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[252]);
    }

    @Override // X.C0C62
    public final InterfaceC1162204Zt<Integer> getOpenPanelType() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return roomContextLJJIIZI.im1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.im1();
    }

    @Override // X.C0C62
    public final InterfaceC1162204Zt<Boolean> h5() {
        if (LJJIIZI() != null) {
            RoomContext roomContextLJJIIZI = LJJIIZI();
            if (roomContextLJJIIZI == null) {
                return null;
            }
            return roomContextLJJIIZI.Ql1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZJ;
        long j = this.LIZLLL;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ == null) {
            return null;
        }
        return roomContextLIZ.Ql1();
    }

    public C07QS(C1627510sLS c1627510sLS) {
        this(0L, null);
        this.LJ = c1627510sLS instanceof RoomContext ? (RoomContext) c1627510sLS : null;
    }

    public C07QS(final long j, final DataCenter dataCenter) {
        new C0C62(j, dataCenter) { // from class: X.07QU
            public final DataCenter LIZ;
            public final long LIZIZ;

            public final MiddlewareRoomContext LJJIIZ() {
                C04YF c04yf = MiddlewareRoomContext.y8;
                DataCenter dataCenter2 = this.LIZ;
                long j2 = this.LIZIZ;
                c04yf.getClass();
                return C04YF.LIZ(j2, dataCenter2);
            }

            @Override // X.C0C62
            public final InterfaceC1162704Zy<C1627510sLS> LIZ() {
                MiddlewareRoomContext middlewareRoomContextLJJIIZ = LJJIIZ();
                if (middlewareRoomContextLJJIIZ != null) {
                    return (InterfaceC1162704Zy) middlewareRoomContextLJJIIZ.r7.LIZ(middlewareRoomContextLJJIIZ, MiddlewareRoomContext.z8[242]);
                }
                return null;
            }

            @Override // X.C0C62
            public final String LJIIIZ() {
                InterfaceC1162304Zu interfaceC1162304Zu;
                MiddlewareRoomContext middlewareRoomContextLJJIIZ = LJJIIZ();
                if (middlewareRoomContextLJJIIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) middlewareRoomContextLJJIIZ.u7.LIZ(middlewareRoomContextLJJIIZ, MiddlewareRoomContext.z8[245])) != null) {
                    return (String) interfaceC1162304Zu.getValue();
                }
                return null;
            }

            @Override // X.C0C62
            public final InterfaceC1162204Zt<Boolean> LJIILIIL() {
                MiddlewareRoomContext middlewareRoomContextLJJIIZ = LJJIIZ();
                if (middlewareRoomContextLJJIIZ != null) {
                    return (InterfaceC1162204Zt) middlewareRoomContextLJJIIZ.Q5.LIZ(middlewareRoomContextLJJIIZ, MiddlewareRoomContext.z8[166]);
                }
                return null;
            }

            @Override // X.C0C62
            public final void LJIILJJIL() {
                InterfaceC1162304Zu interfaceC1162304Zu;
                MiddlewareRoomContext middlewareRoomContextLJJIIZ = LJJIIZ();
                if (middlewareRoomContextLJJIIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) middlewareRoomContextLJJIIZ.u7.LIZ(middlewareRoomContextLJJIIZ, MiddlewareRoomContext.z8[245])) != null) {
                    interfaceC1162304Zu.setValue(null);
                }
            }

            @Override // X.C0C62
            public final InterfaceC1162204Zt<Boolean> LJIJJ() {
                MiddlewareRoomContext middlewareRoomContextLJJIIZ = LJJIIZ();
                if (middlewareRoomContextLJJIIZ != null) {
                    return (InterfaceC1162204Zt) middlewareRoomContextLJJIIZ.P5.LIZ(middlewareRoomContextLJJIIZ, MiddlewareRoomContext.z8[165]);
                }
                return null;
            }

            @Override // X.C0C62
            public final InterfaceC1162704Zy<Pair<Integer, String>> LJJII() {
                MiddlewareRoomContext middlewareRoomContextLJJIIZ = LJJIIZ();
                if (middlewareRoomContextLJJIIZ != null) {
                    return (InterfaceC1162704Zy) middlewareRoomContextLJJIIZ.t7.LIZ(middlewareRoomContextLJJIIZ, MiddlewareRoomContext.z8[244]);
                }
                return null;
            }

            @Override // X.C0C62
            public final InterfaceC1162204Zt<String> LJJIIJZLJL() {
                MiddlewareRoomContext middlewareRoomContextLJJIIZ = LJJIIZ();
                if (middlewareRoomContextLJJIIZ != null) {
                    return (InterfaceC1162204Zt) middlewareRoomContextLJJIIZ.s7.LIZ(middlewareRoomContextLJJIIZ, MiddlewareRoomContext.z8[243]);
                }
                return null;
            }

            @Override // X.C0C62
            public final String getRelevantLiveEnterRoomExtraParams() {
                InterfaceC1162704Zy<String> interfaceC1162704ZyCm1;
                MiddlewareRoomContext middlewareRoomContextLJJIIZ = LJJIIZ();
                if (middlewareRoomContextLJJIIZ != null && (interfaceC1162704ZyCm1 = middlewareRoomContextLJJIIZ.Cm1()) != null) {
                    return interfaceC1162704ZyCm1.getValue();
                }
                return null;
            }

            {
                this.LIZ = dataCenter;
                this.LIZIZ = j;
            }
        };
        this.LIZJ = dataCenter;
        this.LIZLLL = j;
    }
}
