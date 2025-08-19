package X;

import com.bytedance.android.live.anchorlink.network.model.AnchorPermitData;
import com.bytedance.android.live.anchorlink.network.model.AnchorPermitData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AOO, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AOO {
    public static InterfaceC21248117ym LIZIZ() {
        return AnchorPermitData__ProtoDecoder.META;
    }

    public static AnchorPermitData LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AnchorPermitData anchorPermitData = new AnchorPermitData();
        ((ReflectiveFlexDataNode) anchorPermitData.getDataNode()).setupFieldValueMapFrom(dataNode);
        AnchorPermitData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorPermitData__ProtoDecoder.meta_access_key;
        if (dataNode.contains(interfaceC21252217zR)) {
            anchorPermitData.accessKey = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnchorPermitData__ProtoDecoder.meta_joinable;
        if (dataNode.contains(interfaceC21252217zR2)) {
            anchorPermitData.canJoinChannelDirectly = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AnchorPermitData__ProtoDecoder.meta_confluence_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            anchorPermitData.confluenceType = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = AnchorPermitData__ProtoDecoder.meta_rtc_app_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            anchorPermitData.rtcAppId = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = AnchorPermitData__ProtoDecoder.meta_from_uid;
        if (dataNode.contains(interfaceC21252217zR5)) {
            anchorPermitData.fromUid = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = AnchorPermitData__ProtoDecoder.meta_to_uid;
        if (dataNode.contains(interfaceC21252217zR6)) {
            anchorPermitData.toUid = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = AnchorPermitData__ProtoDecoder.meta_from_room_id;
        if (dataNode.contains(interfaceC21252217zR7)) {
            anchorPermitData.fromRoomId = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = AnchorPermitData__ProtoDecoder.meta_to_room_id;
        if (dataNode.contains(interfaceC21252217zR8)) {
            anchorPermitData.toRoomId = ((Long) dataNode.get(interfaceC21252217zR8)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = AnchorPermitData__ProtoDecoder.meta_link_mic_type;
        if (dataNode.contains(interfaceC21252217zR9)) {
            anchorPermitData.linkMicType = ((Integer) dataNode.get(interfaceC21252217zR9)).intValue();
        }
        return anchorPermitData;
    }
}
