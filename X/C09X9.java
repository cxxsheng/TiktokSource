package X;

import com.bytedance.android.livesdk.message.model.BindingGiftMessage;
import com.bytedance.android.livesdk.message.model.BindingGiftMessage__ProtoDecoder;
import com.bytedance.android.livesdk.message.model.GiftMessage;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09X9, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09X9 {
    public static InterfaceC21248117ym LIZIZ() {
        return BindingGiftMessage__ProtoDecoder.META;
    }

    public static BindingGiftMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        BindingGiftMessage bindingGiftMessage = new BindingGiftMessage();
        ((ReflectiveFlexDataNode) bindingGiftMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        BindingGiftMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BindingGiftMessage__ProtoDecoder.meta_msg;
        if (dataNode.contains(interfaceC21252217zR)) {
            bindingGiftMessage.giftMessage = (GiftMessage) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BindingGiftMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            bindingGiftMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return bindingGiftMessage;
    }
}
