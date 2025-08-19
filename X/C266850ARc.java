package X;

import com.bytedance.android.livesdk.chatroom.interact.model.RecommendTipBar__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266850ARc {
    public static C266880ARf LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C266880ARf c266880ARf = new C266880ARf();
        RecommendTipBar__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RecommendTipBar__ProtoDecoder.meta_action;
        if (dataNode.contains(interfaceC21252217zR)) {
            c266880ARf.LIZLLL = (C0ASG) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RecommendTipBar__ProtoDecoder.meta_countdown;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c266880ARf.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RecommendTipBar__ProtoDecoder.meta_scheme_url;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c266880ARf.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RecommendTipBar__ProtoDecoder.meta_info_content_tpl;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c266880ARf.LIZ = (String) dataNode.get(interfaceC21252217zR4);
        }
        return c266880ARf;
    }
}
