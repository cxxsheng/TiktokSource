package X;

import com.bytedance.android.livesdk.message.model.RoomTicketMessage;
import com.bytedance.android.livesdk.message.model.RoomTicketMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09oJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2525609oJ {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomTicketMessage__ProtoDecoder.META;
    }

    public static RoomTicketMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomTicketMessage roomTicketMessage = new RoomTicketMessage();
        ((ReflectiveFlexDataNode) roomTicketMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        RoomTicketMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomTicketMessage__ProtoDecoder.meta_action_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            roomTicketMessage.actionType = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomTicketMessage__ProtoDecoder.meta_ticket_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            roomTicketMessage.ticketId = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomTicketMessage__ProtoDecoder.meta_owner_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            roomTicketMessage._ownerId = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomTicketMessage__ProtoDecoder.meta_owner_open_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            roomTicketMessage._ownerOpenId = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomTicketMessage__ProtoDecoder.meta_ticket_panel_jump_url;
        if (dataNode.contains(interfaceC21252217zR5)) {
            roomTicketMessage.ticketPanelJumpUrl = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RoomTicketMessage__ProtoDecoder.meta_ticket_panel_6_jump_url;
        if (dataNode.contains(interfaceC21252217zR6)) {
            roomTicketMessage.ticketPanelJumpUrlV2 = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = RoomTicketMessage__ProtoDecoder.meta_ticket_panel_9_jump_url;
        if (dataNode.contains(interfaceC21252217zR7)) {
            roomTicketMessage.ticketPanelJumpUrlV3 = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = RoomTicketMessage__ProtoDecoder.meta_last_duration;
        if (dataNode.contains(interfaceC21252217zR8)) {
            roomTicketMessage.cardDuration = ((Integer) dataNode.get(interfaceC21252217zR8)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = RoomTicketMessage__ProtoDecoder.meta_ticket_explanation_card_jump_url;
        if (dataNode.contains(interfaceC21252217zR9)) {
            roomTicketMessage.cardUrl = (String) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = RoomTicketMessage__ProtoDecoder.meta_product_list_tool_bar;
        if (dataNode.contains(interfaceC21252217zR10)) {
            roomTicketMessage.productList = (C2496609jd) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = RoomTicketMessage__ProtoDecoder.meta_bring_product_switch_status;
        if (dataNode.contains(interfaceC21252217zR11)) {
            roomTicketMessage.bringProductStatus = ((Integer) dataNode.get(interfaceC21252217zR11)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR12 = RoomTicketMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR12)) {
            roomTicketMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR12);
        }
        return roomTicketMessage;
    }
}
