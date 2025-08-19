package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.LinkMicFriendOnlineMessage;
import com.bytedance.android.livesdk.message.model.LinkMicFriendOnlineMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09cW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2452509cW {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicFriendOnlineMessage__ProtoDecoder.META;
    }

    public static LinkMicFriendOnlineMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicFriendOnlineMessage linkMicFriendOnlineMessage = new LinkMicFriendOnlineMessage();
        ((ReflectiveFlexDataNode) linkMicFriendOnlineMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicFriendOnlineMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicFriendOnlineMessage__ProtoDecoder.meta_friend;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicFriendOnlineMessage.friend = (User) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicFriendOnlineMessage__ProtoDecoder.meta_in_room;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicFriendOnlineMessage.isInRoom = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicFriendOnlineMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicFriendOnlineMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return linkMicFriendOnlineMessage;
    }
}
