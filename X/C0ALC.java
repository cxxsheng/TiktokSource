package X;

import com.bytedance.android.live.base.model.ShortTouchBubble__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALC, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ALC {
    public static InterfaceC21248117ym LIZIZ() {
        return ShortTouchBubble__ProtoDecoder.META;
    }

    public static C0ALD LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ALD c0ald = new C0ALD();
        ShortTouchBubble__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ShortTouchBubble__ProtoDecoder.meta_bubble_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0ald.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ShortTouchBubble__ProtoDecoder.meta_strategy;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0ald.LIZJ = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ShortTouchBubble__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0ald.LIZLLL = ((Integer) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ShortTouchBubble__ProtoDecoder.meta_ui_model;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0ald.LIZIZ = (C0ALB) dataNode.get(interfaceC21252217zR4);
        }
        return c0ald;
    }
}
