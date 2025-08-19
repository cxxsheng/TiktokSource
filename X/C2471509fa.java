package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.CommonGuideMessage_ComplexContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09fa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2471509fa {
    public static InterfaceC21248117ym LIZIZ() {
        return CommonGuideMessage_ComplexContent__ProtoDecoder.META;
    }

    public static C2471609fb LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2471609fb c2471609fb = new C2471609fb();
        CommonGuideMessage_ComplexContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CommonGuideMessage_ComplexContent__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2471609fb.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CommonGuideMessage_ComplexContent__ProtoDecoder.meta_text;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2471609fb.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CommonGuideMessage_ComplexContent__ProtoDecoder.meta_font_color;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2471609fb.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = CommonGuideMessage_ComplexContent__ProtoDecoder.meta_font_size;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2471609fb.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = CommonGuideMessage_ComplexContent__ProtoDecoder.meta_weight;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2471609fb.LJ = ((Long) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = CommonGuideMessage_ComplexContent__ProtoDecoder.meta_img;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2471609fb.LJFF = (ImageModel) dataNode.get(interfaceC21252217zR6);
        }
        return c2471609fb;
    }
}
