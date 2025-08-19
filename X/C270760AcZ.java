package X;

import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C270760AcZ {
    public static final void LJIIIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static final boolean LJIIIIZZ() {
        return Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE);
    }

    public static final String LIZJ() {
        String functionType2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2();
        Intrinsics.checkNotNullExpressionValue(functionType2, "getFunctionType2(...)");
        return functionType2;
    }

    public static final String LIZLLL() {
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            return LJFF(value);
        }
        return "";
    }

    public static final String LJI() {
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            return "anchor";
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn()) {
            return "guest";
        }
        if (C309490Bxw.LJI()) {
            return "admin";
        }
        return "user";
    }

    public static final String LJFF(IRoom iRoom) {
        Intrinsics.checkNotNullParameter(iRoom, "<this>");
        if (KtvUtilsKt.LJJ()) {
            return "game";
        }
        if (iRoom.isLiveTypeAudio()) {
            return "voice_live";
        }
        return "video_live";
    }

    public static final String LIZ(DataCenter dataCenter) {
        int linkMode;
        Integer num;
        if (dataCenter != null && (num = (Integer) dataCenter.get("data_link_state", (String) 0)) != null) {
            linkMode = num.intValue();
        } else {
            linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        }
        if (C270180Abd.LIZ(linkMode, 8)) {
            return "radio";
        }
        return "live";
    }

    public static final String LJ(DataCenter dataCenter) {
        IRoom value;
        IRoom iRoom;
        if (dataCenter != null && (iRoom = (IRoom) dataCenter.get("data_room", (String) null)) != null) {
            return LJFF(iRoom);
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        Intrinsics.checkNotNullParameter(interfaceC1591810rPsLJIIJ, "<this>");
        InterfaceC1162204Zt<IRoom> room = interfaceC1591810rPsLJIIJ.getRoom();
        if (room != null && (value = room.getValue()) != null) {
            return LJFF(value);
        }
        return "";
    }

    public static final String LJII(InterfaceC1591810rPs interfaceC1591810rPs) {
        Intrinsics.checkNotNullParameter(interfaceC1591810rPs, "<this>");
        if (Intrinsics.areEqual(interfaceC1591810rPs.isAnchor(), Boolean.TRUE)) {
            return "anchor";
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn()) {
            return "guest";
        }
        return "user";
    }

    public static final String LIZIZ(DataCenter dataCenter) {
        int linkMode;
        Integer num;
        if (dataCenter != null && (num = (Integer) dataCenter.get("data_link_state", (String) 0)) != null) {
            linkMode = num.intValue();
        } else {
            linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        }
        if (linkMode == 0) {
            return "";
        }
        if (C270180Abd.LIZ(linkMode, 64)) {
            return "anchor";
        }
        if (!C270180Abd.LIZ(linkMode, 2) && !C270180Abd.LIZ(linkMode, 8) && !C270180Abd.LIZ(linkMode, 32)) {
            if (!C270180Abd.LIZ(linkMode, 4)) {
                return "";
            }
            int matchType = ((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().getMatchType();
            if (matchType != 0) {
                if (matchType != 1) {
                    return "";
                }
                return "random_pk";
            }
            return "invite_pk";
        }
        return "audience";
    }
}
