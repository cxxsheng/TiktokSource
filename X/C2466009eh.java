package X;

import com.bytedance.android.livesdk.message.model.RoomImgMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09eh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2466009eh {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomImgMessage__ProtoDecoder.META;
    }

    public static C2466109ei LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2466109ei c2466109ei = new C2466109ei();
        RoomImgMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomImgMessage__ProtoDecoder.meta_action;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2466109ei.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomImgMessage__ProtoDecoder.meta_bg_img_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2466109ei.b = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomImgMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2466109ei.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomImgMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2466109ei.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR4);
        }
        return c2466109ei;
    }
}
