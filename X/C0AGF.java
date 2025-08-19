package X;

import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketPriceInfo;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketPriceInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGF, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AGF {
    public static InterfaceC21248117ym LIZIZ() {
        return TicketPriceInfo__ProtoDecoder.META;
    }

    public static TicketPriceInfo LIZ(FlexDataNode dataNode) {
        List<Integer> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TicketPriceInfo ticketPriceInfo = new TicketPriceInfo();
        TicketPriceInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TicketPriceInfo__ProtoDecoder.meta_full_price;
        if (dataNode.contains(interfaceC21252217zR)) {
            ticketPriceInfo.fullPrice = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TicketPriceInfo__ProtoDecoder.meta_amount;
        if (dataNode.contains(interfaceC21252217zR2)) {
            ticketPriceInfo.amount = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TicketPriceInfo__ProtoDecoder.meta_currency;
        if (dataNode.contains(interfaceC21252217zR3)) {
            ticketPriceInfo.currency = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TicketPriceInfo__ProtoDecoder.meta_pos;
        if (dataNode.contains(interfaceC21252217zR4)) {
            ticketPriceInfo.unitPosition = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = TicketPriceInfo__ProtoDecoder.meta_pay_type;
        if (dataNode.contains(interfaceC21252217zR5)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR5);
        } else {
            if (ticketPriceInfo.payTypeList == null) {
                arrayList = new ArrayList<>();
            }
            return ticketPriceInfo;
        }
        ticketPriceInfo.payTypeList = arrayList;
        return ticketPriceInfo;
    }
}
