package X;

import com.bytedance.android.live.base.model.TextViewModel__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALA, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ALA {
    public static InterfaceC21248117ym LIZIZ() {
        return TextViewModel__ProtoDecoder.META;
    }

    public static C0ALB LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ALB c0alb = new C0ALB();
        TextViewModel__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TextViewModel__ProtoDecoder.meta_text_color;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0alb.LIZIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TextViewModel__ProtoDecoder.meta_text;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0alb.LIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TextViewModel__ProtoDecoder.meta_text_size;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0alb.LIZJ = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TextViewModel__ProtoDecoder.meta_bg_color;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0alb.LIZLLL = (String) dataNode.get(interfaceC21252217zR4);
        }
        return c0alb;
    }
}
