package X;

import com.bytedance.android.livesdk.announce.RedPacket;
import com.bytedance.android.livesdk.announce.RedPacket__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AH3, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AH3 {
    public static InterfaceC21248117ym LIZIZ() {
        return RedPacket__ProtoDecoder.META;
    }

    public static RedPacket LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RedPacket redPacket = new RedPacket();
        RedPacket__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RedPacket__ProtoDecoder.meta_orderNo;
        if (dataNode.contains(interfaceC21252217zR)) {
            redPacket.orderNo = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RedPacket__ProtoDecoder.meta_amount;
        if (dataNode.contains(interfaceC21252217zR2)) {
            redPacket.amount = (Long) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RedPacket__ProtoDecoder.meta_currency;
        if (dataNode.contains(interfaceC21252217zR3)) {
            redPacket.currency = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RedPacket__ProtoDecoder.meta_prompt;
        if (dataNode.contains(interfaceC21252217zR4)) {
            redPacket.prompt = (String) dataNode.get(interfaceC21252217zR4);
        }
        return redPacket;
    }
}
