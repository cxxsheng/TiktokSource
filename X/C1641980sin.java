package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.business.sendGift.GiftTransaction;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.SendGiftService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sin, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641980sin {
    public static final InterfaceC21110517ca LIZ = C21201317rE.LIZJ();
    public static boolean LIZIZ = ((Boolean) C1646450sq0.LJIILIIL.getValue(null, C1646450sq0.LIZ[12])).booleanValue();

    public static final ReceiverType LIZLLL() {
        Object objLJFF;
        ReceiverType receiverTypeLIZ;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1647440srb.class);
        } else {
            objLJFF = null;
        }
        C1647440srb c1647440srb = (C1647440srb) objLJFF;
        if (c1647440srb == null || (receiverTypeLIZ = c1647440srb.LIZ()) == null) {
            return ReceiverType.Anchor;
        }
        return receiverTypeLIZ;
    }

    public static final boolean LJII() {
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            return interfaceC1642330sjM.isAnchor();
        }
        return false;
    }

    public static final boolean LJIIJ() {
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            return interfaceC1642330sjM.LJJJJZI();
        }
        return true;
    }

    public static final Map<String, InterfaceC1645360soF> LJFF() {
        Object objLJFF;
        Map<String, InterfaceC1645360soF> map;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, SendGiftService.class);
        } else {
            objLJFF = null;
        }
        SendGiftService sendGiftService = (SendGiftService) objLJFF;
        if (sendGiftService == null || (map = sendGiftService.f) == null) {
            return new HashMap();
        }
        return map;
    }

    public static final boolean LJI() {
        Object objLJFF;
        List<InterfaceC1645360soF> list;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, SendGiftService.class);
        } else {
            objLJFF = null;
        }
        SendGiftService sendGiftService = (SendGiftService) objLJFF;
        if (sendGiftService != null && (list = sendGiftService.g) != null) {
            return !((ArrayList) list).isEmpty();
        }
        return false;
    }

    public static final boolean LJIIIIZZ(long j) {
        AssetsService assetsService = (AssetsService) C1486800ogV.LIZ(AssetsService.class);
        IAssetsModel iAssetsModelWa = assetsService.Wa(j);
        if (iAssetsModelWa == null || iAssetsModelWa.getResourceType() == 5) {
            return true;
        }
        return assetsService.LJIILJJIL(iAssetsModelWa);
    }

    public static final boolean LJIIJJI(IBaseUser iBaseUser) {
        String idString;
        IRoom iRoomLJIIIIZZ = GiftUtilsKt.LJIIIIZZ();
        String anchorId = null;
        if (iBaseUser != null) {
            idString = iBaseUser.getIdString();
        } else {
            idString = null;
        }
        if (iRoomLJIIIIZZ != null) {
            anchorId = iRoomLJIIIIZZ.getAnchorId();
        }
        return TextUtils.equals(idString, anchorId);
    }

    public static final void LJIILIIL(C1640620sgb c1640620sgb) {
        Object objLJFF;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, SendGiftService.class);
        } else {
            objLJFF = null;
        }
        SendGiftService sendGiftService = (SendGiftService) objLJFF;
        if (sendGiftService != null) {
            sendGiftService.i = null;
            sendGiftService.j = c1640620sgb;
        }
    }

    public static final boolean LJIIIZ(DataCenter dataCenter) {
        boolean z;
        Boolean bool;
        IRoom iRoomLJIIIIZZ = GiftUtilsKt.LJIIIIZZ();
        if (iRoomLJIIIIZZ != null && iRoomLJIIIIZZ.isMediaRoom()) {
            z = true;
        } else {
            z = false;
        }
        if ((dataCenter == null || (bool = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.FALSE)) == null || !bool.booleanValue()) && C671070QDu.LIZ(LJII(), z)) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIL(IBaseUser receiver) {
        Object objLJFF;
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftReceiverRepoService.class);
        } else {
            objLJFF = null;
        }
        GiftReceiverRepoService giftReceiverRepoService = (GiftReceiverRepoService) objLJFF;
        if (giftReceiverRepoService == null || !giftReceiverRepoService.LJJI(4, receiver) || LJIIJJI(receiver)) {
            return false;
        }
        return true;
    }

    public static final GiftTransaction LJIILL(C1645340soD giftParams) {
        Object objLJFF;
        Intrinsics.checkNotNullParameter(giftParams, "giftParams");
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, SendGiftService.class);
        } else {
            objLJFF = null;
        }
        SendGiftService sendGiftService = (SendGiftService) objLJFF;
        if (sendGiftService == null) {
            return null;
        }
        return sendGiftService.LIZJ(giftParams);
    }

    public static final long LJ(IBaseUser iBaseUser) {
        IRoom room;
        Intrinsics.checkNotNullParameter(iBaseUser, "<this>");
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        Object objLJFF = null;
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.getRoom();
        } else {
            room = null;
        }
        if (LJIIJJI(iBaseUser)) {
            C17ZK.j4.getClass();
            GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
            if (giftPanelScopeLIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C14RS.class);
            }
            C14RS c14rs = (C14RS) objLJFF;
            if (c14rs != null) {
                c14rs.LIZJ("getRoomId: from anchor");
            }
            if (room != null) {
                return room.getRoomId();
            }
            return iBaseUser.getLiveRoomId();
        }
        if (iBaseUser.getLiveRoomId() > 0) {
            C17ZK.j4.getClass();
            GiftPanelScope giftPanelScopeLIZ2 = C17ZJ.LIZ();
            if (giftPanelScopeLIZ2 != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ2, C14RS.class);
            }
            C14RS c14rs2 = (C14RS) objLJFF;
            if (c14rs2 != null) {
                c14rs2.LIZJ("getRoomId: from user roomId");
            }
            return iBaseUser.getLiveRoomId();
        }
        if (!LJIIL(iBaseUser)) {
            C17ZK.j4.getClass();
            GiftPanelScope giftPanelScopeLIZ3 = C17ZJ.LIZ();
            if (giftPanelScopeLIZ3 != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ3, C14RS.class);
            }
            C14RS c14rs3 = (C14RS) objLJFF;
            if (c14rs3 != null) {
                c14rs3.LIZJ("getRoomId: not pk anchor, currentRoomId");
            }
            if (room != null) {
                return room.getRoomId();
            }
            return iBaseUser.getLiveRoomId();
        }
        return iBaseUser.getLiveRoomId();
    }

    public static final Observable<ExtraResponse<ISendGiftResult, ? extends Extra>> LJIILJJIL(C1645340soD giftParams, int i) {
        Object objLJFF;
        Observable<ExtraResponse<ISendGiftResult, ? extends Extra>> observableLJII;
        Intrinsics.checkNotNullParameter(giftParams, "giftParams");
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, SendGiftService.class);
        } else {
            objLJFF = null;
        }
        SendGiftService sendGiftService = (SendGiftService) objLJFF;
        if (sendGiftService == null || (observableLJII = sendGiftService.LJII(giftParams, i)) == null) {
            Observable<ExtraResponse<ISendGiftResult, ? extends Extra>> observableError = Observable.error(new IllegalStateException("giftContext is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        return observableLJII;
    }

    public static final boolean LIZ(String toUserId, List<? extends IBaseUser> list) {
        Object objLJFF;
        IRoom room;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        String anchorId = null;
        if (!LIZ.getSettingReadOpt()) {
            LIZIZ = ((Boolean) C1646450sq0.LJIILIIL.getValue(null, C1646450sq0.LIZ[12])).booleanValue();
        }
        if (LIZIZ) {
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1647370srU.class);
            } else {
                objLJFF = null;
            }
            C1647370srU c1647370srU = (C1647370srU) objLJFF;
            if (c1647370srU == null || !c1647370srU.LJIIIIZZ()) {
                if (list != null && (!list.isEmpty())) {
                    return false;
                }
                String idString = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                if (toUserId.length() > 0) {
                    return TextUtils.equals(idString, toUserId);
                }
                if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null) {
                    anchorId = room.getAnchorId();
                }
                return TextUtils.equals(idString, anchorId);
            }
        }
        return false;
    }

    public static boolean LIZJ(String toUserId, boolean z, String currentUserId, String str) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        if (!LIZIZ || z) {
            return false;
        }
        if (toUserId.length() > 0) {
            return TextUtils.equals(currentUserId, toUserId);
        }
        return TextUtils.equals(currentUserId, str);
    }
}
