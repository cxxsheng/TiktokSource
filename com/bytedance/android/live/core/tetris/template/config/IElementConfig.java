package com.bytedance.android.live.core.tetris.template.config;

import X.InterfaceC16002068f;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class IElementConfig<T extends LayerContext> {
    public ContainerType LIZ;
    public Map<String, String> LIZIZ;

    public boolean canLoad(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return true;
    }

    public abstract ElementConstraint constraintToContainer(T t2);

    public abstract ElementType elementType(T t2);

    public abstract InterfaceC16002068f getElementAttribute();

    public final Map<String, String> getExtraInfo() {
        return this.LIZIZ;
    }

    public final ContainerType getAttachedContainerType() {
        ContainerType containerType = this.LIZ;
        if (containerType != null) {
            return containerType;
        }
        Intrinsics.throwUninitializedPropertyAccessException("attachedContainerType");
        return null;
    }

    public final void setExtraInfo(Map<String, String> map) {
        this.LIZIZ = map;
    }

    public final void setAttachedContainerType(ContainerType containerType) {
        Intrinsics.checkNotNullParameter(containerType, "<set-?>");
        this.LIZ = containerType;
    }

    public IElementConfig(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
    }

    public final ElementConstraint constraint(Function1<? super ElementConstraint, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ElementConstraint elementConstraint = new ElementConstraint(0.0f, 3);
        init.invoke(elementConstraint);
        return elementConstraint;
    }
}
