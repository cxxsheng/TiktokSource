package X;

import com.bytedance.android.livesdk.message.model.GameInviteReplyMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09eL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2463809eL {
    public static InterfaceC21248117ym LIZIZ() {
        return GameInviteReplyMessage__ProtoDecoder.META;
    }

    public static C2463909eM LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2463909eM c2463909eM = new C2463909eM();
        GameInviteReplyMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GameInviteReplyMessage__ProtoDecoder.meta_reply;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2463909eM.a = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GameInviteReplyMessage__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2463909eM.b = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GameInviteReplyMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2463909eM.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return c2463909eM;
    }
}
