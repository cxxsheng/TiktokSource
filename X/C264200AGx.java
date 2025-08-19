package X;

import com.bytedance.android.livesdkapi.depend.message.WebcastCommentaryChangeMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.CommentaryRoomInfo;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264200AGx {
    public static InterfaceC21248117ym LIZIZ() {
        return WebcastCommentaryChangeMessage__ProtoDecoder.META;
    }

    public static C264210AGy LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C264210AGy c264210AGy = new C264210AGy();
        WebcastCommentaryChangeMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = WebcastCommentaryChangeMessage__ProtoDecoder.meta_operation;
        if (dataNode.contains(interfaceC21252217zR)) {
            c264210AGy.b = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = WebcastCommentaryChangeMessage__ProtoDecoder.meta_commentary_room_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c264210AGy.a = (CommentaryRoomInfo) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = WebcastCommentaryChangeMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c264210AGy.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return c264210AGy;
    }
}
