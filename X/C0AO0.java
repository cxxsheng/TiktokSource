package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.CommentaryRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.CommentaryRoomInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AO0, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AO0 {
    public static InterfaceC21248117ym LIZIZ() {
        return CommentaryRoomInfo__ProtoDecoder.META;
    }

    public static CommentaryRoomInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        CommentaryRoomInfo commentaryRoomInfo = new CommentaryRoomInfo();
        CommentaryRoomInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CommentaryRoomInfo__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            commentaryRoomInfo.userId = ((Long) dataNode.get(interfaceC21252217zR)).toString();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CommentaryRoomInfo__ProtoDecoder.meta_avatar;
        if (dataNode.contains(interfaceC21252217zR2)) {
            commentaryRoomInfo.avatar = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CommentaryRoomInfo__ProtoDecoder.meta_room_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            commentaryRoomInfo.roomId = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = CommentaryRoomInfo__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR4)) {
            commentaryRoomInfo.title = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = CommentaryRoomInfo__ProtoDecoder.meta_nickname;
        if (dataNode.contains(interfaceC21252217zR5)) {
            commentaryRoomInfo.nickName = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = CommentaryRoomInfo__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR6)) {
            commentaryRoomInfo.openID = (String) dataNode.get(interfaceC21252217zR6);
        }
        return commentaryRoomInfo;
    }
}
