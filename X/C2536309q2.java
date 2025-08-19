package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.PrivilegeScreenChatMessage;
import com.bytedance.android.livesdk.message.model.PrivilegeScreenChatMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09q2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2536309q2 {
    public static InterfaceC21248117ym LIZIZ() {
        return PrivilegeScreenChatMessage__ProtoDecoder.META;
    }

    public static PrivilegeScreenChatMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        PrivilegeScreenChatMessage privilegeScreenChatMessage = new PrivilegeScreenChatMessage();
        ((ReflectiveFlexDataNode) privilegeScreenChatMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        PrivilegeScreenChatMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PrivilegeScreenChatMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            privilegeScreenChatMessage.user = (User) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PrivilegeScreenChatMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            privilegeScreenChatMessage.content = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = PrivilegeScreenChatMessage__ProtoDecoder.meta_public_area_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            privilegeScreenChatMessage.publicAreaCommon = (PublicAreaCommon) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = PrivilegeScreenChatMessage__ProtoDecoder.meta_style;
        if (dataNode.contains(interfaceC21252217zR4)) {
            privilegeScreenChatMessage.style = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = PrivilegeScreenChatMessage__ProtoDecoder.meta_activity_danmu_background;
        if (dataNode.contains(interfaceC21252217zR5)) {
            privilegeScreenChatMessage.skin = ((Long) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = PrivilegeScreenChatMessage__ProtoDecoder.meta_rtf_content_v2;
        if (dataNode.contains(interfaceC21252217zR6)) {
            privilegeScreenChatMessage.richDisplayText = (Text) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = PrivilegeScreenChatMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR7)) {
            privilegeScreenChatMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR7);
        }
        return privilegeScreenChatMessage;
    }
}
