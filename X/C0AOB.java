package X;

import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomEmojiPermission;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomEmojiPermission__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AOB, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AOB {
    public static InterfaceC21248117ym LIZIZ() {
        return TalkRoomEmojiPermission__ProtoDecoder.META;
    }

    public static TalkRoomEmojiPermission LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TalkRoomEmojiPermission talkRoomEmojiPermission = new TalkRoomEmojiPermission();
        TalkRoomEmojiPermission__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TalkRoomEmojiPermission__ProtoDecoder.meta_has_permission;
        if (dataNode.contains(interfaceC21252217zR)) {
            talkRoomEmojiPermission.hasPermission = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TalkRoomEmojiPermission__ProtoDecoder.meta_toast_without_permission;
        if (dataNode.contains(interfaceC21252217zR2)) {
            talkRoomEmojiPermission.toastWithoutPermission = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TalkRoomEmojiPermission__ProtoDecoder.meta_bottom_text;
        if (dataNode.contains(interfaceC21252217zR3)) {
            talkRoomEmojiPermission.bottomText = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TalkRoomEmojiPermission__ProtoDecoder.meta_schema;
        if (dataNode.contains(interfaceC21252217zR4)) {
            talkRoomEmojiPermission.schemaJumpUrl = (String) dataNode.get(interfaceC21252217zR4);
        }
        return talkRoomEmojiPermission;
    }
}
