package X;

import androidx.lifecycle.Lifecycle;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.componentx.schedule.ComponentLoadStrategyInfo;
import com.bytedance.android.live.core.tetris.componentx.schedule.ComponentSchedulingManager;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.05xE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1561705xE {
    public static final C1531705sO LIZ = C1531705sO.LIZ;

    void D4(LayerDescriptorList layerDescriptorList, boolean z, boolean z2, boolean z3);

    Lifecycle getLifecycle();

    <T extends LayerDelegate<? extends InterfaceC1633206Kx, ? extends LayerContext>> T kj(LayerType layerType, LayerIndex layerIndex);

    void lj(LayerType layerType, LayerDescriptor<? extends LayerContext> layerDescriptor);

    void mj(C1528405rr c1528405rr, ComponentSchedulingManager.ScenInfo scenInfo, LinkedHashMap<LayerType, LayerDescriptorList> linkedHashMap, LayerContext layerContext, ComponentLoadStrategyInfo componentLoadStrategyInfo, C06MG c06mg);

    void nj(LayerType layerType, ElementType elementType);

    Element<?> oj(LayerType layerType, ElementType elementType);

    void pj(LayerType layerType, LayerDescriptorList layerDescriptorList, boolean z);

    void qj();

    void release();

    void rj(LayerType layerType, LayerDescriptorList layerDescriptorList);

    void sf(List<? extends ElementType> list, Map<LayerType, List<ElementType>> map);

    boolean sj();

    InterfaceC1564405xf tj(LayerType layerType);
}
