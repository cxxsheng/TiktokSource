package X;

import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_GuestBattleBubbleGuideContent__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2595109zW {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicGuideMessage_GuestBattleBubbleGuideContent__ProtoDecoder.META;
    }

    public static LinkMicGuideMessage.GuestBattleBubbleGuideContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicGuideMessage.GuestBattleBubbleGuideContent guestBattleBubbleGuideContent = new LinkMicGuideMessage.GuestBattleBubbleGuideContent();
        ((ReflectiveFlexDataNode) guestBattleBubbleGuideContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicGuideMessage_GuestBattleBubbleGuideContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicGuideMessage_GuestBattleBubbleGuideContent__ProtoDecoder.meta_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            guestBattleBubbleGuideContent.text = (Text) dataNode.get(interfaceC21252217zR);
        }
        return guestBattleBubbleGuideContent;
    }
}
