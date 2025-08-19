package X;

import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketBriefData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketBriefData__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketPriceInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGG, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AGG {
    public static InterfaceC21248117ym LIZIZ() {
        return TicketBriefData__ProtoDecoder.META;
    }

    public static TicketBriefData LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TicketBriefData ticketBriefData = new TicketBriefData();
        TicketBriefData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TicketBriefData__ProtoDecoder.meta_price;
        if (dataNode.contains(interfaceC21252217zR)) {
            ticketBriefData.price = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TicketBriefData__ProtoDecoder.meta_pay_ab_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            ticketBriefData.jumpType = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TicketBriefData__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR3)) {
            ticketBriefData.title = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TicketBriefData__ProtoDecoder.meta_price_info;
        if (dataNode.contains(interfaceC21252217zR4)) {
            ticketBriefData.ticketPriceInfo = (TicketPriceInfo) dataNode.get(interfaceC21252217zR4);
        }
        return ticketBriefData;
    }
}
