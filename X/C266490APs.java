package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.model.ChatResult;
import com.bytedance.android.livesdk.chatroom.model.ChatResult__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0APs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266490APs {
    public static InterfaceC21248117ym LIZIZ() {
        return ChatResult__ProtoDecoder.META;
    }

    public static ChatResult LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ChatResult chatResult = new ChatResult();
        ((ReflectiveFlexDataNode) chatResult.getDataNode()).setupFieldValueMapFrom(dataNode);
        ChatResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ChatResult__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            chatResult.id = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ChatResult__ProtoDecoder.meta_msg_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            chatResult.msgId = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ChatResult__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR3)) {
            chatResult.content = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ChatResult__ProtoDecoder.meta_display_text;
        if (dataNode.contains(interfaceC21252217zR4)) {
            chatResult.displayText = (Text) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ChatResult__ProtoDecoder.meta_background_image;
        if (dataNode.contains(interfaceC21252217zR5)) {
            chatResult.background = (ImageModel) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ChatResult__ProtoDecoder.meta_fullscreen_text_color;
        if (dataNode.contains(interfaceC21252217zR6)) {
            chatResult.fullScreenTextColor = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = ChatResult__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR7)) {
            chatResult.user = (User) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = ChatResult__ProtoDecoder.meta_landscape_area_common;
        if (dataNode.contains(interfaceC21252217zR8)) {
            chatResult.landscapeAreaCommon = (ChatResult.LandscapeAreaCommon) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = ChatResult__ProtoDecoder.meta_show_identity;
        if (dataNode.contains(interfaceC21252217zR9)) {
            chatResult.showIdentity = ((Integer) dataNode.get(interfaceC21252217zR9)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = ChatResult__ProtoDecoder.meta_identity_label;
        if (dataNode.contains(interfaceC21252217zR10)) {
            chatResult.identityLabel = (ImageModel) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = ChatResult__ProtoDecoder.meta_rtf_content_v2;
        if (dataNode.contains(interfaceC21252217zR11)) {
            chatResult.rtfContentV2 = (Text) dataNode.get(interfaceC21252217zR11);
        }
        return chatResult;
    }
}
