package X;

import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage_SwitchAvatarVADModeContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2593009zB {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBigEventMessage_SwitchAvatarVADModeContent__ProtoDecoder.META;
    }

    public static LinkMicBigEventMessage.SwitchAvatarVADModeContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBigEventMessage.SwitchAvatarVADModeContent switchAvatarVADModeContent = new LinkMicBigEventMessage.SwitchAvatarVADModeContent();
        ((ReflectiveFlexDataNode) switchAvatarVADModeContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBigEventMessage_SwitchAvatarVADModeContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBigEventMessage_SwitchAvatarVADModeContent__ProtoDecoder.meta_mode;
        if (dataNode.contains(interfaceC21252217zR)) {
            switchAvatarVADModeContent.avatarVADMode = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        return switchAvatarVADModeContent;
    }
}
