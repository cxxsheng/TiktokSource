package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelEmojiChatMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r76, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580170r76 {
    public static C1580160r75 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1580160r75 c1580160r75 = new C1580160r75();
        RoomChannelEmojiChatMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomChannelEmojiChatMessage__ProtoDecoder.meta_emoji_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1580160r75.c = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomChannelEmojiChatMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1580160r75.b = (User) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomChannelEmojiChatMessage__ProtoDecoder.meta_emoji_content;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1580160r75.d = (Text) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomChannelEmojiChatMessage__ProtoDecoder.meta_default_content;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1580160r75.e = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomChannelEmojiChatMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c1580160r75.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR5);
        }
        return c1580160r75;
    }
}
