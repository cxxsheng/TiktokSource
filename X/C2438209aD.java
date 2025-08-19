package X;

import com.bytedance.android.livesdk.message.model.LinkMicPositionVerifyItem;
import com.bytedance.android.livesdk.message.model.LinkMicPositionVerifyItem__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09aD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2438209aD {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicPositionVerifyItem__ProtoDecoder.META;
    }

    public static LinkMicPositionVerifyItem LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicPositionVerifyItem linkMicPositionVerifyItem = new LinkMicPositionVerifyItem();
        ((ReflectiveFlexDataNode) linkMicPositionVerifyItem.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicPositionVerifyItem__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicPositionVerifyItem__ProtoDecoder.meta_position;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicPositionVerifyItem.position = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicPositionVerifyItem__ProtoDecoder.meta_position_name;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicPositionVerifyItem.positionName = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicPositionVerifyItem__ProtoDecoder.meta_verify_status;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicPositionVerifyItem.verifyStatus = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkMicPositionVerifyItem__ProtoDecoder.meta_position_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkMicPositionVerifyItem.positionType = ((Integer) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        return linkMicPositionVerifyItem;
    }
}
