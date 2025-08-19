package X;

import com.bytedance.android.live.commonui.LIVE_VS_OPTIMIZE_CONFIG;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.DescriptorContainer;
import com.bytedance.android.livesdk.widgetdescriptor.priority.VSOtherSplitStrategy;
import com.bytedance.android.livesdkapi.model.VSOptimizeConfig;
import com.bytedance.android.livesdkapi.strategy.StrategyConvertHelper;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.068E, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C068E implements InterfaceC1570705yg {
    public final Map<String, Double> LIZ;
    public final C068F LIZIZ;

    @Override // X.InterfaceC1570705yg
    public final TreeMap<Double, DescriptorContainer> LIZ() {
        return this.LIZIZ.LIZ();
    }

    @Override // X.InterfaceC1570705yg
    public final TreeMap<Double, DescriptorContainer> LIZIZ() {
        return this.LIZIZ.LIZIZ();
    }

    @Override // X.InterfaceC1570705yg
    public final TreeMap<Double, DescriptorContainer> LIZJ() {
        return this.LIZIZ.LIZJ();
    }

    @Override // X.InterfaceC1570705yg
    public final TreeMap<Double, DescriptorContainer> LIZLLL() {
        return this.LIZIZ.LIZLLL();
    }

    @Override // X.InterfaceC1570705yg
    public final void release() {
        this.LIZIZ.release();
    }

    public C068E(Map<String, Double> map, C1532505sW c1532505sW, DataCenter dataCenter, LayerContext layerContext) {
        C068F c068d;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        this.LIZ = map;
        VSOptimizeConfig vSOptimizeConfig = (VSOptimizeConfig) StrategyConvertHelper.getObjectStrategyValue("live_vs_optimize_config_smart", LIVE_VS_OPTIMIZE_CONFIG.INSTANCE.getValue(), true, true);
        if (dataCenter != null && DataCenterMiddlewareExKt.isMiddlewareMergeVSRoom(dataCenter) && vSOptimizeConfig.getEnterRoom()) {
            c068d = new VSOtherSplitStrategy(map, c1532505sW, dataCenter, layerContext);
        } else {
            c068d = new C068D(map, c1532505sW, dataCenter, layerContext);
        }
        this.LIZIZ = c068d;
    }
}
