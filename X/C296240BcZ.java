package X;

import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0BcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C296240BcZ implements InterfaceC650460PWn {
    public final IRoom LIZ;
    public List<LinkPlayerInfo> LIZIZ;

    @Override // X.InterfaceC650460PWn
    public final List<LinkPlayerInfo> getOnlineUserList() {
        List<LinkPlayerInfo> listCastMutableElementType;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        InterfaceC314030CCo interfaceC314030CCoLIZ;
        List<ILinkPlayerInfoBridge> onlineUserList;
        Lazy lazy = KtvSettingHelper.LIZ;
        List onlineUserList2 = null;
        if (KtvUtilsKt.LJII()) {
            if (InterfaceC314030CCo.LJIIIZ != null && (interfaceC314030CCoLIZ = C313870CBy.LIZ()) != null && (onlineUserList = interfaceC314030CCoLIZ.getOnlineUserList()) != null) {
                onlineUserList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) onlineUserList);
            }
            listCastMutableElementType = KotlinTypeUtilsKt.castMutableElementType(onlineUserList2);
        } else {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null) {
                onlineUserList2 = linkUserInfoCenter.getOnlineUserList();
            }
            listCastMutableElementType = KotlinTypeUtilsKt.castMutableElementType(onlineUserList2);
        }
        this.LIZIZ = listCastMutableElementType;
        return listCastMutableElementType;
    }

    @Override // X.InterfaceC650460PWn
    public final boolean isAudienceLinkEngineOn() {
        InterfaceC314030CCo interfaceC314030CCoLIZ;
        Lazy lazy = KtvSettingHelper.LIZ;
        if (KtvUtilsKt.LJII()) {
            if (InterfaceC314030CCo.LJIIIZ != null && (interfaceC314030CCoLIZ = C313870CBy.LIZ()) != null && interfaceC314030CCoLIZ.isEngineOn()) {
                return true;
            }
            return false;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            return iInteractService.isAudienceLinkEngineOn();
        }
        return false;
    }

    public C296240BcZ(IRoom iRoom) {
        this.LIZ = iRoom;
    }
}
