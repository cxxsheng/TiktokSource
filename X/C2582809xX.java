package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.EmojiChatMessage;
import com.bytedance.android.livesdk.message.model.EmojiChatMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09xX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2582809xX {
    public static InterfaceC21248117ym LIZIZ() {
        return EmojiChatMessage__ProtoDecoder.META;
    }

    public static EmojiChatMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EmojiChatMessage emojiChatMessage = new EmojiChatMessage();
        ((ReflectiveFlexDataNode) emojiChatMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        EmojiChatMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EmojiChatMessage__ProtoDecoder.meta_default_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            emojiChatMessage.defaultContent = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EmojiChatMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR2)) {
            emojiChatMessage.userInfo = (User) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = EmojiChatMessage__ProtoDecoder.meta_emoji_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            emojiChatMessage.emojiId = (Long) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = EmojiChatMessage__ProtoDecoder.meta_emoji_content;
        if (dataNode.contains(interfaceC21252217zR4)) {
            emojiChatMessage.emojiContent = (Text) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = EmojiChatMessage__ProtoDecoder.meta_from_intercom;
        if (dataNode.contains(interfaceC21252217zR5)) {
            emojiChatMessage.fromIntercom = ((Boolean) dataNode.get(interfaceC21252217zR5)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = EmojiChatMessage__ProtoDecoder.meta_intercom_hide_user_card;
        if (dataNode.contains(interfaceC21252217zR6)) {
            emojiChatMessage.intercomHideUserCard = ((Boolean) dataNode.get(interfaceC21252217zR6)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = EmojiChatMessage__ProtoDecoder.meta_public_area_common;
        if (dataNode.contains(interfaceC21252217zR7)) {
            emojiChatMessage.publicAreaCommon = (PublicAreaCommon) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = EmojiChatMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR8)) {
            emojiChatMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR8);
        }
        return emojiChatMessage;
    }
}
