package X;

import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig_TempStateCondition__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AKr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265180AKr {
    public static InterfaceC21248117ym LIZIZ() {
        return ShortTermIndicatorConfig_TempStateCondition__ProtoDecoder.META;
    }

    public static C265190AKs LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C265190AKs c265190AKs = new C265190AKs();
        ShortTermIndicatorConfig_TempStateCondition__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ShortTermIndicatorConfig_TempStateCondition__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c265190AKs.LIZ = (ShortTermIndicatorConfig.TempStateType) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ShortTermIndicatorConfig_TempStateCondition__ProtoDecoder.meta_minimum_gap;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c265190AKs.LIZIZ = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        return c265190AKs;
    }
}
