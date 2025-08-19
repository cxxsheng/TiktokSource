package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.model.extension.IRoomLinkExt;
import com.bytedance.android.livesdk.link.model.IAnchorBattleUserSettings;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IBattleRivalInviteButton;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.175u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210159175u {
    public static final boolean LIZ(C210148175j c210148175j, int i) {
        IRoom iRoom;
        IAnchorBattleUserSettings anchorBattleSetting;
        Map<String, Long> mapLIZ;
        Map<String, Long> mapLIZ2;
        C317130COm c317130COmUQ0;
        IRoomLinkExt iRoomLinkExt;
        IBattleRivalInviteButton inviteButton;
        String idString;
        IRoom iRoom2;
        Map<String, Long> mapLIZ3;
        Map<String, Long> mapLIZ4;
        IRoomLinkExt iRoomLinkExt2;
        IBattleRivalInviteButton inviteButton2;
        IBaseUser owner;
        String linkText;
        Intrinsics.checkNotNullParameter(c210148175j, "<this>");
        String idString2 = null;
        if (i == 1) {
            IBattleRival iBattleRival = c210148175j.LIZ;
            if (iBattleRival != null && (linkText = iBattleRival.getLinkText()) != null && linkText.length() > 0) {
                return true;
            }
            IBaseUser currentUser = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser();
            if (currentUser != null) {
                idString = currentUser.getIdString();
            } else {
                idString = null;
            }
            IRoom iRoom3 = c210148175j.LIZIZ;
            if (iRoom3 != null && (owner = iRoom3.getOwner()) != null) {
                idString2 = owner.getIdString();
            }
            if (Intrinsics.areEqual(idString, idString2)) {
                return true;
            }
            IBattleRival iBattleRival2 = c210148175j.LIZ;
            if (iBattleRival2 != null && (inviteButton2 = iBattleRival2.getInviteButton()) != null && inviteButton2.getForbidden()) {
                return true;
            }
            IBattleRival iBattleRival3 = c210148175j.LIZ;
            if (iBattleRival3 != null && C20922516nM.LIZ(iBattleRival3)) {
                IRoom iRoom4 = c210148175j.LIZIZ;
                if ((iRoom4 != null && (iRoomLinkExt2 = (IRoomLinkExt) iRoom4.castTo(IRoomLinkExt.class)) != null && iRoomLinkExt2.getLinkMicInfo() != null) || ((iRoom2 = c210148175j.LIZIZ) != null && (mapLIZ4 = C0AX5.LIZ(iRoom2)) != null && mapLIZ4.containsKey("8"))) {
                    return true;
                }
                IRoom iRoom5 = c210148175j.LIZIZ;
                if (iRoom5 != null && (mapLIZ3 = C0AX5.LIZ(iRoom5)) != null && mapLIZ3.containsKey("7")) {
                    return true;
                }
            }
        } else {
            IBattleRival iBattleRival4 = c210148175j.LIZ;
            if (iBattleRival4 != null && (inviteButton = iBattleRival4.getInviteButton()) != null && inviteButton.getForbidden()) {
                return true;
            }
            IRoom iRoom6 = c210148175j.LIZIZ;
            if ((iRoom6 != null && (iRoomLinkExt = (IRoomLinkExt) iRoom6.castTo(IRoomLinkExt.class)) != null && iRoomLinkExt.getLinkMicInfo() != null) || ((iRoom = c210148175j.LIZIZ) != null && (mapLIZ2 = C0AX5.LIZ(iRoom)) != null && mapLIZ2.containsKey("8") && (c317130COmUQ0 = ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).UQ0()) != null && c317130COmUQ0.LIZIZ())) {
                return true;
            }
            IRoom iRoom7 = c210148175j.LIZIZ;
            if (iRoom7 != null && (mapLIZ = C0AX5.LIZ(iRoom7)) != null && mapLIZ.containsKey("7")) {
                return true;
            }
            IRivalExtraInfo iRivalExtraInfo = c210148175j.LJFF;
            if (iRivalExtraInfo != null && (anchorBattleSetting = iRivalExtraInfo.getAnchorBattleSetting()) != null && !anchorBattleSetting.isTurnOn()) {
                return true;
            }
        }
        return false;
    }
}
