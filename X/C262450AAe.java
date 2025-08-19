package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.PriceInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.PriceInfo_StandardMoney__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AAe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262450AAe {
    public static PriceInfo.StandardMoney LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        PriceInfo.StandardMoney standardMoney = new PriceInfo.StandardMoney();
        ((ReflectiveFlexDataNode) standardMoney.getDataNode()).setupFieldValueMapFrom(dataNode);
        PriceInfo_StandardMoney__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PriceInfo_StandardMoney__ProtoDecoder.meta_currency_name;
        if (dataNode.contains(interfaceC21252217zR)) {
            standardMoney.currencyName = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PriceInfo_StandardMoney__ProtoDecoder.meta_money;
        if (dataNode.contains(interfaceC21252217zR2)) {
            standardMoney.money = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return standardMoney;
    }
}
