package X;

import com.bytedance.android.livesdk.message.model.FansclubGuideMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09hF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2481809hF {
    public static InterfaceC21248117ym LIZIZ() {
        return FansclubGuideMessage__ProtoDecoder.META;
    }

    public static C2481709hE LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2481709hE c2481709hE = new C2481709hE();
        FansclubGuideMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FansclubGuideMessage__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2481709hE.a = (Text) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FansclubGuideMessage__ProtoDecoder.meta_sub_title;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2481709hE.b = (Text) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = FansclubGuideMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2481709hE.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return c2481709hE;
    }
}
