package com.bytedance.android.live.core.tetris.layer.core.descriptor;

import X.C1627306Iq;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class LayerDescriptor<T extends LayerContext> extends Descriptor<T> implements DescriptorPriority<T> {
    public int LIZ;
    public LayerType LIZIZ = LayerType.LIZJ;

    public abstract ElementConstraint LJIJI(T t2);

    public C1627306Iq LJIJJ(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return null;
    }

    public double anchorPriority(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 3.9d;
    }

    public double audienceLandscapePriority(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 3.9d;
    }

    public double audiencePortraitPriority(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 3.9d;
    }

    public LayerType LJIJJLI() {
        return this.LIZIZ;
    }

    public final void LJIL(LayerType layerType) {
        Intrinsics.checkNotNullParameter(layerType, "<set-?>");
        this.LIZIZ = layerType;
    }

    public final ElementConstraint LJIJ(Function1<? super ElementConstraint, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ElementConstraint elementConstraint = new ElementConstraint(0.0f, 3);
        init.invoke(elementConstraint);
        return elementConstraint;
    }
}
