package com.bytedance.android.live.core.tetris.layer.core.descriptor;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class Descriptor<T extends LayerContext> {
    public abstract boolean LJIILL(T t2);

    public abstract ElementType LJIILLIIL(T t2);

    public abstract LayerIndex LJIIZILJ(T t2);

    public final boolean innerCanLoad(T layerContext) {
        ITemplateContext templateContext;
        ITemplateContext templateContext2;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        if (layerContext.getTemplateContext() != null && (templateContext = layerContext.getTemplateContext()) != null && templateContext.canUseTemplate()) {
            if (((LJIILLIIL(layerContext) instanceof ContainerType) || ((templateContext2 = layerContext.getTemplateContext()) != null && !templateContext2.needHideOldElement(LJIILLIIL(layerContext)))) && LJIILL(layerContext)) {
                return true;
            }
            return false;
        }
        return LJIILL(layerContext);
    }
}
