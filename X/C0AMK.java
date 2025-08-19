package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.plantform.model.LinkMicQuickInteract;
import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo_BattleResult__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AMK, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AMK {
    public static InterfaceC21248117ym LIZIZ() {
        return GuestBattleInfo_BattleResult__ProtoDecoder.META;
    }

    public static GuestBattleInfo.BattleResult LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        GuestBattleInfo.BattleResult battleResult = new GuestBattleInfo.BattleResult();
        ((ReflectiveFlexDataNode) battleResult.getDataNode()).setupFieldValueMapFrom(dataNode);
        GuestBattleInfo_BattleResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GuestBattleInfo_BattleResult__ProtoDecoder.meta_guest_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            battleResult.guestId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GuestBattleInfo_BattleResult__ProtoDecoder.meta_guest_open_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            battleResult.guestOpenId = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GuestBattleInfo_BattleResult__ProtoDecoder.meta_guest_id_str;
        if (dataNode.contains(interfaceC21252217zR3)) {
            battleResult.guestIdStr = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GuestBattleInfo_BattleResult__ProtoDecoder.meta_guest_open_id_str;
        if (dataNode.contains(interfaceC21252217zR4)) {
            battleResult.guestOpenIdStr = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = GuestBattleInfo_BattleResult__ProtoDecoder.meta_score;
        if (dataNode.contains(interfaceC21252217zR5)) {
            battleResult.score = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = GuestBattleInfo_BattleResult__ProtoDecoder.meta_score_fuzzy;
        if (dataNode.contains(interfaceC21252217zR6)) {
            battleResult.scoreFuzzy = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = GuestBattleInfo_BattleResult__ProtoDecoder.meta_contributors;
        if (dataNode.contains(interfaceC21252217zR7)) {
            battleResult.contributors = (GuestBattleInfo.GuestBattleContributors) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = GuestBattleInfo_BattleResult__ProtoDecoder.meta_rank;
        if (dataNode.contains(interfaceC21252217zR8)) {
            battleResult.rank = ((Long) dataNode.get(interfaceC21252217zR8)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = GuestBattleInfo_BattleResult__ProtoDecoder.meta_quick_interact;
        if (dataNode.contains(interfaceC21252217zR9)) {
            battleResult.quickInteract = (LinkMicQuickInteract) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = GuestBattleInfo_BattleResult__ProtoDecoder.meta_crown_info;
        if (dataNode.contains(interfaceC21252217zR10)) {
            battleResult.crownInfo = (GuestBattleInfo.GuestBattleUserGradeInfo) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = GuestBattleInfo_BattleResult__ProtoDecoder.meta_nickname;
        if (dataNode.contains(interfaceC21252217zR11)) {
            battleResult.nickName = (String) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = GuestBattleInfo_BattleResult__ProtoDecoder.meta_score_num;
        if (dataNode.contains(interfaceC21252217zR12)) {
            battleResult.scoreNum = ((Long) dataNode.get(interfaceC21252217zR12)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR13 = GuestBattleInfo_BattleResult__ProtoDecoder.meta_role;
        if (dataNode.contains(interfaceC21252217zR13)) {
            battleResult.role = ((Integer) dataNode.get(interfaceC21252217zR13)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR14 = GuestBattleInfo_BattleResult__ProtoDecoder.meta_force_play;
        if (dataNode.contains(interfaceC21252217zR14)) {
            battleResult.forcePlay = ((Boolean) dataNode.get(interfaceC21252217zR14)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR15 = GuestBattleInfo_BattleResult__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR15)) {
            battleResult.user = (User) dataNode.get(interfaceC21252217zR15);
        }
        InterfaceC21252217zR interfaceC21252217zR16 = GuestBattleInfo_BattleResult__ProtoDecoder.meta_title_sponsor;
        if (dataNode.contains(interfaceC21252217zR16)) {
            battleResult.titleSponsor = (User) dataNode.get(interfaceC21252217zR16);
        }
        InterfaceC21252217zR interfaceC21252217zR17 = GuestBattleInfo_BattleResult__ProtoDecoder.meta_bonus_info;
        if (dataNode.contains(interfaceC21252217zR17)) {
            battleResult.bonusInfo = (GuestBattleInfo.BattleBonusInfo) dataNode.get(interfaceC21252217zR17);
        }
        return battleResult;
    }
}
