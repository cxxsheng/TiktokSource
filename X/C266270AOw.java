package X;

import com.bytedance.android.live.base.model.live.RoomStats;
import com.bytedance.android.live.base.model.live.RoomStats__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AOw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266270AOw {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomStats__ProtoDecoder.META;
    }

    public static RoomStats LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomStats roomStats = new RoomStats();
        ((ReflectiveFlexDataNode) roomStats.getDataNode()).setupFieldValueMapFrom(dataNode);
        RoomStats__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomStats__ProtoDecoder.meta_comment_count;
        if (dataNode.contains(interfaceC21252217zR)) {
            roomStats.commentCount = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomStats__ProtoDecoder.meta_money;
        if (dataNode.contains(interfaceC21252217zR2)) {
            roomStats.money = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomStats__ProtoDecoder.meta_total_user_str;
        if (dataNode.contains(interfaceC21252217zR3)) {
            roomStats.totalUserStr = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomStats__ProtoDecoder.meta_enter_count;
        if (dataNode.contains(interfaceC21252217zR4)) {
            roomStats.enterCount = ((Long) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomStats__ProtoDecoder.meta_dou_plus_promotion;
        if (dataNode.contains(interfaceC21252217zR5)) {
            roomStats.douPlusPromotion = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RoomStats__ProtoDecoder.meta_total_user_desp;
        if (dataNode.contains(interfaceC21252217zR6)) {
            roomStats.totalUserDesp = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = RoomStats__ProtoDecoder.meta_user_count_str;
        if (dataNode.contains(interfaceC21252217zR7)) {
            roomStats.userCountStr = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = RoomStats__ProtoDecoder.meta_user_count_composition;
        if (dataNode.contains(interfaceC21252217zR8)) {
            roomStats.userComposition = (RoomStats.UserComposition) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = RoomStats__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR9)) {
            roomStats.id = ((Long) dataNode.get(interfaceC21252217zR9)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = RoomStats__ProtoDecoder.meta_gift_uv_count;
        if (dataNode.contains(interfaceC21252217zR10)) {
            roomStats.giftUVCount = ((Long) dataNode.get(interfaceC21252217zR10)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR11 = RoomStats__ProtoDecoder.meta_fan_ticket;
        if (dataNode.contains(interfaceC21252217zR11)) {
            roomStats.ticket = ((Long) dataNode.get(interfaceC21252217zR11)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR12 = RoomStats__ProtoDecoder.meta_total_user;
        if (dataNode.contains(interfaceC21252217zR12)) {
            roomStats.totalUser = ((Long) dataNode.get(interfaceC21252217zR12)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR13 = RoomStats__ProtoDecoder.meta_up_right_stats_str_complete;
        if (dataNode.contains(interfaceC21252217zR13)) {
            roomStats.topRightStrComplete = (String) dataNode.get(interfaceC21252217zR13);
        }
        InterfaceC21252217zR interfaceC21252217zR14 = RoomStats__ProtoDecoder.meta_up_right_stats_str;
        if (dataNode.contains(interfaceC21252217zR14)) {
            roomStats.topRightStr = (String) dataNode.get(interfaceC21252217zR14);
        }
        InterfaceC21252217zR interfaceC21252217zR15 = RoomStats__ProtoDecoder.meta_follow_count;
        if (dataNode.contains(interfaceC21252217zR15)) {
            roomStats.followCount = ((Long) dataNode.get(interfaceC21252217zR15)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR16 = RoomStats__ProtoDecoder.meta_id_str;
        if (dataNode.contains(interfaceC21252217zR16)) {
            roomStats.idStr = (String) dataNode.get(interfaceC21252217zR16);
        }
        return roomStats;
    }
}
