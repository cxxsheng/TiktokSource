package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ContainerType;
import com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r1Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576730r1Y {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(String currentUserId, String toUser) {
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService == null) {
            return false;
        }
        long jHasSecretChatChannel = iInteractivityInjectService.hasSecretChatChannel(currentUserId, toUser);
        if (jHasSecretChatChannel <= 0 || !iInteractivityInjectService.trySwitchToChannel(jHasSecretChatChannel)) {
            return false;
        }
        C1575390qzO c1575390qzO = new C1575390qzO();
        c1575390qzO.LIZLLL = false;
        c1575390qzO.LJIIL = 1;
        c1575390qzO.LJIILIIL = jHasSecretChatChannel;
        c1575390qzO.LJIIJJI = OpenInputSource.ChatChannel;
        RxBus.LIZJ().LIZ(c1575390qzO);
        return true;
    }

    @JvmStatic
    public static final boolean LIZIZ(DataCenter dataCenter, RoomContext roomContext) {
        ContainerType containerType;
        boolean z;
        boolean zBooleanValue;
        InterfaceC1702406ep<InterfaceC1579360r5n> interfaceC1702406epQF0;
        InterfaceC1579360r5n value;
        InterfaceC1162204Zt<C1578920r55> state;
        C1578920r55 value2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQ71;
        Long l;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ;
        InterfaceC1702406ep<InterfaceC1579360r5n> interfaceC1702406epW60;
        InterfaceC1579360r5n value3;
        InterfaceC1162204Zt<C1578920r55> state2;
        C1578920r55 value4;
        InterfaceC1591810rPs roomDataContext;
        Boolean boolLJJJJZI;
        IInteractivityInjectService iInteractivityInjectService;
        InterfaceC1591810rPs roomDataContext2;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyU9;
        PadOrientation value5 = null;
        if (PadConfigUtils.LIZJ() && (iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)) != null && iInteractivityInjectService.isInMultiTabMode(roomContext)) {
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null && (roomDataContext2 = iRoomContextService.getRoomDataContext(dataCenter, 0L)) != null && (interfaceC1162704ZyU9 = roomDataContext2.U9()) != null) {
                value5 = interfaceC1162704ZyU9.getValue();
            }
            if (value5 == PadOrientation.PORTRAIT) {
                containerType = ContainerType.MultiTab;
            } else {
                containerType = ContainerType.PublicScreen;
            }
        } else {
            IInteractivityInjectService iInteractivityInjectService2 = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
            if (iInteractivityInjectService2 != null && iInteractivityInjectService2.isInMultiTabMode(roomContext)) {
                containerType = ContainerType.MultiTab;
            } else {
                containerType = ContainerType.PublicScreen;
            }
        }
        if (containerType == ContainerType.MultiTab) {
            z = true;
        } else {
            z = false;
        }
        IRoomContextService iRoomContextService2 = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService2 != null && (roomDataContext = iRoomContextService2.getRoomDataContext(dataCenter, 0L)) != null && (boolLJJJJZI = roomDataContext.LJJJJZI()) != null) {
            zBooleanValue = boolLJJJJZI.booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (z) {
            if (zBooleanValue) {
                if (dataCenter == null || (l = (Long) dataCenter.get("multi_selected_tab_id", (String) 0L)) == null || l.longValue() != 10 || (interfaceC1583400rCJLIZ = C1674706aM.LIZ(dataCenter, roomContext)) == null || (interfaceC1702406epW60 = interfaceC1583400rCJLIZ.W60()) == null || (value3 = interfaceC1702406epW60.getValue()) == null || (state2 = value3.getState()) == null || (value4 = state2.getValue()) == null || !C1576740r1Z.LIZ(value4)) {
                    return false;
                }
                return true;
            }
        } else if (zBooleanValue) {
            InterfaceC1583400rCJ interfaceC1583400rCJLIZ2 = C1674706aM.LIZ(dataCenter, roomContext);
            if (interfaceC1583400rCJLIZ2 == null || (interfaceC1702406epQF0 = interfaceC1583400rCJLIZ2.QF0()) == null || (value = interfaceC1702406epQF0.getValue()) == null || (state = value.getState()) == null || (value2 = state.getValue()) == null) {
                return false;
            }
            return C1576740r1Z.LIZ(value2);
        }
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ3 = C1674706aM.LIZ(dataCenter, roomContext);
        if (interfaceC1583400rCJLIZ3 == null || (interfaceC1162204ZtQ71 = interfaceC1583400rCJLIZ3.q71()) == null) {
            return false;
        }
        return interfaceC1162204ZtQ71.getValue().booleanValue();
    }

    public static void LIZJ(IBaseUser user, OpenInputSource source, Long l, int i) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(source, "source");
        RxBus rxBusLIZJ = RxBus.LIZJ();
        C1575390qzO c1575390qzO = new C1575390qzO(0, false, source);
        c1575390qzO.LJIIIZ = user;
        if (l != null) {
            c1575390qzO.LJIIJ = l.longValue();
        }
        c1575390qzO.LJII = i;
        rxBusLIZJ.LIZ(c1575390qzO);
    }
}
