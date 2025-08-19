package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.model.interact.FriendChatResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.FriendChatResponse__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASV, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ASV {
    public static FriendChatResponse LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        FriendChatResponse friendChatResponse = new FriendChatResponse();
        FriendChatResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FriendChatResponse__ProtoDecoder.meta_msg_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            friendChatResponse.msgId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FriendChatResponse__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            friendChatResponse.id = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = FriendChatResponse__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR3)) {
            friendChatResponse.content = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = FriendChatResponse__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR4)) {
            friendChatResponse.user = (User) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = FriendChatResponse__ProtoDecoder.meta_display_text;
        if (dataNode.contains(interfaceC21252217zR5)) {
            friendChatResponse.displayText = (Text) dataNode.get(interfaceC21252217zR5);
        }
        return friendChatResponse;
    }
}
