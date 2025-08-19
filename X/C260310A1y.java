package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.AudioChatMessage;
import com.bytedance.android.livesdk.message.model.AudioChatMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A1y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260310A1y {
    public static InterfaceC21248117ym LIZIZ() {
        return AudioChatMessage__ProtoDecoder.META;
    }

    public static AudioChatMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AudioChatMessage audioChatMessage = new AudioChatMessage();
        ((ReflectiveFlexDataNode) audioChatMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        AudioChatMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AudioChatMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            audioChatMessage.userInfo = (User) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AudioChatMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            audioChatMessage.content = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AudioChatMessage__ProtoDecoder.meta_rtf_content;
        if (dataNode.contains(interfaceC21252217zR3)) {
            audioChatMessage.rtfContent = (Text) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = AudioChatMessage__ProtoDecoder.meta_audio_url;
        if (dataNode.contains(interfaceC21252217zR4)) {
            audioChatMessage.audioUrl = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = AudioChatMessage__ProtoDecoder.meta_audio_duration;
        if (dataNode.contains(interfaceC21252217zR5)) {
            audioChatMessage.audioDuration = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = AudioChatMessage__ProtoDecoder.meta_public_area_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            audioChatMessage.publicAreaCommon = (PublicAreaCommon) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = AudioChatMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR7)) {
            audioChatMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR7);
        }
        return audioChatMessage;
    }
}
