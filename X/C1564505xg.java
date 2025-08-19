package X;

import androidx.lifecycle.Lifecycle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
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
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05xg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1564505xg implements InterfaceC1561705xE {
    public final InterfaceC1564405xf LIZIZ;
    public final LayerContext LIZJ;

    @Override // X.InterfaceC1561705xE
    public final boolean sj() {
        return true;
    }

    @Override // X.InterfaceC1561705xE
    public final Lifecycle getLifecycle() {
        return this.LIZIZ.getLifecycle();
    }

    @Override // X.InterfaceC1561705xE
    public final void release() {
        this.LIZIZ.release();
    }

    @Override // X.InterfaceC1561705xE
    public final void qj() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRoomEnterSuccessCondition currentTimeMillis = ");
        sb.append(System.currentTimeMillis());
        ALogger.i("ComponentX_Batch_Condition", StringBuilderCache.release(sb));
        this.LIZIZ.CA0(BatchTogetherConditionManager.BatchLoadConditionType.END_ROOM_ENTER);
    }

    @Override // X.InterfaceC1561705xE
    public final InterfaceC1564405xf tj(LayerType layerType) {
        Intrinsics.checkNotNullParameter(layerType, "layerType");
        return this.LIZIZ;
    }

    public final Element<?> LIZIZ(ElementType elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        return this.LIZIZ.Wg(elementType);
    }

    public final void LIZJ(LayerDescriptor<? extends LayerContext> descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.LIZIZ.Fi(descriptor);
    }

    public final void LJ(ElementType elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        this.LIZIZ.Ha1(elementType);
    }

    public C1564505xg(C1632406Kp combineLayerManager) {
        LayerContext componentContext;
        Intrinsics.checkNotNullParameter(combineLayerManager, "combineLayerManager");
        this.LIZIZ = combineLayerManager;
        C069L c069l = combineLayerManager.a;
        if (c069l != null) {
            componentContext = c069l.getComponentContext();
        } else {
            componentContext = null;
        }
        this.LIZJ = componentContext;
    }

    @Override // X.InterfaceC1561705xE
    public final void nj(LayerType layerType, ElementType elementType) {
        Intrinsics.checkNotNullParameter(layerType, "layerType");
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        this.LIZIZ.Ha1(elementType);
    }

    @Override // X.InterfaceC1561705xE
    public final void sf(List<? extends ElementType> refreshFreeComponents, Map<LayerType, List<ElementType>> map) {
        Intrinsics.checkNotNullParameter(refreshFreeComponents, "refreshFreeComponents");
        this.LIZIZ.sf(refreshFreeComponents, map);
    }

    @Override // X.InterfaceC1561705xE
    public final <T extends LayerDelegate<? extends InterfaceC1633206Kx, ? extends LayerContext>> T kj(LayerType layerType, LayerIndex layerIndex) {
        Intrinsics.checkNotNullParameter(layerType, "layerType");
        Intrinsics.checkNotNullParameter(layerIndex, "layerIndex");
        return (T) this.LIZIZ.kj(layerType, layerIndex);
    }

    @Override // X.InterfaceC1561705xE
    public final Element<?> oj(LayerType layerType, ElementType elementType) {
        Intrinsics.checkNotNullParameter(layerType, "layerType");
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        return this.LIZIZ.Wg(elementType);
    }

    @Override // X.InterfaceC1561705xE
    public final void rj(LayerType layerType, LayerDescriptorList descriptorList) {
        Intrinsics.checkNotNullParameter(layerType, "layerType");
        Intrinsics.checkNotNullParameter(descriptorList, "descriptorList");
        LIZ(layerType, descriptorList);
        this.LIZIZ.Mm0(descriptorList);
    }

    public final void LIZ(LayerType layerType, LayerDescriptorList layerDescriptorList) {
        Iterator<LayerDescriptor<? extends LayerContext>> it = layerDescriptorList.iterator();
        while (it.hasNext()) {
            LayerDescriptor<? extends LayerContext> next = it.next();
            if (!Intrinsics.areEqual(next.LJIJJLI(), layerType)) {
                LayerType layerTypeLJIJJLI = next.LJIJJLI();
                Intrinsics.checkNotNullParameter(layerType, "<set-?>");
                next.LIZIZ = layerType;
                LIZLLL(layerTypeLJIJJLI, layerType, next);
            }
        }
    }

    @Override // X.InterfaceC1561705xE
    public final void lj(LayerType layerType, LayerDescriptor<? extends LayerContext> descriptor) {
        Intrinsics.checkNotNullParameter(layerType, "layerType");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (!Intrinsics.areEqual(descriptor.LJIJJLI(), layerType)) {
            LayerType layerTypeLJIJJLI = descriptor.LJIJJLI();
            descriptor.LIZIZ = layerType;
            LIZLLL(layerTypeLJIJJLI, layerType, descriptor);
        }
        this.LIZIZ.Fi(descriptor);
    }

    @Override // X.InterfaceC1561705xE
    public final void pj(LayerType layerType, LayerDescriptorList descriptorList, boolean z) {
        Intrinsics.checkNotNullParameter(layerType, "layerType");
        Intrinsics.checkNotNullParameter(descriptorList, "descriptorList");
        LIZ(layerType, descriptorList);
        this.LIZIZ.D4(descriptorList, true, z, false);
    }

    public final void LIZLLL(LayerType layerType, LayerType layerType2, LayerDescriptor<? extends LayerContext> layerDescriptor) {
        ElementType elementTypeLJIILLIIL;
        C1564605xh logger;
        LayerContext layerContext = this.LIZJ;
        if (layerContext != null && (layerDescriptor instanceof LayerDescriptor) && layerDescriptor != null && (elementTypeLJIILLIIL = layerDescriptor.LJIILLIIL(layerContext)) != null) {
            C069L c069lConfig = this.LIZIZ.config();
            if (c069lConfig != null && (logger = c069lConfig.getLogger()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LiveLayerType error, element is ");
                sb.append(elementTypeLJIILLIIL);
                sb.append(", origin is ");
                sb.append(layerType);
                sb.append(", update is ");
                sb.append(layerType2);
                logger.LIZ(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LiveLayerType error, element is ");
            sb2.append(elementTypeLJIILLIIL);
            SafetyGuard.ensureNotReachHere(StringBuilderCache.release(sb2));
        }
    }

    @Override // X.InterfaceC1561705xE
    public final void D4(LayerDescriptorList descriptorList, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(descriptorList, "descriptorList");
        this.LIZIZ.D4(descriptorList, z, z2, z3);
    }

    @Override // X.InterfaceC1561705xE
    public final void mj(C1528405rr conditionConfig, ComponentSchedulingManager.ScenInfo scene, LinkedHashMap<LayerType, LayerDescriptorList> backgroundMap, LayerContext layerContext, ComponentLoadStrategyInfo info, C06MG endAllComponentLoad) {
        Intrinsics.checkNotNullParameter(conditionConfig, "conditionConfig");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(backgroundMap, "backgroundMap");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(endAllComponentLoad, "endAllComponentLoad");
        this.LIZIZ.MM0(conditionConfig, scene, backgroundMap, layerContext, info, endAllComponentLoad);
    }
}
