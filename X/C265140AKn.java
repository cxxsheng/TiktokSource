package X;

import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig_ForbiddenType__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AKn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265140AKn {
    public static InterfaceC21248117ym LIZIZ() {
        return ShortTermIndicatorConfig_ForbiddenType__ProtoDecoder.META;
    }

    public static C265150AKo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C265150AKo c265150AKo = new C265150AKo();
        ShortTermIndicatorConfig_ForbiddenType__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ShortTermIndicatorConfig_ForbiddenType__ProtoDecoder.meta_reason;
        if (dataNode.contains(interfaceC21252217zR)) {
            c265150AKo.LIZIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ShortTermIndicatorConfig_ForbiddenType__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c265150AKo.LIZ = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        return c265150AKo;
    }
}
