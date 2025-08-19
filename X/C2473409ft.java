package X;

import com.bytedance.android.livesdk.message.model.RoomHashTagMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2473409ft {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomHashTagMessage__ProtoDecoder.META;
    }

    public static C2575609wN LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2575609wN c2575609wN = new C2575609wN();
        RoomHashTagMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomHashTagMessage__ProtoDecoder.meta_challenge_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2575609wN.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomHashTagMessage__ProtoDecoder.meta_toast_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2575609wN.b = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomHashTagMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2575609wN.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return c2575609wN;
    }
}
