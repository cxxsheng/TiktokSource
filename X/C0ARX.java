package X;

import com.bytedance.android.livesdk.chatroom.model.LeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.LeaveChannelResponse__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.model.UserInfoDuringLinkmic;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARX, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ARX {
    public static LeaveChannelResponse LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LeaveChannelResponse leaveChannelResponse = new LeaveChannelResponse();
        ((ReflectiveFlexDataNode) leaveChannelResponse.getDataNode()).setupFieldValueMapFrom(dataNode);
        LeaveChannelResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LeaveChannelResponse__ProtoDecoder.meta_control_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            leaveChannelResponse.controlType = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LeaveChannelResponse__ProtoDecoder.meta_link_duration;
        if (dataNode.contains(interfaceC21252217zR2)) {
            leaveChannelResponse.link_duration = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LeaveChannelResponse__ProtoDecoder.meta_userinfo_during_linkmic;
        if (dataNode.contains(interfaceC21252217zR3)) {
            leaveChannelResponse.userInfoDuringLinkmic = (UserInfoDuringLinkmic) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LeaveChannelResponse__ProtoDecoder.meta_total_linked;
        if (dataNode.contains(interfaceC21252217zR4)) {
            leaveChannelResponse.totalLinkedNum = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LeaveChannelResponse__ProtoDecoder.meta_total_apply;
        if (dataNode.contains(interfaceC21252217zR5)) {
            leaveChannelResponse.totalApplyNum = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LeaveChannelResponse__ProtoDecoder.meta_paid_count;
        if (dataNode.contains(interfaceC21252217zR6)) {
            leaveChannelResponse.paid_count = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        return leaveChannelResponse;
    }
}
