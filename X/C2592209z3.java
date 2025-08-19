package X;

import com.bytedance.android.live.liveinteract.model.ChorusInfo;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastInfo;
import com.bytedance.android.live.liveinteract.multiscene.LinkMicTeamFightInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkMicGameInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.NormalPaidLinkmicInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.PlayModeInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.PlayModeInfoResponse__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.model.interact.SelfDisciplineInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.ThemedCompetitionInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09z3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2592209z3 {
    public static PlayModeInfoResponse LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        PlayModeInfoResponse playModeInfoResponse = new PlayModeInfoResponse();
        ((ReflectiveFlexDataNode) playModeInfoResponse.getDataNode()).setupFieldValueMapFrom(dataNode);
        PlayModeInfoResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PlayModeInfoResponse__ProtoDecoder.meta_self_discipline_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            playModeInfoResponse.selfDisciplineInfo = (SelfDisciplineInfo) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PlayModeInfoResponse__ProtoDecoder.meta_toast;
        if (dataNode.contains(interfaceC21252217zR2)) {
            playModeInfoResponse.toast = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = PlayModeInfoResponse__ProtoDecoder.meta_teamfight_info;
        if (dataNode.contains(interfaceC21252217zR3)) {
            playModeInfoResponse.teamFightInfo = (LinkMicTeamFightInfo) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = PlayModeInfoResponse__ProtoDecoder.meta_normal_paid_linkmic_info;
        if (dataNode.contains(interfaceC21252217zR4)) {
            playModeInfoResponse.normalPaidLinkmicInfo = (NormalPaidLinkmicInfo) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = PlayModeInfoResponse__ProtoDecoder.meta_guest_battle_info;
        if (dataNode.contains(interfaceC21252217zR5)) {
            playModeInfoResponse.battleInfo = (GuestBattleInfo) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = PlayModeInfoResponse__ProtoDecoder.meta_screen_cast_info;
        if (dataNode.contains(interfaceC21252217zR6)) {
            playModeInfoResponse.screenCastInfo = (LinkScreenCastInfo) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = PlayModeInfoResponse__ProtoDecoder.meta_chorus_info;
        if (dataNode.contains(interfaceC21252217zR7)) {
            playModeInfoResponse.chorusInfo = (ChorusInfo) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = PlayModeInfoResponse__ProtoDecoder.meta_linkmic_game_info;
        if (dataNode.contains(interfaceC21252217zR8)) {
            playModeInfoResponse.linkMicGameInfo = (LinkMicGameInfo) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = PlayModeInfoResponse__ProtoDecoder.meta_themed_competition_info;
        if (dataNode.contains(interfaceC21252217zR9)) {
            playModeInfoResponse.themedCompetitionInfo = (ThemedCompetitionInfo) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = PlayModeInfoResponse__ProtoDecoder.meta_linkmic_play_mode_info;
        if (dataNode.contains(interfaceC21252217zR10)) {
            playModeInfoResponse.linkmicPlayModeInfo = (LinkmicPlayModeInfo) dataNode.get(interfaceC21252217zR10);
        }
        return playModeInfoResponse;
    }
}
