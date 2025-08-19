package X;

import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.ReplyRoomChannelMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579760r6R {
    public static C1579150r5S LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1579150r5S c1579150r5S = new C1579150r5S();
        ReplyRoomChannelMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ReplyRoomChannelMessage__ProtoDecoder.meta_channel_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1579150r5S.b = (C1579700r6L) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ReplyRoomChannelMessage__ProtoDecoder.meta_toast;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1579150r5S.d = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ReplyRoomChannelMessage__ProtoDecoder.meta_permit;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1579150r5S.c = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ReplyRoomChannelMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1579150r5S.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR4);
        }
        return c1579150r5S;
    }
}
