package X;

import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig_Element__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AKw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265230AKw {
    public static InterfaceC21248117ym LIZIZ() {
        return ShortTermIndicatorConfig_Element__ProtoDecoder.META;
    }

    public static C265240AKx LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C265240AKx c265240AKx = new C265240AKx();
        ShortTermIndicatorConfig_Element__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ShortTermIndicatorConfig_Element__ProtoDecoder.meta_priority;
        if (dataNode.contains(interfaceC21252217zR)) {
            c265240AKx.LIZIZ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ShortTermIndicatorConfig_Element__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c265240AKx.LIZ = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        return c265240AKx;
    }
}
