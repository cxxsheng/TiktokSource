package com.bytedance.android.live.core.tetris.layer.core.descriptor;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerElementAttribute;

/* loaded from: classes34.dex */
public abstract class ContainerDescriptor<T extends LayerContext> extends LayerDescriptor<T> implements ContainerElementAttribute {
    public /* synthetic */ int customizeContainerId() {
        return ContainerElementAttribute.CC.$default$customizeContainerId(this);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerElementAttribute
    public final /* synthetic */ ConstraintLayout customizeContainerView(Context context) {
        return ContainerElementAttribute.CC.$default$customizeContainerView(this, context);
    }
}
