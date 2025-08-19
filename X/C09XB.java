package X;

import com.bytedance.android.livesdk.message.model.CNYReward__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09XB, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09XB {
    public static InterfaceC21248117ym LIZIZ() {
        return CNYReward__ProtoDecoder.META;
    }

    public static C1870707Eg LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1870707Eg c1870707Eg = new C1870707Eg();
        CNYReward__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CNYReward__ProtoDecoder.meta_award_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1870707Eg.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CNYReward__ProtoDecoder.meta_banner_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1870707Eg.b = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CNYReward__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1870707Eg.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return c1870707Eg;
    }
}
