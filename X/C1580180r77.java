package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelChatMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r77, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580180r77 {
    public static C1580190r78 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1580190r78 c1580190r78 = new C1580190r78();
        RoomChannelChatMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomChannelChatMessage__ProtoDecoder.meta_rtf_content_v2;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1580190r78.d = (Text) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomChannelChatMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1580190r78.b = (User) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomChannelChatMessage__ProtoDecoder.meta_mention;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1580190r78.f = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomChannelChatMessage__ProtoDecoder.meta_show_identity;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1580190r78.e = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomChannelChatMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c1580190r78.c = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RoomChannelChatMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c1580190r78.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR6);
        }
        return c1580190r78;
    }
}
