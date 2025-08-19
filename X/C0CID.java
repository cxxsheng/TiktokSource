package X;

import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CID, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CID {
    @JvmStatic
    public static InterfaceC306530BtA LIZJ() {
        InterfaceC1702406ep<InterfaceC306530BtA> interfaceC1702406epCl1;
        InteractiveSongContext interactiveSongContextLIZIZ = LIZIZ();
        if (interactiveSongContextLIZIZ != null && (interfaceC1702406epCl1 = interactiveSongContextLIZIZ.cl1()) != null) {
            return interfaceC1702406epCl1.getValue();
        }
        return null;
    }

    @JvmStatic
    public static InteractiveSongContext LIZIZ() {
        InteractiveSongContext interactiveSongContext;
        InteractiveSongContext interactiveSongContext2;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162704Zy<IRoom> interactionDataPrepared;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("InteractiveSongContext");
        if (c1627510sLSLJFF instanceof InteractiveSongContext) {
            interactiveSongContext = (InteractiveSongContext) c1627510sLSLJFF;
        } else {
            interactiveSongContext = null;
        }
        C1627510sLS c1627510sLSLJFF2 = C183P.LJFF("InteractiveSongFeedContext");
        if (c1627510sLSLJFF2 instanceof InteractiveSongContext) {
            interactiveSongContext2 = (InteractiveSongContext) c1627510sLSLJFF2;
        } else {
            interactiveSongContext2 = null;
        }
        if (interactiveSongContext != null && !interactiveSongContext.il1().getValue().booleanValue()) {
            return interactiveSongContext;
        }
        if (interactiveSongContext2 == null || !interactiveSongContext2.il1().getValue().booleanValue() || ((roomDataContext = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(null, 0L)) != null && (interactionDataPrepared = roomDataContext.getInteractionDataPrepared()) != null && interactionDataPrepared.getValue() != null)) {
            return null;
        }
        return interactiveSongContext2;
    }

    @JvmStatic
    public static boolean LJFF() {
        InteractiveSongContext interactiveSongContextLIZIZ;
        Object value;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJl1;
        InteractiveSongContext interactiveSongContextLIZIZ2 = LIZIZ();
        if ((interactiveSongContextLIZIZ2 != null && (interfaceC1162204ZtJl1 = interactiveSongContextLIZIZ2.jl1()) != null && interfaceC1162204ZtJl1.getValue().booleanValue()) || ((interactiveSongContextLIZIZ = LIZIZ()) != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) interactiveSongContextLIZIZ.i.LIZ(interactiveSongContextLIZIZ, InteractiveSongContext.y[6])) != null && ((Boolean) interfaceC1162304Zu2.getValue()).booleanValue())) {
            return true;
        }
        InteractiveSongContext interactiveSongContextLIZIZ3 = LIZIZ();
        if (interactiveSongContextLIZIZ3 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) interactiveSongContextLIZIZ3.h.LIZ(interactiveSongContextLIZIZ3, InteractiveSongContext.y[5])) != null) {
            value = interfaceC1162304Zu.getValue();
        } else {
            value = null;
        }
        if (Intrinsics.areEqual(value, "19")) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static void LIZ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        InteractiveSongContext interactiveSongContextLIZIZ = LIZIZ();
        ConcurrentHashMap<String, C0CIO> concurrentHashMapBl1 = null;
        if (interactiveSongContextLIZIZ != null) {
            concurrentHashMapBl1 = interactiveSongContextLIZIZ.bl1();
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(userId) && concurrentHashMapBl1 != null && concurrentHashMapBl1.get(userId) == null && concurrentHashMapBl1 != null) {
            concurrentHashMapBl1.put(userId, new C0CIO(userId, 0, null, null, null, 28));
        }
    }

    public static boolean LJ(IRoom iRoom, Integer num) {
        InteractiveSongContext interactiveSongContextLIZIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        if (C302690Bmy.LJI(iRoom)) {
            if (num == null) {
                return false;
            }
            if (num.intValue() != 27 || !LJFF() || (interactiveSongContextLIZIZ = LIZIZ()) == null || (interfaceC1162204ZtFl1 = interactiveSongContextLIZIZ.fl1()) == null || !interfaceC1162204ZtFl1.getValue().booleanValue()) {
            }
            return true;
        }
        if (num == null) {
            return false;
        }
        if (num.intValue() != 30) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static void LJI(String currentPlayMode, boolean z, boolean z2) {
        boolean z3;
        C310440BzT value;
        C310440BzT value2;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJl1;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        Intrinsics.checkNotNullParameter(currentPlayMode, "currentPlayMode");
        InteractiveSongContext interactiveSongContextLIZIZ = LIZIZ();
        if (interactiveSongContextLIZIZ != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) interactiveSongContextLIZIZ.i.LIZ(interactiveSongContextLIZIZ, InteractiveSongContext.y[6])) != null) {
            interfaceC1162304Zu2.setValue(Boolean.valueOf(z));
        }
        InteractiveSongContext interactiveSongContextLIZIZ2 = LIZIZ();
        if (interactiveSongContextLIZIZ2 != null && (interfaceC1162204ZtJl1 = interactiveSongContextLIZIZ2.jl1()) != null) {
            interfaceC1162204ZtJl1.setValue(Boolean.valueOf(z2));
        }
        InteractiveSongContext interactiveSongContextLIZIZ3 = LIZIZ();
        if (interactiveSongContextLIZIZ3 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) interactiveSongContextLIZIZ3.h.LIZ(interactiveSongContextLIZIZ3, InteractiveSongContext.y[5])) != null) {
            interfaceC1162304Zu.setValue(currentPlayMode);
        }
        if (currentPlayMode.length() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ();
            if (interfaceC1702406epLJIJ != null && (value2 = interfaceC1702406epLJIJ.getValue()) != null) {
                value2.cl1(19);
                return;
            }
            return;
        }
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ2 = C309360Bxj.LJFF().LJIJ();
        if (interfaceC1702406epLJIJ2 == null || (value = interfaceC1702406epLJIJ2.getValue()) == null) {
            return;
        }
        value.Zk1(19);
    }

    public static boolean LIZLLL(C0CID c0cid, C0CI6 c0ci6, int i, boolean z, int i2) {
        InteractiveSongContext interactiveSongContextLIZIZ;
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        c0cid.getClass();
        if (C668970Q5s.LJJLI().LJI() && ((!C668970Q5s.LJJLI().LIZJ() || z || C668970Q5s.LJJLI().LIZIZ().contains(String.valueOf(i))) && c0ci6 != null && (interactiveSongContextLIZIZ = LIZIZ()) != null)) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = c0ci6.LIZ;
            if (C309430Bxq.LJIIJJI()) {
                C315640CIt c315640CIt = c0ci6.LIZJ;
                if (interactiveSongContextLIZIZ.kl1().getValue().booleanValue() && c315640CIt != null && c315640CIt.LIZJ == 1 && iLinkPlayerInfoBridge.getMLinkType() == 1) {
                    return true;
                }
            } else {
                C0CI3 c0ci3 = c0ci6.LIZIZ;
                if (iLinkPlayerInfoBridge.getMLinkType() == 1 && C0CI5.LIZLLL(c0ci6) && c0ci3 != null && c0ci3.LIZIZ != null) {
                    return true;
                }
            }
        }
        return false;
    }
}
