package X;

import com.bytedance.android.live.liveinteract.voicechat.model.SendTalkRoomEmojiResponse__ProtoDecoder;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A2L, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A2L {
    public static C0A2M LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0A2M c0a2m = new C0A2M();
        SendTalkRoomEmojiResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = SendTalkRoomEmojiResponse__ProtoDecoder.meta_emoji_msg;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0a2m.LIZ = (ILinkMicDynamicEmojiMessage) dataNode.get(interfaceC21252217zR);
        }
        return c0a2m;
    }
}
