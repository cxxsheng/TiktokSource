package X;

import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_TeamFightBubbleGuideContent__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2595209zX {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicGuideMessage_TeamFightBubbleGuideContent__ProtoDecoder.META;
    }

    public static LinkMicGuideMessage.TeamFightBubbleGuideContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicGuideMessage.TeamFightBubbleGuideContent teamFightBubbleGuideContent = new LinkMicGuideMessage.TeamFightBubbleGuideContent();
        ((ReflectiveFlexDataNode) teamFightBubbleGuideContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicGuideMessage_TeamFightBubbleGuideContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicGuideMessage_TeamFightBubbleGuideContent__ProtoDecoder.meta_toast_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            teamFightBubbleGuideContent.text = (Text) dataNode.get(interfaceC21252217zR);
        }
        return teamFightBubbleGuideContent;
    }
}
