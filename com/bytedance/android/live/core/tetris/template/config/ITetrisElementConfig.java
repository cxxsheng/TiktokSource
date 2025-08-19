package com.bytedance.android.live.core.tetris.template.config;

import X.InterfaceC16002068f;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class ITetrisElementConfig<T extends LayerContext> extends IElementConfig<T> implements TetrisElementAttribute {
    @Override // com.bytedance.android.live.core.tetris.template.config.IElementConfig
    public TetrisElementAttribute getElementAttribute() {
        return this;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
    public final /* synthetic */ boolean isServiceTetris() {
        return TetrisElementAttribute.CC.$default$isServiceTetris(this);
    }

    public /* synthetic */ boolean recyclable() {
        return TetrisElementAttribute.CC.$default$recyclable(this);
    }

    @Override // com.bytedance.android.live.core.tetris.template.config.IElementConfig
    public /* bridge */ /* synthetic */ InterfaceC16002068f getElementAttribute() {
        getElementAttribute();
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ITetrisElementConfig(T layerContext) {
        super(layerContext);
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
    }
}
