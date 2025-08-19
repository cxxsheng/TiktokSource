package X;

import com.bytedance.android.livesdk.chatroom.model.interact.PaidLinkmicExplainCardInfo;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_NormalPaidLinkmicExplainCardContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09vo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2572109vo {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicGuideMessage_NormalPaidLinkmicExplainCardContent__ProtoDecoder.META;
    }

    public static LinkMicGuideMessage.NormalPaidLinkmicExplainCardContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicGuideMessage.NormalPaidLinkmicExplainCardContent normalPaidLinkmicExplainCardContent = new LinkMicGuideMessage.NormalPaidLinkmicExplainCardContent();
        ((ReflectiveFlexDataNode) normalPaidLinkmicExplainCardContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicGuideMessage_NormalPaidLinkmicExplainCardContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicGuideMessage_NormalPaidLinkmicExplainCardContent__ProtoDecoder.meta_explain_card_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            normalPaidLinkmicExplainCardContent.paidLinkmicExplainCardInfo = (PaidLinkmicExplainCardInfo) dataNode.get(interfaceC21252217zR);
        }
        return normalPaidLinkmicExplainCardContent;
    }
}
