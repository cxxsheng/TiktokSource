package X;

import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage_InitLinkmicContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2593509zG {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBigEventMessage_InitLinkmicContent__ProtoDecoder.META;
    }

    public static LinkMicBigEventMessage.InitLinkmicContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBigEventMessage.InitLinkmicContent initLinkmicContent = new LinkMicBigEventMessage.InitLinkmicContent();
        ((ReflectiveFlexDataNode) initLinkmicContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBigEventMessage_InitLinkmicContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBigEventMessage_InitLinkmicContent__ProtoDecoder.meta_target_mode;
        if (dataNode.contains(interfaceC21252217zR)) {
            initLinkmicContent.target_mode = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        return initLinkmicContent;
    }
}
