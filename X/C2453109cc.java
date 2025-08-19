package X;

import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem_Position__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09cc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2453109cc {
    public static InterfaceC21248117ym LIZIZ() {
        return HighlightItem_Position__ProtoDecoder.META;
    }

    public static C2453209cd LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2453209cd c2453209cd = new C2453209cd();
        HighlightItem_Position__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = HighlightItem_Position__ProtoDecoder.meta_position_x;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2453209cd.LIZ = ((Double) dataNode.get(interfaceC21252217zR)).doubleValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = HighlightItem_Position__ProtoDecoder.meta_position_y;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2453209cd.LIZIZ = ((Double) dataNode.get(interfaceC21252217zR2)).doubleValue();
        }
        return c2453209cd;
    }
}
