package X;

import com.bytedance.android.livesdk.message.model.SandwichBorderMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09WQ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09WQ {
    public static InterfaceC21248117ym LIZIZ() {
        return SandwichBorderMessage__ProtoDecoder.META;
    }

    public static C09WR LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C09WR c09wr = new C09WR();
        SandwichBorderMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = SandwichBorderMessage__ProtoDecoder.meta_sandwich_border_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c09wr.a = (C2452809cZ) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = SandwichBorderMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c09wr.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c09wr;
    }
}
