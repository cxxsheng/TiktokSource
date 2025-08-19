package X;

import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Gf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1621006Gf<T extends LayerContext> extends LayerDescriptor<T> implements InterfaceC16002068f {
    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    @Deprecated(message = "no more use", replaceWith = @ReplaceWith(expression = "null", imports = {}))
    public final C1627306Iq LJIJJ(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return null;
    }

    public abstract C06A3<T> LJJ();

    public abstract InterfaceC15944065z<T> LJJI();

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    @Deprecated(message = "no more use", replaceWith = @ReplaceWith(expression = "LayerType.DEFAULT", imports = {}))
    public final LayerType LJIJJLI() {
        return LayerType.LIZJ;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    @Deprecated(message = "no more use", replaceWith = @ReplaceWith(expression = "LayerIndex.INDEX_SERVICE", imports = {}))
    public final LayerIndex LJIIZILJ(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_SERVICE;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    @Deprecated(message = "no more use", replaceWith = @ReplaceWith(expression = "getLoadConfig().needLoad(layerContext)", imports = {}))
    public final boolean LJIILL(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LJJ().LIZJ(layerContext);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    @Deprecated(message = "no more use", replaceWith = @ReplaceWith(expression = "getComponentConfig().elementType(layerContext)", imports = {}))
    public final ElementType LJIILLIIL(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LJJI().LJIIJJI(layerContext);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    @Deprecated(message = "no more use", replaceWith = @ReplaceWith(expression = "ElementConstraint()", imports = {}))
    public final ElementConstraint LJIJI(T layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return new ElementConstraint(0.0f, 3);
    }
}
