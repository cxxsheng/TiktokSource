package X;

import com.bytedance.android.livesdk.message.model.GradeBuffAnchorShareMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09hs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2485709hs {
    public static InterfaceC21248117ym LIZIZ() {
        return GradeBuffAnchorShareMessage__ProtoDecoder.META;
    }

    public static C2485609hr LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2485609hr c2485609hr = new C2485609hr();
        GradeBuffAnchorShareMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GradeBuffAnchorShareMessage__ProtoDecoder.meta_scheme_url;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2485609hr.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GradeBuffAnchorShareMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2485609hr.b = (Text) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GradeBuffAnchorShareMessage__ProtoDecoder.meta_score;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2485609hr.c = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GradeBuffAnchorShareMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2485609hr.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR4);
        }
        return c2485609hr;
    }
}
