package com.bytedance.android.livesdk.chatroom.vs_base.widget;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisDescriptor;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class ReplayTetrisDescriptor<T extends LayerContext> extends TetrisDescriptor<T> {
    public abstract boolean LJJ(T t2, Function1<? super Integer, Boolean> function1);

    public abstract ElementConstraint LJJI(T t2, Function1<? super Integer, Boolean> function1);

    public abstract LayerIndex LJJIFFI(T t2, Function1<? super Integer, Boolean> function1);

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LJJ(layerContext, new ALambdaS887S0100000_3(this, 675));
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LJJIFFI(layerContext, new ALambdaS887S0100000_3(this, 677));
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LJJI(layerContext, new ALambdaS887S0100000_3(this, 676));
    }
}
