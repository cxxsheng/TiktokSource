package com.bytedance.android.live.liveinteract.multianchor.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C266640AQh;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ListUserExtra__ProtoDecoder implements IProtoDecoder<ListUserExtra> {
    public static final C266640AQh Companion;
    public static final InterfaceC21248117ym<ListUserExtra> META;
    public static final InterfaceC21252217zR meta_app_id;
    public static final InterfaceC21252217zR meta_client_version;
    public static final InterfaceC21252217zR meta_current_time;
    public static final InterfaceC21252217zR meta_device_platform;
    public static final InterfaceC21252217zR meta_expected_leave_time;
    public static final InterfaceC21252217zR meta_fan_ticket;
    public static final InterfaceC21252217zR meta_fan_ticket_fuzzy_str;
    public static final InterfaceC21252217zR meta_fan_ticket_real_str;
    public static final InterfaceC21252217zR meta_host_permission;
    public static final InterfaceC21252217zR meta_join_channel_time;
    public static final InterfaceC21252217zR meta_list_user_role;
    public static final InterfaceC21252217zR meta_rank_contributor_ids;
    public static final InterfaceC21252217zR meta_rank_contributor_open_ids;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C266640AQh c266640AQh = new C266640AQh();
        Companion = c266640AQh;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Constants.APP_ID, 3, c0a2z, null);
        meta_app_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("expected_leave_time", 7, c0a2z, null);
        meta_expected_leave_time = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("fan_ticket_real_str", 10, c260390A2g, null);
        meta_fan_ticket_real_str = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("host_permission", 2, C260360A2d.LIZJ, null);
        meta_host_permission = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("list_user_role", 12, C260330A2a.LIZJ, null);
        meta_list_user_role = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("rank_contributor_ids", 11, new C1607280rop(c0a2z), null);
        meta_rank_contributor_ids = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("rank_contributor_open_ids", 5000, new C1607280rop(c260390A2g), null);
        meta_rank_contributor_open_ids = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("fan_ticket", 1, c0a2z, null);
        meta_fan_ticket = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("client_version", 4, c0a2z, null);
        meta_client_version = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("device_platform", 5, c260390A2g, null);
        meta_device_platform = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("current_time", 8, c0a2z, null);
        meta_current_time = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("join_channel_time", 6, c0a2z, null);
        meta_join_channel_time = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("fan_ticket_fuzzy_str", 9, c260390A2g, null);
        meta_fan_ticket_fuzzy_str = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk7, c21247917yk6, c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk8, c21247917yk13, c21247917yk12, c21247917yk10, c21247917yk9, c21247917yk, c21247917yk11};
        ListUserExtra__ProtoDecoder$Companion$META$1 listUserExtra__ProtoDecoder$Companion$META$1 = new ListUserExtra__ProtoDecoder$Companion$META$1(c266640AQh);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ListUserExtra");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        META = new C21247817yj(ListUserExtra.class, c21247617yh, arrayList, arrayList2, listUserExtra__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ListUserExtra decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266640AQh.LIZ(flexDataNode);
    }
}
