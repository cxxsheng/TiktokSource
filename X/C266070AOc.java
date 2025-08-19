package X;

import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import com.bytedance.android.livesdkapi.depend.model.ChargeDeal_CurrencyPrice__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AOc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266070AOc {
    public static InterfaceC21248117ym LIZIZ() {
        return ChargeDeal_CurrencyPrice__ProtoDecoder.META;
    }

    public static ChargeDeal.CurrencyPrice LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ChargeDeal.CurrencyPrice currencyPrice = new ChargeDeal.CurrencyPrice();
        ((ReflectiveFlexDataNode) currencyPrice.getDataNode()).setupFieldValueMapFrom(dataNode);
        ChargeDeal_CurrencyPrice__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ChargeDeal_CurrencyPrice__ProtoDecoder.meta_price;
        if (dataNode.contains(interfaceC21252217zR)) {
            currencyPrice.price = ((Integer) dataNode.get(interfaceC21252217zR)).toString();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ChargeDeal_CurrencyPrice__ProtoDecoder.meta_price_show_form;
        if (dataNode.contains(interfaceC21252217zR2)) {
            currencyPrice.priceShowForm = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ChargeDeal_CurrencyPrice__ProtoDecoder.meta_currency;
        if (dataNode.contains(interfaceC21252217zR3)) {
            currencyPrice.currency = (String) dataNode.get(interfaceC21252217zR3);
        }
        return currencyPrice;
    }
}
