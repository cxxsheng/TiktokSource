package X;

import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_CreateGroupChatGuideContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2595609zb {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicGuideMessage_CreateGroupChatGuideContent__ProtoDecoder.META;
    }

    public static LinkMicGuideMessage.CreateGroupChatGuideContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicGuideMessage.CreateGroupChatGuideContent createGroupChatGuideContent = new LinkMicGuideMessage.CreateGroupChatGuideContent();
        ((ReflectiveFlexDataNode) createGroupChatGuideContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicGuideMessage_CreateGroupChatGuideContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicGuideMessage_CreateGroupChatGuideContent__ProtoDecoder.meta_anchor_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            createGroupChatGuideContent.anchorID = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicGuideMessage_CreateGroupChatGuideContent__ProtoDecoder.meta_header_text;
        if (dataNode.contains(interfaceC21252217zR2)) {
            createGroupChatGuideContent.headerText = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicGuideMessage_CreateGroupChatGuideContent__ProtoDecoder.meta_body_text;
        if (dataNode.contains(interfaceC21252217zR3)) {
            createGroupChatGuideContent.bodyText = (String) dataNode.get(interfaceC21252217zR3);
        }
        return createGroupChatGuideContent;
    }
}
