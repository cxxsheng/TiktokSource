package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress;
import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AYL, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AYL {
    public static VSMsgBoardDress LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VSMsgBoardDress vSMsgBoardDress = new VSMsgBoardDress();
        VSMsgBoardDress__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VSMsgBoardDress__ProtoDecoder.meta_badge_mini_icon;
        if (dataNode.contains(interfaceC21252217zR)) {
            vSMsgBoardDress.badgeMiniIcon = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = VSMsgBoardDress__ProtoDecoder.meta_dress_image;
        if (dataNode.contains(interfaceC21252217zR2)) {
            vSMsgBoardDress.dressImage = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = VSMsgBoardDress__ProtoDecoder.meta_dress_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            vSMsgBoardDress.dressType = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = VSMsgBoardDress__ProtoDecoder.meta_dress_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            vSMsgBoardDress.dressId = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = VSMsgBoardDress__ProtoDecoder.meta_has_paid;
        if (dataNode.contains(interfaceC21252217zR5)) {
            vSMsgBoardDress.hasPaid = ((Integer) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = VSMsgBoardDress__ProtoDecoder.meta_badge_detail_info;
        if (dataNode.contains(interfaceC21252217zR6)) {
            vSMsgBoardDress.badgeDetailInfo = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = VSMsgBoardDress__ProtoDecoder.meta_dress_color;
        if (dataNode.contains(interfaceC21252217zR7)) {
            vSMsgBoardDress.dressColor = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = VSMsgBoardDress__ProtoDecoder.meta_paid_type;
        if (dataNode.contains(interfaceC21252217zR8)) {
            vSMsgBoardDress.paidType = ((Integer) dataNode.get(interfaceC21252217zR8)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = VSMsgBoardDress__ProtoDecoder.meta_entity_id;
        if (dataNode.contains(interfaceC21252217zR9)) {
            vSMsgBoardDress.entityId = ((Long) dataNode.get(interfaceC21252217zR9)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = VSMsgBoardDress__ProtoDecoder.meta_dress_name;
        if (dataNode.contains(interfaceC21252217zR10)) {
            vSMsgBoardDress.dressName = (String) dataNode.get(interfaceC21252217zR10);
        }
        return vSMsgBoardDress;
    }
}
