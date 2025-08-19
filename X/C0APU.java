package X;

import com.bytedance.android.live.liveinteract.videotalk.emoji.model.InteractEmojiAnim;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomInteractEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomInteractEmoji__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0APU, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0APU {
    public static InterfaceC21248117ym LIZIZ() {
        return TalkRoomInteractEmoji__ProtoDecoder.META;
    }

    public static TalkRoomInteractEmoji LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TalkRoomInteractEmoji talkRoomInteractEmoji = new TalkRoomInteractEmoji();
        ((ReflectiveFlexDataNode) talkRoomInteractEmoji.getDataNode()).setupFieldValueMapFrom(dataNode);
        TalkRoomInteractEmoji__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TalkRoomInteractEmoji__ProtoDecoder.meta_pass_image;
        if (dataNode.contains(interfaceC21252217zR)) {
            talkRoomInteractEmoji.pathEmoji = (InteractEmojiAnim) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TalkRoomInteractEmoji__ProtoDecoder.meta_from_image;
        if (dataNode.contains(interfaceC21252217zR2)) {
            talkRoomInteractEmoji.senderEmoji = (InteractEmojiAnim) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TalkRoomInteractEmoji__ProtoDecoder.meta_to_image;
        if (dataNode.contains(interfaceC21252217zR3)) {
            talkRoomInteractEmoji.receiverEmoji = (InteractEmojiAnim) dataNode.get(interfaceC21252217zR3);
        }
        return talkRoomInteractEmoji;
    }
}
