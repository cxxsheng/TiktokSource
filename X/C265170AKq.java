package X;

import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig_TempStateType__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AKq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265170AKq {
    public static InterfaceC21248117ym LIZIZ() {
        return ShortTermIndicatorConfig_TempStateType__ProtoDecoder.META;
    }

    public static ShortTermIndicatorConfig.TempStateType LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ShortTermIndicatorConfig.TempStateType tempStateType = new ShortTermIndicatorConfig.TempStateType();
        ShortTermIndicatorConfig_TempStateType__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ShortTermIndicatorConfig_TempStateType__ProtoDecoder.meta_strategy_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            tempStateType.strategyType = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ShortTermIndicatorConfig_TempStateType__ProtoDecoder.meta_priority;
        if (dataNode.contains(interfaceC21252217zR2)) {
            tempStateType.LIZ = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        return tempStateType;
    }
}
