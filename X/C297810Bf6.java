package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.multilink.base.model.IPositionItem;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bf6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C297810Bf6 {
    public static final ArrayList<IPositionItem> LIZ = new ArrayList<>();

    public static boolean LIZJ() {
        Integer numLJI;
        if (C309430Bxq.LJ() == 8 && (numLJI = C309430Bxq.LJI()) != null && numLJI.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZ() {
        String ownerUserIdString;
        IRoom value;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        return Intrinsics.areEqual(currentUserIdStr, ownerUserIdString);
    }

    public static boolean LIZLLL() {
        Iterable onlineUserList;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null) {
            onlineUserList = linkUserInfoCenter.getOnlineUserList();
        } else {
            onlineUserList = null;
        }
        if (onlineUserList == null) {
            return false;
        }
        Iterator it = onlineUserList.iterator();
        while (it.hasNext()) {
            if (((ILinkPlayerInfoBridge) it.next()).isEnlarged()) {
                return true;
            }
        }
        return false;
    }

    public static boolean LJ() {
        Integer numLJI;
        Integer numLJI2;
        if (C309430Bxq.LJIILLIIL()) {
            return true;
        }
        TeamFightContext.j.getClass();
        if (!C306630BtK.LJIIIIZZ() || C308510BwM.LJI(null)) {
            C306480Bt5.h.getClass();
            InterfaceC308290Bw0 interfaceC308290Bw0LIZJ = C306470Bt4.LIZJ();
            if ((interfaceC308290Bw0LIZJ == null || !interfaceC308290Bw0LIZJ.LLLLIL()) && (((numLJI = C309430Bxq.LJI()) == null || numLJI.intValue() != 7) && ((numLJI2 = C309430Bxq.LJI()) == null || numLJI2.intValue() != 2))) {
                Integer numLJI3 = C309430Bxq.LJI();
                if (numLJI3 != null && numLJI3.intValue() == 25) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public static boolean LJII() {
        List<Integer> list;
        Integer numLJI;
        Integer numLJI2;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            list = c0c5mLJJIII.LIZIZ;
        } else {
            list = null;
        }
        boolean zHaveDynamicLayoutPlayMode = LinkMicPlayMode.haveDynamicLayoutPlayMode(list);
        if (C309430Bxq.LJ() != 5 || (numLJI2 = C309430Bxq.LJI()) == null || numLJI2.intValue() != 22) {
            if (C309430Bxq.LJ() == 12 && (numLJI = C309430Bxq.LJI()) != null && numLJI.intValue() == 5 && !zHaveDynamicLayoutPlayMode) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LJFF() {
        int iIntValue;
        Integer numLJI;
        Integer numLJI2;
        Integer numLJI3;
        Integer numLJI4;
        C315230CHe c315230CHe = C0C3A.LIZ;
        Integer numValueOf = Integer.valueOf(C309430Bxq.LJ());
        Integer numLJI5 = C309430Bxq.LJI();
        if (numLJI5 != null) {
            iIntValue = numLJI5.intValue();
        } else {
            iIntValue = 0;
        }
        if (C0C3A.LJIIIIZZ(numValueOf, 0, Integer.valueOf(iIntValue))) {
            TeamFightContext.j.getClass();
            if (!C306630BtK.LJIIIIZZ() || C308510BwM.LJI(null)) {
                C306480Bt5.h.getClass();
                InterfaceC308290Bw0 interfaceC308290Bw0LIZJ = C306470Bt4.LIZJ();
                if (interfaceC308290Bw0LIZJ == null || !interfaceC308290Bw0LIZJ.LLLLIL()) {
                    return false;
                }
            }
            return true;
        }
        if (C309430Bxq.LJIILLIIL()) {
            return true;
        }
        TeamFightContext.j.getClass();
        if (!C306630BtK.LJIIIIZZ() || C308510BwM.LJI(null)) {
            C306480Bt5.h.getClass();
            InterfaceC308290Bw0 interfaceC308290Bw0LIZJ2 = C306470Bt4.LIZJ();
            if ((interfaceC308290Bw0LIZJ2 == null || !interfaceC308290Bw0LIZJ2.LLLLIL()) && (((numLJI = C309430Bxq.LJI()) == null || numLJI.intValue() != 7) && (((numLJI2 = C309430Bxq.LJI()) == null || numLJI2.intValue() != 2) && (((numLJI3 = C309430Bxq.LJI()) == null || numLJI3.intValue() != 24) && ((numLJI4 = C309430Bxq.LJI()) == null || numLJI4.intValue() != 25))))) {
                return false;
            }
        }
        return true;
    }

    public static boolean LJI(String str) {
        String ownerUserIdString;
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        return Intrinsics.areEqual(str, ownerUserIdString);
    }

    public static boolean LIZIZ(int i) {
        Iterable onlineUserList;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null) {
            onlineUserList = linkUserInfoCenter.getOnlineUserList();
        } else {
            onlineUserList = null;
        }
        if (onlineUserList == null) {
            return true;
        }
        Iterator it = onlineUserList.iterator();
        while (it.hasNext()) {
            if (((ILinkPlayerInfoBridge) it.next()).getUserPosition() == i) {
                return false;
            }
        }
        return true;
    }
}
