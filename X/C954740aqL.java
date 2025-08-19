package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.revlink.api.ILinkService;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aqL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954740aqL {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(String targetUid) {
        String strLJJJJZ;
        InterfaceC954730aqK iMediaLinkOutService;
        InterfaceC954770aqO iBroadcastService;
        InterfaceC953630aoY iPkAudienceLinkOutServiceProxy;
        List<IBaseUser> groupMemberList;
        List<ILinkPlayerInfoBridge> listLJIIJJI;
        String idString;
        IBaseUser user;
        List<ILinkPlayerInfoBridge> listLJIIL;
        Object next;
        String idString2;
        IBaseUser user2;
        C1484600ocx pkLinkUserInfoCenter;
        Intrinsics.checkNotNullParameter(targetUid, "targetUid");
        InterfaceC1460850o0e revenueLinkDataHolder = ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).getRevenueLinkDataHolder();
        if (revenueLinkDataHolder != null) {
            strLJJJJZ = revenueLinkDataHolder.LJJJJZ();
        } else {
            strLJJJJZ = null;
        }
        if (Intrinsics.areEqual(strLJJJJZ, targetUid) || C0BZY.LIZJ().getMultiAnchorOutService().LIZ(targetUid) || (((iMediaLinkOutService = C0BZY.LIZJ().getIMediaLinkOutService()) != null && iMediaLinkOutService.isUserInMediaLink(targetUid)) || (((iBroadcastService = C0BZY.LIZJ().getIBroadcastService()) != null && iBroadcastService.isUserInAnchorLink(targetUid)) || ((iPkAudienceLinkOutServiceProxy = C0BZY.LIZJ().getIPkAudienceLinkOutServiceProxy()) != null && (pkLinkUserInfoCenter = iPkAudienceLinkOutServiceProxy.getPkLinkUserInfoCenter()) != null && pkLinkUserInfoCenter.LJIIJ(targetUid))))) {
            ALogger.i("UserTypeUtil", "target is link anchor");
            return true;
        }
        C1458150nwI linkUserInfoCenter = C0BZY.LIZJ().getIInteractService().getLinkUserInfoCenter();
        if (linkUserInfoCenter != null && (listLJIIL = linkUserInfoCenter.LJIIL()) != null) {
            Iterator<T> it = listLJIIL.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) next;
                    if (iLinkPlayerInfoBridge != null && (user2 = iLinkPlayerInfoBridge.getUser()) != null) {
                        idString2 = user2.getIdString();
                    } else {
                        idString2 = null;
                    }
                    if (Intrinsics.areEqual(idString2, targetUid)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = (ILinkPlayerInfoBridge) next;
            if (iLinkPlayerInfoBridge2 != null && iLinkPlayerInfoBridge2.getLinkStatus() == 2) {
                ALogger.i("UserTypeUtil", "target is link audience");
                return true;
            }
        }
        C1458150nwI linkUserInfoCenter2 = C0BZY.LIZJ().getIInteractService().getLinkUserInfoCenter();
        if (linkUserInfoCenter2 != null && (listLJIIJJI = linkUserInfoCenter2.LJIIJJI()) != null) {
            Iterator<T> it2 = listLJIIJJI.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge3 = (ILinkPlayerInfoBridge) next2;
                if (iLinkPlayerInfoBridge3 != null && (user = iLinkPlayerInfoBridge3.getUser()) != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(idString, targetUid)) {
                    if (next2 != null) {
                        ALogger.i("UserTypeUtil", "target is link audience by cross room");
                        return true;
                    }
                }
            }
        }
        if (new SettingKey<Boolean>() { // from class: X.07zm
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && (groupMemberList = ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).getGroupMemberList()) != null) {
            Iterator<T> it3 = groupMemberList.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next3 = it3.next();
                if (Intrinsics.areEqual(((IBaseUserBase) next3).getIdString(), targetUid)) {
                    if (next3 != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static String LIZ(String selfUid, String targetUid, String anchorId) {
        Intrinsics.checkNotNullParameter(selfUid, "selfUid");
        Intrinsics.checkNotNullParameter(targetUid, "targetUid");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        if (Intrinsics.areEqual(selfUid, anchorId)) {
            if (Intrinsics.areEqual(targetUid, anchorId)) {
                return "anchor_c_self";
            }
            if (LIZIZ(targetUid)) {
                return "anchor_c_guest";
            }
            return "anchor_c_audience";
        }
        if (Intrinsics.areEqual(targetUid, anchorId)) {
            return "audience_c_anchor";
        }
        if (Intrinsics.areEqual(targetUid, selfUid)) {
            return "audience_c_self";
        }
        if (LIZIZ(targetUid)) {
            return "audience_c_guest";
        }
        return "audience_c_audience";
    }
}
