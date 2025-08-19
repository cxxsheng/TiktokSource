package com.bytedance.android.live.base.model.live;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C266270AOw;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomStats__ProtoDecoder implements IProtoDecoder<RoomStats> {
    public static final C266270AOw Companion;
    public static final InterfaceC21248117ym<RoomStats> META;
    public static final InterfaceC21252217zR meta_comment_count;
    public static final InterfaceC21252217zR meta_dou_plus_promotion;
    public static final InterfaceC21252217zR meta_enter_count;
    public static final InterfaceC21252217zR meta_fan_ticket;
    public static final InterfaceC21252217zR meta_follow_count;
    public static final InterfaceC21252217zR meta_gift_uv_count;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_id_str;
    public static final InterfaceC21252217zR meta_money;
    public static final InterfaceC21252217zR meta_total_user;
    public static final InterfaceC21252217zR meta_total_user_desp;
    public static final InterfaceC21252217zR meta_total_user_str;
    public static final InterfaceC21252217zR meta_up_right_stats_str;
    public static final InterfaceC21252217zR meta_up_right_stats_str_complete;
    public static final InterfaceC21252217zR meta_user_count_composition;
    public static final InterfaceC21252217zR meta_user_count_str;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C266270AOw c266270AOw = new C266270AOw();
        Companion = c266270AOw;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("comment_count", 17, c0a2z, null);
        meta_comment_count = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("money", 4, c0a2z, null);
        meta_money = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("total_user_str", 15, c260390A2g, null);
        meta_total_user_str = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("enter_count", 11, c0a2z, null);
        meta_enter_count = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("dou_plus_promotion", 12, c260390A2g, null);
        meta_dou_plus_promotion = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("total_user_desp", 13, c260390A2g, null);
        meta_total_user_desp = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("user_count_str", 16, c260390A2g, null);
        meta_user_count_str = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("user_count_composition", 8, new C21247617yh("webcast.data.RoomStats.UserCountComposition"), AFLambdaS301S0000000_5.get$arr$(237));
        meta_user_count_composition = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("id", 1, c0a2z, null);
        meta_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("gift_uv_count", 6, c0a2z, null);
        meta_gift_uv_count = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("fan_ticket", 3, c0a2z, null);
        meta_fan_ticket = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("total_user", 5, c0a2z, null);
        meta_total_user = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("up_right_stats_str_complete", 20, c260390A2g, null);
        meta_up_right_stats_str_complete = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("up_right_stats_str", 19, c260390A2g, null);
        meta_up_right_stats_str = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("follow_count", 7, c0a2z, null);
        meta_follow_count = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("id_str", 2, c260390A2g, null);
        meta_id_str = c21247917yk16;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk6, c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk10, c21247917yk14, c21247917yk7, c21247917yk11, c21247917yk12, c21247917yk2, c21247917yk13, c21247917yk15, c21247917yk16, c21247917yk8, c21247917yk9};
        RoomStats__ProtoDecoder$Companion$META$1 roomStats__ProtoDecoder$Companion$META$1 = new RoomStats__ProtoDecoder$Companion$META$1(c266270AOw);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomStats");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 16);
        META = new C21247817yj(RoomStats.class, c21247617yh, arrayList, arrayList2, roomStats__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomStats decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266270AOw.LIZ(flexDataNode);
    }
}
