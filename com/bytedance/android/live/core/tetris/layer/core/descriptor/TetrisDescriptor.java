package com.bytedance.android.live.core.tetris.layer.core.descriptor;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute;

/* loaded from: classes34.dex */
public abstract class TetrisDescriptor<T extends LayerContext> extends LayerDescriptor<T> implements TetrisElementAttribute {
    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
    public final /* synthetic */ boolean isServiceTetris() {
        return TetrisElementAttribute.CC.$default$isServiceTetris(this);
    }

    public /* synthetic */ boolean recyclable() {
        return TetrisElementAttribute.CC.$default$recyclable(this);
    }
}
