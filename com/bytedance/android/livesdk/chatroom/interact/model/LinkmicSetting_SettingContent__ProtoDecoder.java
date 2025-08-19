package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2596309zi;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkmicSetting;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkmicSetting_SettingContent__ProtoDecoder implements IProtoDecoder<LinkmicSetting.SettingContent> {
    public static final C2596309zi Companion;
    public static final InterfaceC21248117ym<LinkmicSetting.SettingContent> META;
    public static final InterfaceC21252217zR meta_application_reason_content;
    public static final InterfaceC21252217zR meta_audio_subtitle_content;
    public static final InterfaceC21252217zR meta_duo_battle_config_content;
    public static final InterfaceC21252217zR meta_guest_battle_config_content;
    public static final InterfaceC21252217zR meta_guest_link_content;
    public static final InterfaceC21252217zR meta_ktv_component_content;
    public static final InterfaceC21252217zR meta_linkmic_init_info_content;
    public static final InterfaceC21252217zR meta_normal_paid_linkmic_add_price_content;
    public static final InterfaceC21252217zR meta_normal_paid_linkmic_desc_content;
    public static final InterfaceC21252217zR meta_normal_paid_linkmic_setting_content;
    public static final InterfaceC21252217zR meta_room_battle_setting_content;
    public static final InterfaceC21252217zR meta_self_discipline_info;
    public static final InterfaceC21252217zR meta_team_fight_config_content;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C2596309zi c2596309zi = new C2596309zi();
        Companion = c2596309zi;
        C21247917yk c21247917yk = new C21247917yk("linkmic_init_info_content", 15, new C21247617yh("webcast.data.LinkmicInitInfoContent"), AFLambdaS301S0000000_5.get$arr$(746));
        meta_linkmic_init_info_content = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("self_discipline_info", 11, new C21247617yh("webcast.data.SelfDisciplineInfo"), AFLambdaS301S0000000_5.get$arr$(751));
        meta_self_discipline_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("normal_paid_linkmic_add_price_content", 8, new C21247617yh("webcast.data.NormalPaidLinkmicAddPriceContent"), AFLambdaS301S0000000_5.get$arr$(747));
        meta_normal_paid_linkmic_add_price_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("audio_subtitle_content", 14, new C21247617yh("webcast.data.AudioSubtitleContent"), AFLambdaS301S0000000_5.get$arr$(741));
        meta_audio_subtitle_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("guest_battle_config_content", 9, new C21247617yh("webcast.data.GuestBattleConfigContent"), AFLambdaS301S0000000_5.get$arr$(743));
        meta_guest_battle_config_content = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("team_fight_config_content", 10, new C21247617yh("webcast.data.TeamFightConfigContent"), AFLambdaS301S0000000_5.get$arr$(752));
        meta_team_fight_config_content = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("application_reason_content", 1, new C21247617yh("webcast.data.ApplicationReasonContent"), AFLambdaS301S0000000_5.get$arr$(740));
        meta_application_reason_content = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("guest_link_content", 16, new C21247617yh("webcast.data.GuestLinkContent"), AFLambdaS301S0000000_5.get$arr$(744));
        meta_guest_link_content = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("ktv_component_content", 13, new C21247617yh("webcast.data.KTVComponentContent"), AFLambdaS301S0000000_5.get$arr$(745));
        meta_ktv_component_content = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("room_battle_setting_content", 7, new C21247617yh("webcast.data.RoomBattleSettingContent"), AFLambdaS301S0000000_5.get$arr$(750));
        meta_room_battle_setting_content = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("normal_paid_linkmic_desc_content", 4, new C21247617yh("webcast.data.NormalPaidLinkmicDescContent"), AFLambdaS301S0000000_5.get$arr$(748));
        meta_normal_paid_linkmic_desc_content = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("duo_battle_config_content", 12, new C21247617yh("webcast.data.DuoBattleConfigContent"), AFLambdaS301S0000000_5.get$arr$(742));
        meta_duo_battle_config_content = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("normal_paid_linkmic_setting_content", 3, new C21247617yh("webcast.data.NormalPaidLinkmicSettingContent"), AFLambdaS301S0000000_5.get$arr$(749));
        meta_normal_paid_linkmic_setting_content = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk8, c21247917yk3, c21247917yk5, c21247917yk, c21247917yk9, c21247917yk10, c21247917yk13, c21247917yk2, c21247917yk7, c21247917yk4, c21247917yk11, c21247917yk12};
        LinkmicSetting_SettingContent__ProtoDecoder$Companion$META$1 linkmicSetting_SettingContent__ProtoDecoder$Companion$META$1 = new LinkmicSetting_SettingContent__ProtoDecoder$Companion$META$1(c2596309zi);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.SettingContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        META = new C21247817yj(LinkmicSetting.SettingContent.class, c21247617yh, arrayList, arrayList2, linkmicSetting_SettingContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkmicSetting.SettingContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2596309zi.LIZ(flexDataNode);
    }
}
