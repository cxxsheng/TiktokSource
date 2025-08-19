package X;

import com.bytedance.android.livesdk.message.model.DouplusIndicatorMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09eG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2463309eG {
    public static InterfaceC21248117ym LIZIZ() {
        return DouplusIndicatorMessage__ProtoDecoder.META;
    }

    public static C2463409eH LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2463409eH c2463409eH = new C2463409eH();
        DouplusIndicatorMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = DouplusIndicatorMessage__ProtoDecoder.meta_number;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2463409eH.a = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = DouplusIndicatorMessage__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2463409eH.b = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = DouplusIndicatorMessage__ProtoDecoder.meta_toast;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2463409eH.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = DouplusIndicatorMessage__ProtoDecoder.meta_buyer_nickname;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2463409eH.d = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = DouplusIndicatorMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2463409eH.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR5);
        }
        return c2463409eH;
    }
}
