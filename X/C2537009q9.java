package X;

import com.bytedance.android.livesdk.message.model.RoomUploadCoverMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09q9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2537009q9 {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomUploadCoverMessage__ProtoDecoder.META;
    }

    public static C2537109qA LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2537109qA c2537109qA = new C2537109qA();
        RoomUploadCoverMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomUploadCoverMessage__ProtoDecoder.meta_msg_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2537109qA.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomUploadCoverMessage__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2537109qA.b = (Text) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomUploadCoverMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2537109qA.c = (Text) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomUploadCoverMessage__ProtoDecoder.meta_tips_title;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2537109qA.d = (Text) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomUploadCoverMessage__ProtoDecoder.meta_tips_url;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2537109qA.e = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RoomUploadCoverMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2537109qA.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR6);
        }
        return c2537109qA;
    }
}
