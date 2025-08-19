package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateLinkTypeApplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateLinkTypeApplyContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALE, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ALE {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerUpdateLinkTypeApplyContent__ProtoDecoder.META;
    }

    public static LinkerUpdateLinkTypeApplyContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkerUpdateLinkTypeApplyContent linkerUpdateLinkTypeApplyContent = new LinkerUpdateLinkTypeApplyContent();
        ((ReflectiveFlexDataNode) linkerUpdateLinkTypeApplyContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkerUpdateLinkTypeApplyContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkerUpdateLinkTypeApplyContent__ProtoDecoder.meta_client_no_toast;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkerUpdateLinkTypeApplyContent.clientNoToast = (Boolean) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkerUpdateLinkTypeApplyContent__ProtoDecoder.meta_from_user_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkerUpdateLinkTypeApplyContent.fromUserId = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkerUpdateLinkTypeApplyContent__ProtoDecoder.meta_toast;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkerUpdateLinkTypeApplyContent.toast = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkerUpdateLinkTypeApplyContent__ProtoDecoder.meta_to_user_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkerUpdateLinkTypeApplyContent.toUserId = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkerUpdateLinkTypeApplyContent__ProtoDecoder.meta_to_open_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkerUpdateLinkTypeApplyContent.toOpenId = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkerUpdateLinkTypeApplyContent__ProtoDecoder.meta_source;
        if (dataNode.contains(interfaceC21252217zR6)) {
            linkerUpdateLinkTypeApplyContent.source = ((Integer) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = LinkerUpdateLinkTypeApplyContent__ProtoDecoder.meta_link_type;
        if (dataNode.contains(interfaceC21252217zR7)) {
            linkerUpdateLinkTypeApplyContent.linkType = ((Integer) dataNode.get(interfaceC21252217zR7)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = LinkerUpdateLinkTypeApplyContent__ProtoDecoder.meta_ack_message;
        if (dataNode.contains(interfaceC21252217zR8)) {
            linkerUpdateLinkTypeApplyContent.ackMessage = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = LinkerUpdateLinkTypeApplyContent__ProtoDecoder.meta_from_open_id;
        if (dataNode.contains(interfaceC21252217zR9)) {
            linkerUpdateLinkTypeApplyContent.fromOpenId = (String) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = LinkerUpdateLinkTypeApplyContent__ProtoDecoder.meta_show_type;
        if (dataNode.contains(interfaceC21252217zR10)) {
            linkerUpdateLinkTypeApplyContent.showType = ((Integer) dataNode.get(interfaceC21252217zR10)).longValue();
        }
        return linkerUpdateLinkTypeApplyContent;
    }
}
