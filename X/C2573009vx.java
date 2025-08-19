package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.VideoShareMessage;
import com.bytedance.android.livesdk.message.model.VideoShareMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09vx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2573009vx {
    public static InterfaceC21248117ym LIZIZ() {
        return VideoShareMessage__ProtoDecoder.META;
    }

    public static VideoShareMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VideoShareMessage videoShareMessage = new VideoShareMessage();
        ((ReflectiveFlexDataNode) videoShareMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        VideoShareMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VideoShareMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            videoShareMessage.userInfo = (User) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VideoShareMessage__ProtoDecoder.meta_item_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            videoShareMessage.itemId = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = VideoShareMessage__ProtoDecoder.meta_item_id_str;
        if (dataNode.contains(interfaceC21252217zR3)) {
            videoShareMessage.itemIdStr = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = VideoShareMessage__ProtoDecoder.meta_item_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            videoShareMessage.itemType = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = VideoShareMessage__ProtoDecoder.meta_item_type_str;
        if (dataNode.contains(interfaceC21252217zR5)) {
            videoShareMessage.itemTypeStr = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = VideoShareMessage__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR6)) {
            videoShareMessage.title = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = VideoShareMessage__ProtoDecoder.meta_public_area_common;
        if (dataNode.contains(interfaceC21252217zR7)) {
            videoShareMessage.publicAreaCommon = (PublicAreaCommon) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = VideoShareMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR8)) {
            videoShareMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR8);
        }
        return videoShareMessage;
    }
}
