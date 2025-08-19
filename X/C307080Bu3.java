package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bu3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307080Bu3 {
    public final boolean LIZ;
    public boolean LIZIZ;
    public List<? extends ILinkPlayerInfoBridge> LIZJ = new ArrayList();
    public boolean LIZLLL;

    public final void LIZJ() {
        LinkUserInfoCenterV2 linkUserInfoCenterV2;
        if (!this.LIZIZ) {
            boolean z = true;
            this.LIZIZ = true;
            ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
            if (!(linkUserInfoCenter instanceof LinkUserInfoCenterV2) || (linkUserInfoCenterV2 = (LinkUserInfoCenterV2) linkUserInfoCenter) == null || linkUserInfoCenterV2.R().booleanValue()) {
                z = false;
            }
            if (!LIZ() && !this.LIZ && z && !this.LIZLLL) {
                LIZIZ();
                this.LIZLLL = z;
            }
        }
    }

    public final boolean LIZ() {
        String idString;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : this.LIZJ) {
            if (iLinkPlayerInfoBridge.getUser() != null) {
                IBaseUser user = iLinkPlayerInfoBridge.getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(idString, currentUserIdStr)) {
                    return !iLinkPlayerInfoBridge.isSelfPreOn();
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ() {
        String str;
        Integer numLJI = C309430Bxq.LJI();
        IRoom value = null;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        }
        if (C668340Q3h.LJIIIIZZ(numLJI, 0, value)) {
            return;
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        HashMap map = new HashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        if (interfaceC1591810rPsLJIIJ != null) {
            if (this.LIZ) {
                str = "anchor";
            } else {
                Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
                if (num != null && num.intValue() == 0) {
                    str = "user";
                } else {
                    str = "guest";
                }
            }
            map.put("user_type", str);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_rechargeable_seat_show", map, IRoom.class, C274780Aj3.class);
    }

    public C307080Bu3(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
