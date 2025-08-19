package X;

import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus_Style__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384351IFi {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomAuthStatus_Style__ProtoDecoder.META;
    }

    public static RoomAuthStatus.Style LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomAuthStatus.Style style = new RoomAuthStatus.Style();
        ((ReflectiveFlexDataNode) style.getDataNode()).setupFieldValueMapFrom(dataNode);
        RoomAuthStatus_Style__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomAuthStatus_Style__ProtoDecoder.meta_AnchorSwitchForPaidLive;
        if (dataNode.contains(interfaceC21252217zR)) {
            style.anchorSwitchForPaidLive = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomAuthStatus_Style__ProtoDecoder.meta_SwitchStatusTipMsg;
        if (dataNode.contains(interfaceC21252217zR2)) {
            style.switchStatusTipMsg = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomAuthStatus_Style__ProtoDecoder.meta_Content;
        if (dataNode.contains(interfaceC21252217zR3)) {
            style.content = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomAuthStatus_Style__ProtoDecoder.meta_ContentForPaidLive;
        if (dataNode.contains(interfaceC21252217zR4)) {
            style.contentForPaidLive = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomAuthStatus_Style__ProtoDecoder.meta_SwitchStatusAnchorTipMsg;
        if (dataNode.contains(interfaceC21252217zR5)) {
            style.switchStatusAnchorTipMsg = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RoomAuthStatus_Style__ProtoDecoder.meta_UnableStyle;
        if (dataNode.contains(interfaceC21252217zR6)) {
            style.unableStyle = ((Integer) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = RoomAuthStatus_Style__ProtoDecoder.meta_AnchorSwitch;
        if (dataNode.contains(interfaceC21252217zR7)) {
            style.anchorSwitch = ((Integer) dataNode.get(interfaceC21252217zR7)).intValue();
        }
        return style;
    }
}
