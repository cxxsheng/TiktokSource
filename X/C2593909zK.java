package X;

import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage_SwitchAvatarContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2593909zK {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBigEventMessage_SwitchAvatarContent__ProtoDecoder.META;
    }

    public static LinkMicBigEventMessage.SwitchAvatarContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBigEventMessage.SwitchAvatarContent switchAvatarContent = new LinkMicBigEventMessage.SwitchAvatarContent();
        ((ReflectiveFlexDataNode) switchAvatarContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBigEventMessage_SwitchAvatarContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBigEventMessage_SwitchAvatarContent__ProtoDecoder.meta_AvatarID;
        if (dataNode.contains(interfaceC21252217zR)) {
            switchAvatarContent.avatarId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        return switchAvatarContent;
    }
}
