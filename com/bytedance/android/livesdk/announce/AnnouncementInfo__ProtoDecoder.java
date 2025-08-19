package com.bytedance.android.livesdk.announce;

import X.C0A2Z;
import X.C1607280rop;
import X.C189L;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnnouncementInfo__ProtoDecoder implements IProtoDecoder<AnnouncementInfo> {
    public static final C189L Companion;
    public static final InterfaceC21248117ym<AnnouncementInfo> META;
    public static final InterfaceC21252217zR meta_all_group_list;
    public static final InterfaceC21252217zR meta_announcement_id;
    public static final InterfaceC21252217zR meta_appointment_container_open;
    public static final InterfaceC21252217zR meta_audit_status;
    public static final InterfaceC21252217zR meta_auto_publish_highlight;
    public static final InterfaceC21252217zR meta_available;
    public static final InterfaceC21252217zR meta_ban_finish_time;
    public static final InterfaceC21252217zR meta_ban_type;
    public static final InterfaceC21252217zR meta_banned;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_faction_broker_id;
    public static final InterfaceC21252217zR meta_group_id_list;
    public static final InterfaceC21252217zR meta_group_remind_time;
    public static final InterfaceC21252217zR meta_group_switch;
    public static final InterfaceC21252217zR meta_reach_update_limit;
    public static final InterfaceC21252217zR meta_red_packets;
    public static final InterfaceC21252217zR meta_scheduled_date;
    public static final InterfaceC21252217zR meta_scheduled_time;
    public static final InterfaceC21252217zR meta_scheduled_time_text;
    public static final InterfaceC21252217zR meta_scheduled_weekdays;
    public static final InterfaceC21252217zR meta_sticker_ban;
    public static final InterfaceC21252217zR meta_sticker_ban_toast;
    public static final InterfaceC21252217zR meta_subscribe_info;
    public static final InterfaceC21252217zR meta_switch;
    public static final InterfaceC21252217zR meta_switch_can_open;
    public static final InterfaceC21252217zR meta_update_limit;
    public static final InterfaceC21252217zR meta_video_item_ids;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C189L c189l = new C189L();
        Companion = c189l;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("update_limit", 12, c260330A2a, null);
        meta_update_limit = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 10, c260390A2g, null);
        meta_content = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("group_remind_time", 17, c0a2z, null);
        meta_group_remind_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("red_packets", 28, new C1607280rop(new C21247617yh("webcast.api.appointment.RedPacket")), AFLambdaS301S0000000_5.get$arr$(695));
        meta_red_packets = c21247917yk4;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("sticker_ban", 21, c260360A2d, null);
        meta_sticker_ban = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("auto_publish_highlight", 23, c260330A2a, null);
        meta_auto_publish_highlight = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("scheduled_time_text", 9, c260390A2g, null);
        meta_scheduled_time_text = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("scheduled_weekdays", 8, new C1607280rop(c260330A2a), null);
        meta_scheduled_weekdays = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("sticker_ban_toast", 22, c260390A2g, null);
        meta_sticker_ban_toast = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("all_group_list", 16, new C1607280rop(new C21247617yh("webcast.api.anchor.AnnouncementAnchorGetResponse.FansGroupInfoStruct")), AFLambdaS301S0000000_5.get$arr$(694));
        meta_all_group_list = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("banned", 4, c260330A2a, null);
        meta_banned = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("audit_status", 11, c260330A2a, null);
        meta_audit_status = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("announcement_id", 24, c0a2z, null);
        meta_announcement_id = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("available", 1, c260360A2d, null);
        meta_available = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("ban_type", 18, c260330A2a, null);
        meta_ban_type = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("video_item_ids", 25, new C1607280rop(c0a2z), null);
        meta_video_item_ids = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("scheduled_time", 6, c260330A2a, null);
        meta_scheduled_time = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("subscribe_info", 19, new C21247617yh("webcast.api.appointment.AnnouncementAnchorGetResponse.SubscribeInfo"), AFLambdaS301S0000000_5.get$arr$(696));
        meta_subscribe_info = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("switch", 2, c260360A2d, null);
        meta_switch = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("faction_broker_id", 26, c0a2z, null);
        meta_faction_broker_id = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("appointment_container_open", 20, c260360A2d, null);
        meta_appointment_container_open = c21247917yk21;
        C21247917yk c21247917yk22 = new C21247917yk("group_switch", 14, c260360A2d, null);
        meta_group_switch = c21247917yk22;
        C21247917yk c21247917yk23 = new C21247917yk("scheduled_date", 7, c260330A2a, null);
        meta_scheduled_date = c21247917yk23;
        C21247917yk c21247917yk24 = new C21247917yk("group_id_list", 15, new C1607280rop(c0a2z), null);
        meta_group_id_list = c21247917yk24;
        C21247917yk c21247917yk25 = new C21247917yk("switch_can_open", 3, c260360A2d, null);
        meta_switch_can_open = c21247917yk25;
        C21247917yk c21247917yk26 = new C21247917yk("ban_finish_time", 5, c0a2z, null);
        meta_ban_finish_time = c21247917yk26;
        C21247917yk c21247917yk27 = new C21247917yk("reach_update_limit", 13, c260360A2d, null);
        meta_reach_update_limit = c21247917yk27;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk25, c21247917yk21, c21247917yk14, c21247917yk12, c21247917yk17, c21247917yk23, c21247917yk24, c21247917yk2, c21247917yk19, c21247917yk26, c21247917yk3, c21247917yk13, c21247917yk16, c21247917yk11, c21247917yk8, c21247917yk27, c21247917yk20, c21247917yk6, c21247917yk18, c21247917yk22, c21247917yk10, c21247917yk7, c21247917yk9, c21247917yk4, c21247917yk5, c21247917yk, c21247917yk15};
        AnnouncementInfo__ProtoDecoder$Companion$META$1 announcementInfo__ProtoDecoder$Companion$META$1 = new AnnouncementInfo__ProtoDecoder$Companion$META$1(c189l);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.appointment.AnnouncementAnchorGetResponse.Data");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 27);
        META = new C21247717yi(AnnouncementInfo.class, c21247617yh, arrayList, announcementInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AnnouncementInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C189L.LIZ(flexDataNode);
    }
}
