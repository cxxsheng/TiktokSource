package X;

import com.bytedance.android.livesdk.chatroom.model.UserInfoDuringLinkmic;
import com.bytedance.android.livesdk.chatroom.model.UserInfoDuringLinkmic__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARY, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ARY {
    public static UserInfoDuringLinkmic LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        UserInfoDuringLinkmic userInfoDuringLinkmic = new UserInfoDuringLinkmic();
        ((ReflectiveFlexDataNode) userInfoDuringLinkmic.getDataNode()).setupFieldValueMapFrom(dataNode);
        UserInfoDuringLinkmic__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UserInfoDuringLinkmic__ProtoDecoder.meta_score_more_than;
        if (dataNode.contains(interfaceC21252217zR)) {
            userInfoDuringLinkmic.scoreBeyond = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = UserInfoDuringLinkmic__ProtoDecoder.meta_add_followers_count;
        if (dataNode.contains(interfaceC21252217zR2)) {
            userInfoDuringLinkmic.addFollowerCount = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = UserInfoDuringLinkmic__ProtoDecoder.meta_add_fan_ticket_str;
        if (dataNode.contains(interfaceC21252217zR3)) {
            userInfoDuringLinkmic.fanTicket = (String) dataNode.get(interfaceC21252217zR3);
        }
        return userInfoDuringLinkmic;
    }
}
