package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.LayerLog;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Kt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1632806Kt {
    public final InterfaceC1622506Gu LIZ;
    public final C06LG LIZIZ;

    public C1632806Kt(C1621806Gn elementFactory, C06LG c06lg) {
        Intrinsics.checkNotNullParameter(elementFactory, "elementFactory");
        this.LIZ = elementFactory;
        this.LIZIZ = c06lg;
    }

    public final void LIZIZ(C1633106Kw layer, LayerContext layerContext) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZ(C1633106Kw layer, Descriptor<LayerContext> descriptor, LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        if (layer.Wg(descriptor.LJIILLIIL(layerContext)) != null) {
            return false;
        }
        if (!(descriptor instanceof C06FY) && !(descriptor instanceof C06IB) && !(descriptor instanceof AbstractC1621006Gf)) {
            return false;
        }
        Element<?> element = this.LIZ.LIZ(descriptor.LJIILLIIL(layerContext), (InterfaceC16002068f) descriptor);
        if (!(element instanceof C06LM)) {
            return false;
        }
        C06LG c06lg = this.LIZIZ;
        if (c06lg != null) {
            c06lg.LIZ(element);
        }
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
        C06LG c06lg2 = this.LIZIZ;
        if (c06lg2 != null) {
            c06lg2.LJFF(element);
        }
        layer.c.LIZIZ(element);
        return true;
    }
}
