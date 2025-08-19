package X;

import com.bytedance.android.livesdk.message.model.LuckyBoxEndMessage;
import com.bytedance.android.livesdk.message.model.LuckyBoxEndMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Xd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2429409Xd {
    public static InterfaceC21248117ym LIZIZ() {
        return LuckyBoxEndMessage__ProtoDecoder.META;
    }

    public static LuckyBoxEndMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LuckyBoxEndMessage luckyBoxEndMessage = new LuckyBoxEndMessage();
        ((ReflectiveFlexDataNode) luckyBoxEndMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LuckyBoxEndMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LuckyBoxEndMessage__ProtoDecoder.meta_box_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            luckyBoxEndMessage.boxId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LuckyBoxEndMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            luckyBoxEndMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return luckyBoxEndMessage;
    }
}
