package com.bytedance.android.live.liveinteract.plantform.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C267170ASi;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkPlayerInfo__ProtoDecoder implements IProtoDecoder<LinkPlayerInfo> {
    public static final C267170ASi Companion;
    public static final InterfaceC21248117ym<LinkPlayerInfo> META;
    public static final InterfaceC21252217zR meta_add_price_time_ms;
    public static final InterfaceC21252217zR meta_already_invited;
    public static final InterfaceC21252217zR meta_app_id;
    public static final InterfaceC21252217zR meta_apply_type;
    public static final InterfaceC21252217zR meta_chorus_guest_status;
    public static final InterfaceC21252217zR meta_client_version;
    public static final InterfaceC21252217zR meta_device_platform;
    public static final InterfaceC21252217zR meta_event_info;
    public static final InterfaceC21252217zR meta_fan_ticket;
    public static final InterfaceC21252217zR meta_fuzzy_fan_ticket;
    public static final InterfaceC21252217zR meta_host_permission;
    public static final InterfaceC21252217zR meta_interested_type;
    public static final InterfaceC21252217zR meta_invite_list_user_info;
    public static final InterfaceC21252217zR meta_invitee_type;
    public static final InterfaceC21252217zR meta_invitor;
    public static final InterfaceC21252217zR meta_is_active;
    public static final InterfaceC21252217zR meta_is_add_price;
    public static final InterfaceC21252217zR meta_is_anonymous;
    public static final InterfaceC21252217zR meta_join_teamfight_info;
    public static final InterfaceC21252217zR meta_last_invited_time_ms;
    public static final InterfaceC21252217zR meta_link_duration;
    public static final InterfaceC21252217zR meta_link_status;
    public static final InterfaceC21252217zR meta_link_type;
    public static final InterfaceC21252217zR meta_linked_list_user_info;
    public static final InterfaceC21252217zR meta_linkmic_id_str;
    public static final InterfaceC21252217zR meta_list_user_from_type;
    public static final InterfaceC21252217zR meta_list_user_type;
    public static final InterfaceC21252217zR meta_location;
    public static final InterfaceC21252217zR meta_mc_status;
    public static final InterfaceC21252217zR meta_mic_pos_tag_info;
    public static final InterfaceC21252217zR meta_modify_time;
    public static final InterfaceC21252217zR meta_modify_time_in_nano;
    public static final InterfaceC21252217zR meta_payed_money;
    public static final InterfaceC21252217zR meta_rank;
    public static final InterfaceC21252217zR meta_role_type;
    public static final InterfaceC21252217zR meta_silence_status;
    public static final InterfaceC21252217zR meta_song_list;
    public static final InterfaceC21252217zR meta_tag;
    public static final InterfaceC21252217zR meta_tags;
    public static final InterfaceC21252217zR meta_user;
    public static final InterfaceC21252217zR meta_user_position;
    public static final InterfaceC21252217zR meta_user_relation_type;
    public static final InterfaceC21252217zR meta_waiting_list_user_info;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_invitor$_anonymous_$1() {
        return C21247217yd.LIZJ(IBaseUser.class);
    }

    public static final Type meta_user$_anonymous_$8() {
        return C21247217yd.LIZJ(IBaseUser.class);
    }

    public static final Type meta_event_info$_anonymous_$9() {
        ListUserEventInfo.Companion.getClass();
        return ListUserEventInfo.META;
    }

    public static final Type meta_invite_list_user_info$_anonymous_$3() {
        InviteListUserInfo__ProtoDecoder.Companion.getClass();
        return InviteListUserInfo__ProtoDecoder.META;
    }

    public static final Type meta_join_teamfight_info$_anonymous_() {
        TeamFightJoinTeamInfo__ProtoDecoder.Companion.getClass();
        return TeamFightJoinTeamInfo__ProtoDecoder.META;
    }

    public static final Type meta_linked_list_user_info$_anonymous_$4() {
        LinkedListUserInfo__ProtoDecoder.Companion.getClass();
        return LinkedListUserInfo__ProtoDecoder.META;
    }

    public static final Type meta_mic_pos_tag_info$_anonymous_$2() {
        MicPosTagInfo.Companion.getClass();
        return MicPosTagInfo.META;
    }

    public static final Type meta_song_list$_anonymous_$5() {
        KtvMusic.I.getClass();
        return KtvMusic.f6879J;
    }

    public static final Type meta_tag$_anonymous_$6() {
        ListUserTag.Companion.getClass();
        return ListUserTag.META;
    }

    public static final Type meta_tags$_anonymous_$7() {
        ListTag__ProtoDecoder.Companion.getClass();
        return ListTag__ProtoDecoder.META;
    }

    public static final Type meta_waiting_list_user_info$_anonymous_$0() {
        WaitingListUserInfo__ProtoDecoder.Companion.getClass();
        return WaitingListUserInfo__ProtoDecoder.META;
    }

    static {
        C267170ASi c267170ASi = new C267170ASi();
        Companion = c267170ASi;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("apply_type", 42, c260330A2a, null);
        meta_apply_type = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("payed_money", 10, c0a2z, null);
        meta_payed_money = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("join_teamfight_info", 34, new C21247617yh("webcast.data.JoinTeamfightInfo"), new AObjectS15S0000000_5(71));
        meta_join_teamfight_info = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("location", 13, c260390A2g, null);
        meta_location = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("modify_time_in_nano", 15, c0a2z, null);
        meta_modify_time_in_nano = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("mc_status", 25, c0a2z, null);
        meta_mc_status = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("waiting_list_user_info", 24, new C21247617yh("webcast.data.WaitingListUserInfo"), new AObjectS15S0000000_5(77));
        meta_waiting_list_user_info = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("interested_type", 30, new C1607280rop(c260330A2a), null);
        meta_interested_type = c21247917yk8;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk9 = new C21247917yk("host_permission", 16, c260360A2d, null);
        meta_host_permission = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("fan_ticket", 9, c0a2z, null);
        meta_fan_ticket = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("user_position", 7, c0a2z, null);
        meta_user_position = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("link_duration", 11, c0a2z, null);
        meta_link_duration = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("is_add_price", 37, c260360A2d, null);
        meta_is_add_price = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("last_invited_time_ms", 33, c0a2z, null);
        meta_last_invited_time_ms = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("invitee_type", 31, c260330A2a, null);
        meta_invitee_type = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("is_active", 21, c260360A2d, null);
        meta_is_active = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("already_invited", 43, c260360A2d, null);
        meta_already_invited = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("invitor", 26, new C21247617yh("webcast.data.User"), new AObjectS15S0000000_5(78));
        meta_invitor = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("link_status", 4, c260330A2a, null);
        meta_link_status = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("is_anonymous", 41, c260360A2d, null);
        meta_is_anonymous = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("rank", 36, c0a2z, null);
        meta_rank = c21247917yk21;
        C21247917yk c21247917yk22 = new C21247917yk("client_version", 19, c0a2z, null);
        meta_client_version = c21247917yk22;
        C21247917yk c21247917yk23 = new C21247917yk("mic_pos_tag_info", 40, new C21247617yh("webcast.data.MicPosTagInfo"), new AObjectS15S0000000_5(79));
        meta_mic_pos_tag_info = c21247917yk23;
        C21247917yk c21247917yk24 = new C21247917yk("chorus_guest_status", 45, c0a2z, null);
        meta_chorus_guest_status = c21247917yk24;
        C21247917yk c21247917yk25 = new C21247917yk("invite_list_user_info", 27, new C21247617yh("webcast.data.InviteListUserInfo"), new AObjectS15S0000000_5(80));
        meta_invite_list_user_info = c21247917yk25;
        C21247917yk c21247917yk26 = new C21247917yk("role_type", 6, c260330A2a, null);
        meta_role_type = c21247917yk26;
        C21247917yk c21247917yk27 = new C21247917yk("linked_list_user_info", 28, new C21247617yh("webcast.data.LinkedListUserInfo"), new AObjectS15S0000000_5(82));
        meta_linked_list_user_info = c21247917yk27;
        C21247917yk c21247917yk28 = new C21247917yk("link_type", 5, c260330A2a, null);
        meta_link_type = c21247917yk28;
        C21247917yk c21247917yk29 = new C21247917yk("device_platform", 20, c260390A2g, null);
        meta_device_platform = c21247917yk29;
        C21247917yk c21247917yk30 = new C21247917yk("song_list", 17, new C1607280rop(new C21247617yh("webcast.data.KtvSongStruct")), new AObjectS15S0000000_5(84));
        meta_song_list = c21247917yk30;
        C21247917yk c21247917yk31 = new C21247917yk("list_user_from_type", 23, c260330A2a, null);
        meta_list_user_from_type = c21247917yk31;
        C21247917yk c21247917yk32 = new C21247917yk(Constants.APP_ID, 18, c0a2z, null);
        meta_app_id = c21247917yk32;
        C21247917yk c21247917yk33 = new C21247917yk("tag", 46, new C21247617yh("webcast.data.ListUserTag"), new AObjectS15S0000000_5(86));
        meta_tag = c21247917yk33;
        C21247917yk c21247917yk34 = new C21247917yk("fuzzy_fan_ticket", 35, c260390A2g, null);
        meta_fuzzy_fan_ticket = c21247917yk34;
        C21247917yk c21247917yk35 = new C21247917yk("tags", 29, new C1607280rop(new C21247617yh("webcast.data.ListTag")), new AObjectS15S0000000_5(88));
        meta_tags = c21247917yk35;
        C21247917yk c21247917yk36 = new C21247917yk("linkmic_id_str", 12, c260390A2g, null);
        meta_linkmic_id_str = c21247917yk36;
        C21247917yk c21247917yk37 = new C21247917yk("list_user_type", 22, c260330A2a, null);
        meta_list_user_type = c21247917yk37;
        C21247917yk c21247917yk38 = new C21247917yk("user_relation_type", 14, c260330A2a, null);
        meta_user_relation_type = c21247917yk38;
        C21247917yk c21247917yk39 = new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), new AObjectS15S0000000_5(73));
        meta_user = c21247917yk39;
        C21247917yk c21247917yk40 = new C21247917yk("add_price_time_ms", 38, c0a2z, null);
        meta_add_price_time_ms = c21247917yk40;
        C21247917yk c21247917yk41 = new C21247917yk("silence_status", 8, c260330A2a, null);
        meta_silence_status = c21247917yk41;
        C21247917yk c21247917yk42 = new C21247917yk("event_info", 44, new C21247617yh("webcast.data.ListUserEventInfo"), new AObjectS15S0000000_5(75));
        meta_event_info = c21247917yk42;
        C21247917yk c21247917yk43 = new C21247917yk("modify_time", 3, c0a2z, null);
        meta_modify_time = c21247917yk43;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk23, c21247917yk3, c21247917yk43, c21247917yk11, c21247917yk19, c21247917yk38, c21247917yk5, c21247917yk6, c21247917yk36, c21247917yk42, c21247917yk2, c21247917yk21, c21247917yk33, c21247917yk22, c21247917yk32, c21247917yk27, c21247917yk16, c21247917yk17, c21247917yk26, c21247917yk34, c21247917yk15, c21247917yk7, c21247917yk9, c21247917yk18, c21247917yk35, c21247917yk28, c21247917yk10, c21247917yk14, c21247917yk8, c21247917yk41, c21247917yk20, c21247917yk30, c21247917yk37, c21247917yk40, c21247917yk29, c21247917yk4, c21247917yk25, c21247917yk24, c21247917yk12, c21247917yk31, c21247917yk39, c21247917yk13, c21247917yk};
        LinkPlayerInfo__ProtoDecoder$Companion$META$1 linkPlayerInfo__ProtoDecoder$Companion$META$1 = new LinkPlayerInfo__ProtoDecoder$Companion$META$1(c267170ASi);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.ListResponse.ListUser");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 43);
        META = new C21247817yj(LinkPlayerInfo.class, c21247617yh, arrayList, arrayList2, linkPlayerInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkPlayerInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C267170ASi.LIZ(flexDataNode);
    }
}
