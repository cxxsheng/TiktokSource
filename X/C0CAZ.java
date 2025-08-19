package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.floatwindow.applywindow.LinkmicApplyFloatWindowManager;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CAZ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CAZ implements C04NE {
    public final boolean LIZ() {
        String str = LinkmicOnlineFloatWindowManager.W;
        return C04OI.LIZ().LLIIII();
    }

    public final void LIZIZ(DataCenter dataCenter) {
        C315470CIc c315470CIc = LinkmicApplyFloatWindowManager.y;
        C271020Acz.LIZ().k = dataCenter;
        String str = LinkmicOnlineFloatWindowManager.W;
        C04OI.LIZ().LLLLLJIL(dataCenter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(boolean z) {
        IRoom value;
        int iIntValue;
        String functionType2;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        List onlineUserList;
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room == null || (value = room.getValue()) == null) {
            value = null;
        }
        String str = c0c58LJIIL.LJFF;
        if (value != null && str != null) {
            List arrayList = new ArrayList();
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null) {
                arrayList = onlineUserList;
            }
            if (C309430Bxq.LJI() != null) {
                Integer numLJI = C309430Bxq.LJI();
                Intrinsics.checkNotNull(numLJI);
                iIntValue = numLJI.intValue();
            } else {
                iIntValue = 0;
            }
            HashMap<String, String> map = new HashMap<>();
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            Intrinsics.checkNotNull(filter, "null cannot be cast to non-null type com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter");
            map.put("enter_from_merge", Mob.CC.getValue("enter_from_merge", filter));
            map.put("enter_method", Mob.CC.getValue("enter_method", filter));
            map.put("action_type", Mob.CC.getValue("action_type", filter));
            String str2 = LinkmicOnlineFloatWindowManager.W;
            LinkmicOnlineFloatWindowManager linkmicOnlineFloatWindowManagerLIZ = C04OI.LIZ();
            Intrinsics.checkNotNull(c0c58LJIIL);
            int iLJIILL = TalkRoomLogUtils.LJIILL();
            IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService2 == null || (functionType2 = iInteractService2.getFunctionType2()) == null) {
                functionType2 = "";
            }
            linkmicOnlineFloatWindowManagerLIZ.LLZLLLL(value, c0c58LJIIL, arrayList, iLJIILL, iIntValue, functionType2, map, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(boolean z) {
        IRoom value;
        int iIntValue;
        String functionType2;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        List onlineUserList;
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room == null || (value = room.getValue()) == null) {
            value = null;
        }
        String str = c0c58LJIIL.LJFF;
        if (value != null && str != null) {
            IKtvService iKtvService = (IKtvService) ServiceManager.LJIIJ(IKtvService.class);
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
            iKtvService.isUserSelectMusic(currentUserIdStr);
            List arrayList = new ArrayList();
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null) {
                arrayList = onlineUserList;
            }
            if (C309430Bxq.LJI() != null) {
                Integer numLJI = C309430Bxq.LJI();
                Intrinsics.checkNotNull(numLJI);
                iIntValue = numLJI.intValue();
            } else {
                iIntValue = 0;
            }
            C0CBT c0cbtLIZ = new C0CAY().LIZ();
            InterfaceC309940Byf.o2.getClass();
            if (C312800C7v.LIZ() != null) {
                InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                Intrinsics.checkNotNull(interfaceC309940ByfLIZ);
                InterfaceC313370CAa linkmicReturnRoomParams = interfaceC309940ByfLIZ.getLinkmicReturnRoomParams();
                Intrinsics.checkNotNull(linkmicReturnRoomParams, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.floatwindow.LinkmicReturnRoomParams");
                c0cbtLIZ = (C0CBT) linkmicReturnRoomParams;
            } else {
                IVoiceChatGuestService.Companion.getClass();
                if (C313820CBt.LIZ() != null) {
                    IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
                    Intrinsics.checkNotNull(iVoiceChatGuestServiceLIZ);
                    c0cbtLIZ = iVoiceChatGuestServiceLIZ.getLinkmicReturnRoomParams();
                } else {
                    InterfaceC313370CAa linkmicReturnRoomParams2 = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getLinkmicReturnRoomParams();
                    if (linkmicReturnRoomParams2 != null) {
                        c0cbtLIZ = (C0CBT) linkmicReturnRoomParams2;
                    }
                }
            }
            HashMap map = new HashMap();
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            Intrinsics.checkNotNull(filter, "null cannot be cast to non-null type com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter");
            map.put("enter_from_merge", Mob.CC.getValue("enter_from_merge", filter));
            map.put("enter_method", Mob.CC.getValue("enter_method", filter));
            map.put("action_type", Mob.CC.getValue("action_type", filter));
            C315470CIc c315470CIc = LinkmicApplyFloatWindowManager.y;
            LinkmicApplyFloatWindowManager linkmicApplyFloatWindowManagerLIZ = C271020Acz.LIZ();
            int iLJIILL = TalkRoomLogUtils.LJIILL();
            IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService2 == null || (functionType2 = iInteractService2.getFunctionType2()) == null) {
                functionType2 = "";
            }
            linkmicApplyFloatWindowManagerLIZ.LJIILLIIL(value, arrayList, iLJIILL, iIntValue, functionType2, c0cbtLIZ, map, z);
        }
    }
}
