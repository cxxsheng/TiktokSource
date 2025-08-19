package X;

import com.bytedance.android.livesdk.message.model.ControlMessage;
import com.bytedance.android.livesdk.message.model.ControlMessage_Extra__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09kB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2500009kB {
    public static InterfaceC21248117ym LIZIZ() {
        return ControlMessage_Extra__ProtoDecoder.META;
    }

    public static ControlMessage.Extra LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ControlMessage.Extra extra = new ControlMessage.Extra();
        ((ReflectiveFlexDataNode) extra.getDataNode()).setupFieldValueMapFrom(dataNode);
        ControlMessage_Extra__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ControlMessage_Extra__ProtoDecoder.meta_ban_info_url;
        if (dataNode.contains(interfaceC21252217zR)) {
            extra.banInfoUrl = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ControlMessage_Extra__ProtoDecoder.meta_reason_no;
        if (dataNode.contains(interfaceC21252217zR2)) {
            extra.reasonNo = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ControlMessage_Extra__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR3)) {
            extra.title = (Text) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ControlMessage_Extra__ProtoDecoder.meta_violation_reason;
        if (dataNode.contains(interfaceC21252217zR4)) {
            extra.violationReason = (Text) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ControlMessage_Extra__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR5)) {
            extra.illegalText = (Text) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ControlMessage_Extra__ProtoDecoder.meta_source;
        if (dataNode.contains(interfaceC21252217zR6)) {
            extra.source = (String) dataNode.get(interfaceC21252217zR6);
        }
        return extra;
    }
}
