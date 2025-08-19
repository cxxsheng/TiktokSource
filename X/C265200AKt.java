package X;

import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig_TempStateStrategy_TempStateStrategyInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AKt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265200AKt {
    public static InterfaceC21248117ym LIZIZ() {
        return ShortTermIndicatorConfig_TempStateStrategy_TempStateStrategyInfo__ProtoDecoder.META;
    }

    public static ShortTermIndicatorConfig.TempStateStrategy.TempStateStrategyInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ShortTermIndicatorConfig.TempStateStrategy.TempStateStrategyInfo tempStateStrategyInfo = new ShortTermIndicatorConfig.TempStateStrategy.TempStateStrategyInfo();
        ShortTermIndicatorConfig_TempStateStrategy_TempStateStrategyInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ShortTermIndicatorConfig_TempStateStrategy_TempStateStrategyInfo__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR)) {
            tempStateStrategyInfo.LIZIZ = ((Integer) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ShortTermIndicatorConfig_TempStateStrategy_TempStateStrategyInfo__ProtoDecoder.meta_strategy_method;
        if (dataNode.contains(interfaceC21252217zR2)) {
            tempStateStrategyInfo.strategy = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ShortTermIndicatorConfig_TempStateStrategy_TempStateStrategyInfo__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            tempStateStrategyInfo.LIZ = (ShortTermIndicatorConfig.TempStateType) dataNode.get(interfaceC21252217zR3);
        }
        return tempStateStrategyInfo;
    }
}
