package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateLinkTypeReplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateLinkTypeReplyContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AJl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264860AJl {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerUpdateLinkTypeReplyContent__ProtoDecoder.META;
    }

    public static LinkerUpdateLinkTypeReplyContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkerUpdateLinkTypeReplyContent linkerUpdateLinkTypeReplyContent = new LinkerUpdateLinkTypeReplyContent();
        ((ReflectiveFlexDataNode) linkerUpdateLinkTypeReplyContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkerUpdateLinkTypeReplyContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkerUpdateLinkTypeReplyContent__ProtoDecoder.meta_from_open_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkerUpdateLinkTypeReplyContent._fromOpenId = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkerUpdateLinkTypeReplyContent__ProtoDecoder.meta_from_user_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkerUpdateLinkTypeReplyContent._fromUserId = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkerUpdateLinkTypeReplyContent__ProtoDecoder.meta_to_open_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkerUpdateLinkTypeReplyContent._toOpenId = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkerUpdateLinkTypeReplyContent__ProtoDecoder.meta_reply_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkerUpdateLinkTypeReplyContent.replyType = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkerUpdateLinkTypeReplyContent__ProtoDecoder.meta_to_user_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkerUpdateLinkTypeReplyContent._toUserId = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkerUpdateLinkTypeReplyContent__ProtoDecoder.meta_reply_prompts;
        if (dataNode.contains(interfaceC21252217zR6)) {
            linkerUpdateLinkTypeReplyContent.prompts = (String) dataNode.get(interfaceC21252217zR6);
        }
        return linkerUpdateLinkTypeReplyContent;
    }
}
