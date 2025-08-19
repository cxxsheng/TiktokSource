package com.bytedance.android.live.core.tetris.layer.core.engine;

import X.C06FY;
import X.C06IB;
import X.C1621906Go;
import X.C1633106Kw;
import X.C1635006Lp;
import X.InterfaceC16002068f;
import X.InterfaceC1633206Kx;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.LayerLog;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.element.ElementBuilderMap;
import com.bytedance.android.live.core.tetris.layer.view.LayerConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ServiceLayerEngine {
    public final ElementBuilderMap LIZ;
    public final LayerContext LIZIZ;
    public final LayerConfig LIZJ;
    public final Lazy LIZLLL;

    public final void LIZJ(C1633106Kw layer, LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        LayerLog.LIZ.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (Descriptor<LayerContext> descriptor : layer.getDescriptorSet()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            boolean zLIZ = LIZ(layer, descriptor, layerContext);
            LayerLog layerLog = LayerLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("\t[ServiceLayerEngine] load ");
            sb.append(descriptor.LJIILLIIL(layerContext));
            sb.append(" state:[");
            sb.append(zLIZ);
            sb.append("] takes ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis2);
            sb.append("ms");
            StringBuilderCache.release(sb);
            layerLog.getClass();
        }
        LayerLog layerLog2 = LayerLog.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[ServiceLayerEngine] load layer takes ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb2.append("ms");
        StringBuilderCache.release(sb2);
        layerLog2.getClass();
    }

    public final /* bridge */ /* synthetic */ void LIZIZ(InterfaceC1633206Kx interfaceC1633206Kx, LayerContext layerContext, boolean z) {
        LIZJ((C1633106Kw) interfaceC1633206Kx, layerContext);
    }

    public ServiceLayerEngine(ElementBuilderMap elementBuilderMap, LayerContext layerContext, LayerConfig layerConfig) {
        Intrinsics.checkNotNullParameter(elementBuilderMap, "elementBuilderMap");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(layerConfig, "layerConfig");
        this.LIZ = elementBuilderMap;
        this.LIZIZ = layerContext;
        this.LIZJ = layerConfig;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 35));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZ(C1633106Kw layer, Descriptor<LayerContext> descriptor, LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        if (layer.Wg(descriptor.LJIILLIIL(layerContext)) == null) {
            if (!(descriptor instanceof C06FY) && !(descriptor instanceof C06IB)) {
                return false;
            }
            Element<?> element = ((C1621906Go) this.LIZLLL.getValue()).LIZ(descriptor.LJIILLIIL(layerContext), (InterfaceC16002068f) descriptor);
            Intrinsics.checkNotNull(element, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.element.service.ServiceElement<*>");
            if (descriptor instanceof LayerDescriptor) {
                Map<String, String> extraInfo = element.getExtraInfo();
                if (extraInfo == null) {
                    extraInfo = new LinkedHashMap<>();
                }
                extraInfo.put("widget_level", C1635006Lp.LIZ(((LayerDescriptor) descriptor).audiencePortraitPriority(layerContext)));
                element.setExtraInfo(extraInfo);
            }
            Intrinsics.checkNotNullParameter(element, "element");
            layer.c.appendElement$tetris_release(element);
            layer.c.LIZIZ(element);
            return true;
        }
        return false;
    }
}
