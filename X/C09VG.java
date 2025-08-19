package X;

import com.bytedance.android.livesdk.message.model.LinkMicTeamFightMessage;
import com.bytedance.android.livesdk.message.model.LinkMicTeamFightMessage_LinkMicTeamFightCreateContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09VG, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09VG {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicTeamFightMessage_LinkMicTeamFightCreateContent__ProtoDecoder.META;
    }

    public static LinkMicTeamFightMessage.LinkMicTeamFightCreateContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicTeamFightMessage.LinkMicTeamFightCreateContent linkMicTeamFightCreateContent = new LinkMicTeamFightMessage.LinkMicTeamFightCreateContent();
        ((ReflectiveFlexDataNode) linkMicTeamFightCreateContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicTeamFightMessage_LinkMicTeamFightCreateContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicTeamFightMessage_LinkMicTeamFightCreateContent__ProtoDecoder.meta_reason;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicTeamFightCreateContent.reason = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        return linkMicTeamFightCreateContent;
    }
}
