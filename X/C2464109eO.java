package X;

import com.bytedance.android.livesdk.message.model.InRoomBannerMessage;
import com.bytedance.android.livesdk.message.model.InRoomBannerMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09eO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2464109eO {
    public static InterfaceC21248117ym LIZIZ() {
        return InRoomBannerMessage__ProtoDecoder.META;
    }

    public static InRoomBannerMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        InRoomBannerMessage inRoomBannerMessage = new InRoomBannerMessage();
        ((ReflectiveFlexDataNode) inRoomBannerMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        InRoomBannerMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = InRoomBannerMessage__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR)) {
            inRoomBannerMessage.extra = (JsonObject) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = InRoomBannerMessage__ProtoDecoder.meta_position;
        if (dataNode.contains(interfaceC21252217zR2)) {
            inRoomBannerMessage.position = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = InRoomBannerMessage__ProtoDecoder.meta_container_url;
        if (dataNode.contains(interfaceC21252217zR3)) {
            inRoomBannerMessage.h5Url = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = InRoomBannerMessage__ProtoDecoder.meta_lynx_container_url;
        if (dataNode.contains(interfaceC21252217zR4)) {
            inRoomBannerMessage.lynxUrl = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = InRoomBannerMessage__ProtoDecoder.meta_container_type;
        if (dataNode.contains(interfaceC21252217zR5)) {
            inRoomBannerMessage.containerType = ((Integer) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = InRoomBannerMessage__ProtoDecoder.meta_op_type;
        if (dataNode.contains(interfaceC21252217zR6)) {
            inRoomBannerMessage.operationType = ((Integer) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = InRoomBannerMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR7)) {
            inRoomBannerMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR7);
        }
        return inRoomBannerMessage;
    }
}
