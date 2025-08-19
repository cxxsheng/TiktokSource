package X;

import com.bytedance.android.livesdk.message.model.GuideMessage;
import com.bytedance.android.livesdk.message.model.GuideMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Zc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2434509Zc {
    public static InterfaceC21248117ym LIZIZ() {
        return GuideMessage__ProtoDecoder.META;
    }

    public static GuideMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        GuideMessage guideMessage = new GuideMessage();
        ((ReflectiveFlexDataNode) guideMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        GuideMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GuideMessage__ProtoDecoder.meta_guide_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            guideMessage.guideType = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GuideMessage__ProtoDecoder.meta_gift_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            guideMessage.giftId = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GuideMessage__ProtoDecoder.meta_description;
        if (dataNode.contains(interfaceC21252217zR3)) {
            guideMessage.description = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GuideMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR4)) {
            guideMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR4);
        }
        return guideMessage;
    }
}
