package X;

import android.app.Dialog;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.RoomTimer;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.log.LogValueMapUtil;
import com.bytedance.android.livesdk.message.model.RoomRankMessage;
import com.bytedance.android.livesdk.message.model.RoomStatsMessage;
import com.bytedance.android.livesdk.utils.RoomParamsUtils;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.business.ILiveRenQiBaoService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07H5, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07H5 implements InterfaceC1613830rzO {
    public final DataCenter LIZ;
    public final long LIZIZ;
    public final RoomContext LIZJ;
    public final InterfaceC1162704Zy<BackendGeneratedData> LIZLLL;
    public final InterfaceC1702406ep<? extends Object> LJ;
    public final InterfaceC1702306eo<Long> LJFF;
    public final InterfaceC1702406ep<? extends Object> LJI;

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1702406ep<? extends Object> LJIJJLI() {
        return this.LJ;
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1702306eo<Long> LJJIJ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1613830rzO
    public final int LJJIJIIJI() {
        return C468020IGv.LIZ;
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1702406ep<? extends Object> LJJIJIL() {
        return this.LJI;
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1702406ep<ViewModel> LJIIJJI() {
        RoomContext roomContext = this.LIZJ;
        if (roomContext != null) {
            return roomContext.kl1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null) {
            return roomContextLIZ.kl1();
        }
        return null;
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1702406ep<IMessageManager> LJIIL() {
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
        return roomContextLIZ.LJIIL();
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1702406ep<RoomTimer> LJIILJJIL() {
        RoomContext roomContext = this.LIZJ;
        if (roomContext != null) {
            return roomContext.Hm1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null) {
            return roomContextLIZ.Hm1();
        }
        return null;
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1162704Zy<RoomStatsMessage> LJIIZILJ() {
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
        return roomContextLIZ.sl1();
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1162204Zt<Boolean> LJIJI() {
        RoomContext roomContext = this.LIZJ;
        if (roomContext != null) {
            return roomContext.nn1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null) {
            return roomContextLIZ.nn1();
        }
        return null;
    }

    @Override // X.InterfaceC1613830rzO
    public final void LJJ() {
        C04YG c04yg = RoomContext.R9;
        if (C04YG.LIZLLL(c04yg, this.LIZ, 0L, 2) != null) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.LIZ, 0L, 2);
            Intrinsics.checkNotNull(roomContextLIZLLL);
            roomContextLIZLLL.getClass();
        }
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1162704Zy<ArrayList<C06VK>> LJJII() {
        RoomContext roomContext = this.LIZJ;
        if (roomContext != null) {
            return roomContext.jn1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null) {
            return roomContextLIZ.jn1();
        }
        return null;
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1162704Zy<RoomRankMessage> LJJIII() {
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
        return roomContextLIZ.rl1();
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1162704Zy<Boolean> LJJIIJ() {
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
        return roomContextLIZ.Pl1();
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1702406ep<ViewModel> LJJIIJZLJL() {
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
        return roomContextLIZ.gl1();
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1162204Zt<Boolean> LJJIL() {
        RoomContext roomContext = this.LIZJ;
        if (roomContext != null) {
            return roomContext.Ln1();
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null) {
            return roomContextLIZ.Ln1();
        }
        return null;
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1162204Zt<Map<String, String>> k5() {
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
        return roomContextLIZ.Wl1();
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1162704Zy<Pair<Long, Object>> LJIILIIL() {
        RoomContext roomContext = this.LIZJ;
        if (roomContext != null) {
            return (InterfaceC1162704Zy) roomContext.T5.LIZ(roomContext, MiddlewareRoomContext.z8[169]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null) {
            return (InterfaceC1162704Zy) roomContextLIZ.T5.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[169]);
        }
        return null;
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1702406ep<ViewModel> LJIILLIIL() {
        RoomContext roomContext = this.LIZJ;
        if (roomContext != null) {
            return (InterfaceC1702406ep) roomContext.H4.LIZ(roomContext, MiddlewareRoomContext.z8[102]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null) {
            return (InterfaceC1702406ep) roomContextLIZ.H4.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[102]);
        }
        return null;
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1162204Zt<Boolean> LJIJ() {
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
        return (InterfaceC1162204Zt) roomContextLIZ.I7.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[259]);
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1702406ep<Object> LJIJJ() {
        RoomContext roomContext = this.LIZJ;
        if (roomContext != null) {
            return (InterfaceC1702406ep) roomContext.V5.LIZ(roomContext, MiddlewareRoomContext.z8[171]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null) {
            return (InterfaceC1702406ep) roomContextLIZ.V5.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[171]);
        }
        return null;
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1162704Zy<Boolean> LJJI() {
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
        return (InterfaceC1162704Zy) roomContextLIZ.H0.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[42]);
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1162704Zy<Boolean> LJJIIZ() {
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
        return (InterfaceC1162704Zy) roomContextLIZ.Z.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[41]);
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1162704Zy<Pair<Long, Object>> LJJIIZI() {
        RoomContext roomContext = this.LIZJ;
        if (roomContext != null) {
            return (InterfaceC1162704Zy) roomContext.S5.LIZ(roomContext, MiddlewareRoomContext.z8[168]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null) {
            return (InterfaceC1162704Zy) roomContextLIZ.S5.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[168]);
        }
        return null;
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1162704Zy<Float> LJJIJIIJIL() {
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
        return (InterfaceC1162704Zy) roomContextLIZ.K7.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[261]);
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1162704Zy<Boolean> LJJIJL() {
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
        return (InterfaceC1162704Zy) roomContextLIZ.J7.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[260]);
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1162704Zy<Pair<Long, Object>> LJJIZ() {
        RoomContext roomContext = this.LIZJ;
        if (roomContext != null) {
            return (InterfaceC1162704Zy) roomContext.R5.LIZ(roomContext, MiddlewareRoomContext.z8[167]);
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.LIZ;
        long j = this.LIZIZ;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null) {
            return (InterfaceC1162704Zy) roomContextLIZ.R5.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[167]);
        }
        return null;
    }

    @Override // X.InterfaceC1613830rzO
    public final InterfaceC1162204Zt<Boolean> LLLII() {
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
        return (InterfaceC1162204Zt) roomContextLIZ.F7.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[256]);
    }

    @Override // X.InterfaceC1613830rzO
    public final boolean canUseTemplate() {
        ITemplateContext value;
        RoomContext roomContextLIZ = this.LIZJ;
        if (roomContextLIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZ == null) {
                return false;
            }
        }
        InterfaceC1162704Zy<ITemplateContext> interfaceC1162704ZyXm1 = roomContextLIZ.Xm1();
        if (interfaceC1162704ZyXm1 != null && (value = interfaceC1162704ZyXm1.getValue()) != null) {
            return value.canUseTemplate();
        }
        return false;
    }

    @Override // X.InterfaceC1613830rzO
    public final boolean i5() {
        RoomContext roomContextLIZ = this.LIZJ;
        if (roomContextLIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZ == null) {
                return false;
            }
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKn1 = roomContextLIZ.kn1();
        if (interfaceC1162204ZtKn1 != null) {
            return interfaceC1162204ZtKn1.getValue().booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC1613830rzO
    public final boolean LJIL(DataCenter dataCenter) {
        return VrUtils.LJIILL();
    }

    @Override // X.InterfaceC1613830rzO
    public final boolean isInVrLandscape(DataCenter dataCenter) {
        return VrUtils.LJIILLIIL(dataCenter, false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C07H5(C1627510sLS dataContext) {
        this(0L, null);
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.LIZJ = (RoomContext) dataContext;
    }

    @Override // X.InterfaceC1613830rzO
    public final String LJJIFFI(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return RoomParamsUtils.getLiveActivityParams(dataCenter);
    }

    @Override // X.InterfaceC1613830rzO
    public final boolean LJJIJLIJ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return VSMediaUIConfigHelper.LIZJ(dataCenter);
    }

    @Override // X.InterfaceC1613830rzO
    public final boolean isMergeVSMediaRoom(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || !liveService.isMergeVSMediaRoom(room)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1613830rzO
    public final void LIZ(long j) {
        Object obj;
        IBroadcastService iBroadcastService;
        DataCenter dataCenter = this.LIZ;
        if (dataCenter != null) {
            obj = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, Boolean.TRUE) && (iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)) != null) {
            iBroadcastService.updateGameMsgViewUserCount(Long.valueOf(j));
        }
    }

    @Override // X.InterfaceC1613830rzO
    public final boolean canTemplateElementLoad(String funcId) {
        ITemplateContext value;
        Intrinsics.checkNotNullParameter(funcId, "funcId");
        RoomContext roomContextLIZ = this.LIZJ;
        if (roomContextLIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZ == null) {
                return false;
            }
        }
        InterfaceC1162704Zy<ITemplateContext> interfaceC1162704ZyXm1 = roomContextLIZ.Xm1();
        if (interfaceC1162704ZyXm1 != null && (value = interfaceC1162704ZyXm1.getValue()) != null) {
            return value.canTemplateElementLoad(funcId);
        }
        return false;
    }

    @Override // X.InterfaceC1613830rzO
    public final void LJIILL(Dialog dialog, boolean z) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ILiveRenQiBaoService iLiveRenQiBaoService = (ILiveRenQiBaoService) ServiceManager.getService(ILiveRenQiBaoService.class);
        if (iLiveRenQiBaoService != null) {
            iLiveRenQiBaoService.showDialogContent(dialog, !z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0050 A[PHI: r0
      0x0050: PHI (r0v13 com.bytedance.android.livesdk.chatroom.RoomContext) = (r0v12 com.bytedance.android.livesdk.chatroom.RoomContext), (r0v15 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:19:0x0043, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0057 A[PHI: r0
      0x0057: PHI (r0v9 com.bytedance.android.livesdk.chatroom.RoomContext) = (r0v8 com.bytedance.android.livesdk.chatroom.RoomContext), (r0v17 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:14:0x0031, B:16:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c A[PHI: r0
      0x005c: PHI (r0v5 com.bytedance.android.livesdk.chatroom.RoomContext) = (r0v4 com.bytedance.android.livesdk.chatroom.RoomContext), (r0v20 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:9:0x001f, B:11:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C07H5(long r3, com.bytedance.ies.sdk.widgets.DataCenter r5) {
        /*
            r2 = this;
            r2.<init>()
            r2.LIZ = r5
            r2.LIZIZ = r3
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r2.LIZJ
            if (r0 != 0) goto L14
            X.04YG r0 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r0.getClass()
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZ(r3, r5)
        L14:
            r1 = 0
            if (r0 == 0) goto L61
            X.04Zy r0 = r0.j50()
        L1b:
            r2.LIZLLL = r0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r2.LIZJ
            if (r0 != 0) goto L5c
            X.04YG r0 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r0.getClass()
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZ(r3, r5)
            if (r0 != 0) goto L5c
            r0 = r1
        L2d:
            r2.LJ = r0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r2.LIZJ
            if (r0 != 0) goto L57
            X.04YG r0 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r0.getClass()
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZ(r3, r5)
            if (r0 != 0) goto L57
            r0 = r1
        L3f:
            r2.LJFF = r0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r2.LIZJ
            if (r0 != 0) goto L50
            X.04YG r0 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r0.getClass()
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZ(r3, r5)
            if (r0 == 0) goto L54
        L50:
            X.06ep r1 = r0.Nm1()
        L54:
            r2.LJI = r1
            return
        L57:
            X.06eo r0 = r0.Hl1()
            goto L3f
        L5c:
            X.06ep r0 = r0.Om1()
            goto L2d
        L61:
            r0 = r1
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07H5.<init>(long, com.bytedance.ies.sdk.widgets.DataCenter):void");
    }

    @Override // X.InterfaceC1613830rzO
    public final void dataMapping(String enterFrom, String source, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(map, "map");
        LogValueMapUtil.dataMapping(enterFrom, source, map);
    }
}
