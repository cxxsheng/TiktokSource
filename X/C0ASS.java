package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.interact.model.TopTip__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASS, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ASS {
    public static C0AST LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AST c0ast = new C0AST();
        TopTip__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TopTip__ProtoDecoder.meta_top_tip_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0ast.LIZJ = ((Integer) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TopTip__ProtoDecoder.meta_scheme_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0ast.LIZLLL = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TopTip__ProtoDecoder.meta_img;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0ast.LIZIZ = (ImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TopTip__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0ast.LIZ = (String) dataNode.get(interfaceC21252217zR4);
        }
        return c0ast;
    }
}
