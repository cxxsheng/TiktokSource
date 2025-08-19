package X;

import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDigitAvatarEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDigitAvatarEmoji__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AJz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265000AJz {
    public static InterfaceC21248117ym LIZIZ() {
        return TalkRoomDigitAvatarEmoji__ProtoDecoder.META;
    }

    public static TalkRoomDigitAvatarEmoji LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TalkRoomDigitAvatarEmoji talkRoomDigitAvatarEmoji = new TalkRoomDigitAvatarEmoji();
        TalkRoomDigitAvatarEmoji__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TalkRoomDigitAvatarEmoji__ProtoDecoder.meta_action_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            talkRoomDigitAvatarEmoji.actionID = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        return talkRoomDigitAvatarEmoji;
    }
}
