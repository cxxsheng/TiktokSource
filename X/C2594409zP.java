package X;

import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_PKLinkBubbleContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2594409zP {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicGuideMessage_PKLinkBubbleContent__ProtoDecoder.META;
    }

    public static LinkMicGuideMessage.PKLinkBubbleContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicGuideMessage.PKLinkBubbleContent pKLinkBubbleContent = new LinkMicGuideMessage.PKLinkBubbleContent();
        LinkMicGuideMessage_PKLinkBubbleContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicGuideMessage_PKLinkBubbleContent__ProtoDecoder.meta_toast;
        if (dataNode.contains(interfaceC21252217zR)) {
            pKLinkBubbleContent.toast = (String) dataNode.get(interfaceC21252217zR);
        }
        return pKLinkBubbleContent;
    }
}
