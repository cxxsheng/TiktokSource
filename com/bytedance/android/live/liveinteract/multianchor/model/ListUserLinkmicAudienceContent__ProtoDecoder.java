package com.bytedance.android.live.liveinteract.multianchor.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C266650AQi;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.livesdk.link.model.bridge.Linkmic2DAvatar;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ListUserLinkmicAudienceContent__ProtoDecoder implements IProtoDecoder<ListUserLinkmicAudienceContent> {
    public static final C266650AQi Companion;
    public static final InterfaceC21248117ym<ListUserLinkmicAudienceContent> META;
    public static final InterfaceC21252217zR meta_ai_guest_type;
    public static final InterfaceC21252217zR meta_app_id;
    public static final InterfaceC21252217zR meta_chorus_guest_status;
    public static final InterfaceC21252217zR meta_client_version;
    public static final InterfaceC21252217zR meta_current_time;
    public static final InterfaceC21252217zR meta_device_platform;
    public static final InterfaceC21252217zR meta_expected_leave_time;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_fan_ticket;
    public static final InterfaceC21252217zR meta_fan_ticket_fuzzy_str;
    public static final InterfaceC21252217zR meta_fan_ticket_real_str;
    public static final InterfaceC21252217zR meta_host_permission;
    public static final InterfaceC21252217zR meta_in_waiting_list;
    public static final InterfaceC21252217zR meta_is_anonymous;
    public static final InterfaceC21252217zR meta_is_enlarged;
    public static final InterfaceC21252217zR meta_join_channel_time;
    public static final InterfaceC21252217zR meta_linkmic_2d_avatar;
    public static final InterfaceC21252217zR meta_list_user_role;
    public static final InterfaceC21252217zR meta_mic_dress;
    public static final InterfaceC21252217zR meta_origin_link_type;
    public static final InterfaceC21252217zR meta_paid_count;
    public static final InterfaceC21252217zR meta_rank_contributor_ids;
    public static final InterfaceC21252217zR meta_rank_contributor_open_ids;
    public static final InterfaceC21252217zR meta_self_discipline_duration;
    public static final InterfaceC21252217zR meta_self_discipline_start_time_ms;
    public static final InterfaceC21252217zR meta_self_discripline_target_duration;
    public static final InterfaceC21252217zR meta_themed_competition_role;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_linkmic_2d_avatar$_anonymous_() {
        Linkmic2DAvatar.Companion.getClass();
        return Linkmic2DAvatar.META;
    }

    public static final Type meta_mic_dress$_anonymous_$0() {
        MicDress__ProtoDecoder.Companion.getClass();
        return MicDress__ProtoDecoder.META;
    }

    static {
        C266650AQi c266650AQi = new C266650AQi();
        Companion = c266650AQi;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("client_version", 4, c0a2z, null);
        meta_client_version = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("fan_ticket_fuzzy_str", 11, c260390A2g, null);
        meta_fan_ticket_fuzzy_str = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("ai_guest_type", 29, c260330A2a, null);
        meta_ai_guest_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("rank_contributor_ids", 14, new C1607280rop(c0a2z), null);
        meta_rank_contributor_ids = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("self_discripline_target_duration", 23, c0a2z, null);
        meta_self_discripline_target_duration = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("fan_ticket_real_str", 13, c260390A2g, null);
        meta_fan_ticket_real_str = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("origin_link_type", 28, c0a2z, null);
        meta_origin_link_type = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("fan_ticket", 1, c0a2z, null);
        meta_fan_ticket = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("themed_competition_role", 25, c260330A2a, null);
        meta_themed_competition_role = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("paid_count", 16, c0a2z, null);
        meta_paid_count = c21247917yk10;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk11 = new C21247917yk("is_enlarged", 17, c260360A2d, null);
        meta_is_enlarged = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("self_discipline_duration", 18, c0a2z, null);
        meta_self_discipline_duration = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("host_permission", 2, c260360A2d, null);
        meta_host_permission = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("linkmic_2d_avatar", 26, new C21247617yh("webcast.data.Linkmic2DAvatar"), new AObjectS15S0000000_5(23));
        meta_linkmic_2d_avatar = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("chorus_guest_status", 27, c0a2z, null);
        meta_chorus_guest_status = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("self_discipline_start_time_ms", 21, c0a2z, null);
        meta_self_discipline_start_time_ms = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("expected_leave_time", 7, c0a2z, null);
        meta_expected_leave_time = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("mic_dress", 15, new C21247617yh("webcast.data.MicDress"), new AObjectS15S0000000_5(24));
        meta_mic_dress = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk(MiPushMessage.KEY_EXTRA, 9, c260390A2g, null);
        meta_extra = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("join_channel_time", 6, c0a2z, null);
        meta_join_channel_time = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk(Constants.APP_ID, 3, c0a2z, null);
        meta_app_id = c21247917yk21;
        C21247917yk c21247917yk22 = new C21247917yk("in_waiting_list", 8, c260360A2d, null);
        meta_in_waiting_list = c21247917yk22;
        C21247917yk c21247917yk23 = new C21247917yk("current_time", 10, c0a2z, null);
        meta_current_time = c21247917yk23;
        C21247917yk c21247917yk24 = new C21247917yk("is_anonymous", 19, c260360A2d, null);
        meta_is_anonymous = c21247917yk24;
        C21247917yk c21247917yk25 = new C21247917yk("device_platform", 5, c260390A2g, null);
        meta_device_platform = c21247917yk25;
        C21247917yk c21247917yk26 = new C21247917yk("rank_contributor_open_ids", 5000, new C1607280rop(c260390A2g), null);
        meta_rank_contributor_open_ids = c21247917yk26;
        C21247917yk c21247917yk27 = new C21247917yk("list_user_role", 12, c260330A2a, null);
        meta_list_user_role = c21247917yk27;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk10, c21247917yk17, c21247917yk26, c21247917yk4, c21247917yk6, c21247917yk12, c21247917yk14, c21247917yk19, c21247917yk20, c21247917yk16, c21247917yk, c21247917yk21, c21247917yk23, c21247917yk3, c21247917yk18, c21247917yk13, c21247917yk11, c21247917yk22, c21247917yk27, c21247917yk8, c21247917yk2, c21247917yk7, c21247917yk24, c21247917yk25, c21247917yk15, c21247917yk9};
        ListUserLinkmicAudienceContent__ProtoDecoder$Companion$META$1 listUserLinkmicAudienceContent__ProtoDecoder$Companion$META$1 = new ListUserLinkmicAudienceContent__ProtoDecoder$Companion$META$1(c266650AQi);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ListUserLinkmicAudienceContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 27);
        META = new C21247817yj(ListUserLinkmicAudienceContent.class, c21247617yh, arrayList, arrayList2, listUserLinkmicAudienceContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ListUserLinkmicAudienceContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266650AQi.LIZ(flexDataNode);
    }
}
