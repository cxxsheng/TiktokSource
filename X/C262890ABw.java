package X;

import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData_PaidLivePriceInfoV2__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262890ABw {
    public static TicketData.PaidLivePriceInfoV2 LIZ(FlexDataNode dataNode) {
        List<Integer> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TicketData.PaidLivePriceInfoV2 paidLivePriceInfoV2 = new TicketData.PaidLivePriceInfoV2();
        ((ReflectiveFlexDataNode) paidLivePriceInfoV2.getDataNode()).setupFieldValueMapFrom(dataNode);
        TicketData_PaidLivePriceInfoV2__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TicketData_PaidLivePriceInfoV2__ProtoDecoder.meta_amount;
        if (dataNode.contains(interfaceC21252217zR)) {
            paidLivePriceInfoV2.amount = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TicketData_PaidLivePriceInfoV2__ProtoDecoder.meta_currency;
        if (dataNode.contains(interfaceC21252217zR2)) {
            paidLivePriceInfoV2.currency = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TicketData_PaidLivePriceInfoV2__ProtoDecoder.meta_pos;
        if (dataNode.contains(interfaceC21252217zR3)) {
            paidLivePriceInfoV2.unitPosition = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TicketData_PaidLivePriceInfoV2__ProtoDecoder.meta_pay_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR4);
        } else {
            if (paidLivePriceInfoV2.payTypeList == null) {
                arrayList = new ArrayList<>();
            }
            return paidLivePriceInfoV2;
        }
        paidLivePriceInfoV2.payTypeList = arrayList;
        return paidLivePriceInfoV2;
    }
}
