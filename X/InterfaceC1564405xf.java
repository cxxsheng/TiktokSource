package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.componentx.schedule.BatchTogetherConditionManager;
import com.bytedance.android.live.core.tetris.componentx.schedule.ComponentLoadStrategyInfo;
import com.bytedance.android.live.core.tetris.componentx.schedule.ComponentSchedulingManager;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import java.util.List;
import java.util.Map;

/* renamed from: X.05xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1564405xf extends LifecycleOwner {
    void CA0(BatchTogetherConditionManager.BatchLoadConditionType batchLoadConditionType);

    void D4(LayerDescriptorList layerDescriptorList, boolean z, boolean z2, boolean z3);

    void Fi(LayerDescriptor<? extends LayerContext> layerDescriptor);

    void Ha1(ElementType elementType);

    void MM0(C1528405rr c1528405rr, ComponentSchedulingManager.ScenInfo scenInfo, Map<LayerType, LayerDescriptorList> map, LayerContext layerContext, ComponentLoadStrategyInfo componentLoadStrategyInfo, C06MG c06mg);

    void Mm0(LayerDescriptorList layerDescriptorList);

    Element<?> Wg(ElementType elementType);

    C069L config();

    <T extends LayerDelegate<? extends InterfaceC1633206Kx, ? extends LayerContext>> T kj(LayerType layerType, LayerIndex layerIndex);

    void release();

    void sf(List<? extends ElementType> list, Map<LayerType, List<ElementType>> map);
}
