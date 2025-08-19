package X;

import com.bytedance.android.livesdk.chatroom.interact.model.GuestBattleConfigContent;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkmicSetting;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkmicSetting_SettingContent__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.interact.model.RoomBattleSettingContent;
import com.bytedance.android.livesdk.chatroom.interact.model.TeamFightConfigContent;
import com.bytedance.android.livesdk.chatroom.model.interact.AudioSubtitleContent;
import com.bytedance.android.livesdk.chatroom.model.interact.DuoBattleConfigContent;
import com.bytedance.android.livesdk.chatroom.model.interact.KTVComponentContent;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicInitInfoContent;
import com.bytedance.android.livesdk.chatroom.model.interact.NormalPaidLinkmicAddPriceContent;
import com.bytedance.android.livesdk.chatroom.model.interact.NormalPaidLinkmicDescContent;
import com.bytedance.android.livesdk.chatroom.model.interact.NormalPaidLinkmicSettingContent;
import com.bytedance.android.livesdk.chatroom.model.interact.SelfDisciplineInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2596309zi {
    public static LinkmicSetting.SettingContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkmicSetting.SettingContent settingContent = new LinkmicSetting.SettingContent();
        ((ReflectiveFlexDataNode) settingContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkmicSetting_SettingContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkmicSetting_SettingContent__ProtoDecoder.meta_linkmic_init_info_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            settingContent.linkmicInitInfoContent = (LinkmicInitInfoContent) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkmicSetting_SettingContent__ProtoDecoder.meta_self_discipline_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            settingContent.selfDisciplineInfo = (SelfDisciplineInfo) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkmicSetting_SettingContent__ProtoDecoder.meta_normal_paid_linkmic_add_price_content;
        if (dataNode.contains(interfaceC21252217zR3)) {
            settingContent.normalPaidLinkmicAddPriceContent = (NormalPaidLinkmicAddPriceContent) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkmicSetting_SettingContent__ProtoDecoder.meta_audio_subtitle_content;
        if (dataNode.contains(interfaceC21252217zR4)) {
            settingContent.audioSubtitleContent = (AudioSubtitleContent) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkmicSetting_SettingContent__ProtoDecoder.meta_guest_battle_config_content;
        if (dataNode.contains(interfaceC21252217zR5)) {
            settingContent.guestBattleConfigContent = (GuestBattleConfigContent) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkmicSetting_SettingContent__ProtoDecoder.meta_team_fight_config_content;
        if (dataNode.contains(interfaceC21252217zR6)) {
            settingContent.teamFightConfigContent = (TeamFightConfigContent) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = LinkmicSetting_SettingContent__ProtoDecoder.meta_application_reason_content;
        if (dataNode.contains(interfaceC21252217zR7)) {
            settingContent.applicationReasonContent = (LinkmicSetting.ApplicationReasonContent) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = LinkmicSetting_SettingContent__ProtoDecoder.meta_guest_link_content;
        if (dataNode.contains(interfaceC21252217zR8)) {
            settingContent.guestLinkContent = (C2597109zq) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = LinkmicSetting_SettingContent__ProtoDecoder.meta_ktv_component_content;
        if (dataNode.contains(interfaceC21252217zR9)) {
            settingContent.ktvComponentContent = (KTVComponentContent) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = LinkmicSetting_SettingContent__ProtoDecoder.meta_room_battle_setting_content;
        if (dataNode.contains(interfaceC21252217zR10)) {
            settingContent.roomBattleSettingContent = (RoomBattleSettingContent) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = LinkmicSetting_SettingContent__ProtoDecoder.meta_normal_paid_linkmic_desc_content;
        if (dataNode.contains(interfaceC21252217zR11)) {
            settingContent.normalPaidLinkmicDescContent = (NormalPaidLinkmicDescContent) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = LinkmicSetting_SettingContent__ProtoDecoder.meta_duo_battle_config_content;
        if (dataNode.contains(interfaceC21252217zR12)) {
            settingContent.duoBattleConfigContent = (DuoBattleConfigContent) dataNode.get(interfaceC21252217zR12);
        }
        InterfaceC21252217zR interfaceC21252217zR13 = LinkmicSetting_SettingContent__ProtoDecoder.meta_normal_paid_linkmic_setting_content;
        if (dataNode.contains(interfaceC21252217zR13)) {
            settingContent.normalPaidLinkmicSettingContent = (NormalPaidLinkmicSettingContent) dataNode.get(interfaceC21252217zR13);
        }
        return settingContent;
    }
}
