package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.livesdk.message.model.LinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdk.message.model.LinkMicDynamicEmojiMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AD4, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AD4 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicDynamicEmojiMessage__ProtoDecoder.META;
    }

    public static LinkMicDynamicEmojiMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicDynamicEmojiMessage linkMicDynamicEmojiMessage = new LinkMicDynamicEmojiMessage();
        ((ReflectiveFlexDataNode) linkMicDynamicEmojiMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicDynamicEmojiMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicDynamicEmojiMessage__ProtoDecoder.meta_from_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicDynamicEmojiMessage.fromUser = (User) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicDynamicEmojiMessage__ProtoDecoder.meta_to_user;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicDynamicEmojiMessage.toUser = (User) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicDynamicEmojiMessage__ProtoDecoder.meta_emoji;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicDynamicEmojiMessage.dynamicEmoji = (TalkRoomDynamicEmoji) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkMicDynamicEmojiMessage__ProtoDecoder.meta_emoji_image_result;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkMicDynamicEmojiMessage.randomEmojiImage = (ImageModel) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkMicDynamicEmojiMessage__ProtoDecoder.meta_public_area_common;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkMicDynamicEmojiMessage.publicAreaCommon = (PublicAreaCommon) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkMicDynamicEmojiMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            linkMicDynamicEmojiMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR6);
        }
        return linkMicDynamicEmojiMessage;
    }
}
