package com.bytedance.android.live.base.model;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C950070aio;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS30S0000000_22;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class Appointment__ProtoDecoder implements IProtoDecoder<Appointment> {
    public static final C950070aio Companion;
    public static final InterfaceC21248117ym<Appointment> META;
    public static final InterfaceC21252217zR meta_anchor_id;
    public static final InterfaceC21252217zR meta_anchor_id_str;
    public static final InterfaceC21252217zR meta_anchor_open_id;
    public static final InterfaceC21252217zR meta_anchor_open_id_str;
    public static final InterfaceC21252217zR meta_appointment_id;
    public static final InterfaceC21252217zR meta_appointment_id_str;
    public static final InterfaceC21252217zR meta_appointment_type;
    public static final InterfaceC21252217zR meta_due_start_time;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_feed_img_url;
    public static final InterfaceC21252217zR meta_feed_jump_url;
    public static final InterfaceC21252217zR meta_feed_subtitle;
    public static final InterfaceC21252217zR meta_feed_title;
    public static final InterfaceC21252217zR meta_group_id;
    public static final InterfaceC21252217zR meta_inside_push_text;
    public static final InterfaceC21252217zR meta_inside_push_title;
    public static final InterfaceC21252217zR meta_is_living;
    public static final InterfaceC21252217zR meta_is_subscribed;
    public static final InterfaceC21252217zR meta_live_fragments_map;
    public static final InterfaceC21252217zR meta_operator;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_room_id_str;
    public static final InterfaceC21252217zR meta_sec_anchor_id;
    public static final InterfaceC21252217zR meta_show_status;
    public static final InterfaceC21252217zR meta_start_time;
    public static final InterfaceC21252217zR meta_subscriber_count;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_live_fragments_map$_anonymous_() {
        Appointment_LiveFragments__ProtoDecoder.Companion.getClass();
        return Appointment_LiveFragments__ProtoDecoder.META;
    }

    static {
        C950070aio c950070aio = new C950070aio();
        Companion = c950070aio;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("end_time", 6, c0a2z, null);
        meta_end_time = c21247917yk;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("is_living", 23, c260360A2d, null);
        meta_is_living = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("operator", 11, c260390A2g, null);
        meta_operator = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("anchor_open_id", 5000, c260390A2g, null);
        meta_anchor_open_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("start_time", 5, c0a2z, null);
        meta_start_time = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("inside_push_text", 7, c260390A2g, null);
        meta_inside_push_text = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("appointment_type", 2, c0a2z, null);
        meta_appointment_type = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("anchor_id", 3, c0a2z, null);
        meta_anchor_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("appointment_id", 1, c0a2z, null);
        meta_appointment_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("anchor_id_str", 14, c260390A2g, null);
        meta_anchor_id_str = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("room_id", 4, c0a2z, null);
        meta_room_id = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("feed_subtitle", 18, c260390A2g, null);
        meta_feed_subtitle = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("feed_title", 17, c260390A2g, null);
        meta_feed_title = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("sec_anchor_id", 21, c260390A2g, null);
        meta_sec_anchor_id = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("feed_jump_url", 20, c260390A2g, null);
        meta_feed_jump_url = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("show_status", 25, c0a2z, null);
        meta_show_status = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("is_subscribed", 24, c260360A2d, null);
        meta_is_subscribed = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("room_id_str", 15, c260390A2g, null);
        meta_room_id_str = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("due_start_time", 12, c0a2z, null);
        meta_due_start_time = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("inside_push_title", 8, c260390A2g, null);
        meta_inside_push_title = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("group_id", 16, c0a2z, null);
        meta_group_id = c21247917yk21;
        C21247917yk c21247917yk22 = new C21247917yk("anchor_open_id_str", 5001, c260390A2g, null);
        meta_anchor_open_id_str = c21247917yk22;
        C21247917yk c21247917yk23 = new C21247917yk("feed_img_url", 19, c260390A2g, null);
        meta_feed_img_url = c21247917yk23;
        C21247917yk c21247917yk24 = new C21247917yk("subscriber_count", 10, c0a2z, null);
        meta_subscriber_count = c21247917yk24;
        C21247917yk c21247917yk25 = new C21247917yk("live_fragments_map", 22, new C1607300ror(c0a2z, new C21247617yh("webcast.data.LiveFragments")), new AObjectS30S0000000_22(1));
        meta_live_fragments_map = c21247917yk25;
        C21247917yk c21247917yk26 = new C21247917yk("appointment_id_str", 13, c260390A2g, null);
        meta_appointment_id_str = c21247917yk26;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk11, c21247917yk19, c21247917yk9, c21247917yk26, c21247917yk3, c21247917yk13, c21247917yk22, c21247917yk14, c21247917yk12, c21247917yk7, c21247917yk20, c21247917yk16, c21247917yk23, c21247917yk25, c21247917yk8, c21247917yk6, c21247917yk, c21247917yk10, c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk21, c21247917yk24, c21247917yk18, c21247917yk15, c21247917yk17};
        Appointment__ProtoDecoder$Companion$META$1 appointment__ProtoDecoder$Companion$META$1 = new Appointment__ProtoDecoder$Companion$META$1(c950070aio);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Appointment");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 26);
        META = new C21247717yi(Appointment.class, c21247617yh, arrayList, appointment__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public Appointment decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C950070aio.LIZ(flexDataNode);
    }
}
