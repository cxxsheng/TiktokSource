package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.model.InteractListResponse;
import com.bytedance.android.livesdk.chatroom.model.InteractListResponse_LinkmicInteractItem__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASU, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ASU {
    public static InteractListResponse.LinkmicInteractItem LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        InteractListResponse.LinkmicInteractItem linkmicInteractItem = new InteractListResponse.LinkmicInteractItem();
        ((ReflectiveFlexDataNode) linkmicInteractItem.getDataNode()).setupFieldValueMapFrom(dataNode);
        InteractListResponse_LinkmicInteractItem__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = InteractListResponse_LinkmicInteractItem__ProtoDecoder.meta_arrival_version;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkmicInteractItem.arrivalVersion = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = InteractListResponse_LinkmicInteractItem__ProtoDecoder.meta_playmode;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkmicInteractItem.playModeId = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = InteractListResponse_LinkmicInteractItem__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkmicInteractItem.type = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = InteractListResponse_LinkmicInteractItem__ProtoDecoder.meta_arrival_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkmicInteractItem.updateArrival = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = InteractListResponse_LinkmicInteractItem__ProtoDecoder.meta_new_arrival;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkmicInteractItem.newArrival = ((Boolean) dataNode.get(interfaceC21252217zR5)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = InteractListResponse_LinkmicInteractItem__ProtoDecoder.meta_data_type;
        if (dataNode.contains(interfaceC21252217zR6)) {
            linkmicInteractItem.gameDataType = ((Integer) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = InteractListResponse_LinkmicInteractItem__ProtoDecoder.meta_desc;
        if (dataNode.contains(interfaceC21252217zR7)) {
            linkmicInteractItem.desc = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = InteractListResponse_LinkmicInteractItem__ProtoDecoder.meta_interact_info;
        if (dataNode.contains(interfaceC21252217zR8)) {
            linkmicInteractItem.interactInfo = (InteractListResponse.OpenPlatformInteractInfo) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = InteractListResponse_LinkmicInteractItem__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR9)) {
            linkmicInteractItem.icon = (ImageModel) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = InteractListResponse_LinkmicInteractItem__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR10)) {
            linkmicInteractItem.title = (String) dataNode.get(interfaceC21252217zR10);
        }
        return linkmicInteractItem;
    }
}
