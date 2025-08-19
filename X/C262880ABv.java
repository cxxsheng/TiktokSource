package X;

import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData_TicketSkuDetail__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262880ABv {
    public static TicketData.TicketSkuDetail LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TicketData.TicketSkuDetail ticketSkuDetail = new TicketData.TicketSkuDetail();
        ((ReflectiveFlexDataNode) ticketSkuDetail.getDataNode()).setupFieldValueMapFrom(dataNode);
        TicketData_TicketSkuDetail__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TicketData_TicketSkuDetail__ProtoDecoder.meta_sell_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            ticketSkuDetail.sellStatus = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TicketData_TicketSkuDetail__ProtoDecoder.meta_start_sell_time;
        if (dataNode.contains(interfaceC21252217zR2)) {
            ticketSkuDetail.startSellTime = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TicketData_TicketSkuDetail__ProtoDecoder.meta_dou_price_info;
        if (dataNode.contains(interfaceC21252217zR3)) {
            ticketSkuDetail.douPriceInfo = (TicketData.PaidLivePriceInfoV2) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TicketData_TicketSkuDetail__ProtoDecoder.meta_ticket_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            ticketSkuDetail.ticketType = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = TicketData_TicketSkuDetail__ProtoDecoder.meta_price_info;
        if (dataNode.contains(interfaceC21252217zR5)) {
            ticketSkuDetail.priceInfo = (TicketData.PaidLivePriceInfoV2) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = TicketData_TicketSkuDetail__ProtoDecoder.meta_ticket_name;
        if (dataNode.contains(interfaceC21252217zR6)) {
            ticketSkuDetail.ticketName = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = TicketData_TicketSkuDetail__ProtoDecoder.meta_closing_sell_time;
        if (dataNode.contains(interfaceC21252217zR7)) {
            ticketSkuDetail.closingSellTime = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = TicketData_TicketSkuDetail__ProtoDecoder.meta_sku_id;
        if (dataNode.contains(interfaceC21252217zR8)) {
            ticketSkuDetail.skuId = ((Long) dataNode.get(interfaceC21252217zR8)).longValue();
        }
        return ticketSkuDetail;
    }
}
